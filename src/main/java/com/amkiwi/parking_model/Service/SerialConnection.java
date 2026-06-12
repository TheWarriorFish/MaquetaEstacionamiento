package com.amkiwi.parking_model.Service;

import com.fazecast.jSerialComm.SerialPort;
import com.amkiwi.parking_model.DAO_Local.DAOClienteImpl;
import com.amkiwi.parking_model.DAO_Local.DAOCajonImpl;
import com.amkiwi.parking_model.Model.Cliente;
import com.amkiwi.parking_model.Utils.Folio_Generador;
import com.amkiwi.parking_model.GUI.PanelDashboard; // 🔥 IMPORTAMOS EL PANEL
import java.util.Scanner;

public class SerialConnection implements Runnable {

    private SerialPort puertoCOM;
    private EstacionamientoLogic logica;
    private PanelDashboard panelDashboard; // 🔥 VARIABLE PARA CONTROLAR LA PANTALLA
    private boolean corriendo = true;

    private final DAOClienteImpl daoCliente = new DAOClienteImpl();
    private final DAOCajonImpl daoCajon = new DAOCajonImpl();

    // 🔥 MODIFICAMOS EL CONSTRUCTOR PARA RECIBIR EL PANEL
    public SerialConnection(String nombrePuerto, int baudios, EstacionamientoLogic logica, PanelDashboard panelDashboard) {
        this.logica = logica;
        this.panelDashboard = panelDashboard;
        this.puertoCOM = SerialPort.getCommPort(nombrePuerto);
        this.puertoCOM.setBaudRate(baudios);
    }

    @Override
    public void run() {
        if (!puertoCOM.openPort()) {
            System.err.println("[HARDWARE ERROR] Puerto " + puertoCOM.getSystemPortName() + " ocupado o no encontrado.");
            return;
        }
        
        // 1. 🔥 QUITAMOS EL FRENO ELÉCTRICO 🔥
        // Esto evita que Java reinicie el ESP32 o lo deje congelado
        puertoCOM.clearDTR();
        puertoCOM.clearRTS();

        // 2. 🔥 EL TRUCO PARA QUE EL SCANNER NO MUERA 🔥
        // Obligamos a Java a quedarse bloqueado y escuchando permanentemente
        puertoCOM.setComPortTimeouts(com.fazecast.jSerialComm.SerialPort.TIMEOUT_READ_SEMI_BLOCKING, 0, 0);

        System.out.println("[HARDWARE OK] Escuchando microcontroladores en el puerto: " + puertoCOM.getSystemPortName());

        // 3. ⏱️ PAUSA DE ESTABILIZACIÓN
        // Le damos 1.5 segundos de gracia al ESP32 para despertar bien antes de empezar a exigirle datos
        try { 
            Thread.sleep(1500); 
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // 4. El bucle de escucha infinita
        try (Scanner entradaSerie = new Scanner(puertoCOM.getInputStream())) {
            while (corriendo && entradaSerie.hasNextLine()) {
                String cadenaRecibida = entradaSerie.nextLine().trim();
                if (!cadenaRecibida.isEmpty()) {
                    procesarComandoHardware(cadenaRecibida);
                }
            }
            // Si llega a esta línea, el Scanner se rindió o se desconectó el cable
            System.err.println("[SERIAL WARNING] El hilo de escucha finalizó inesperadamente.");
        } catch (Exception e) {
            System.err.println("[SERIAL ERROR] Error en la lectura: " + e.getMessage());
        }
    }

    private void procesarComandoHardware(String trama) {
        try {
            System.out.println("[SERIAL IN] Trama recibida: " + trama);
            String[] partes = trama.split(","); 
            String comando = partes[0].toUpperCase();

            switch (comando) {
                case "ENTRADA":
                    String uidTarjetaEntrada = partes[1];
                    String nuevoFolio = Folio_Generador.generarFolio(6);
                    Cliente nuevoCarro = new Cliente(
                            
                        nuevoFolio, "NFC-AUTO", "Automóvil", uidTarjetaEntrada, 
                        java.time.LocalDateTime.now(), null, 0.00, "Pendiente", 1
                    );
                    if (daoCliente.registrarEntrada(nuevoCarro)) {
                        puertoCOM.writeBytes("OPEN_ENTRADA\n".getBytes(), "OPEN_ENTRADA\n".length());
                    }
                    break;

                case "CAJON":
                    int numCajon = Integer.parseInt(partes[1]);
                    String estadoFisico = partes[2].toUpperCase(); 
                    
                    if (estadoFisico.equals("Oupado")) {
                        // 🔴 AQUÍ ESTABA EL ERROR: Faltaba guardar el estado en MySQL
                        // Llama a tu método real de DAOCajonImpl para ocuparlo (asegúrate del nombre)
                        daoCajon.ocuparCajonFisico(numCajon, ""); 
                        logica.actualizarEstadoCajonPorHardware(numCajon, "Ocupado");
                    } else {
                        // 🟢 Este sí estaba bien
                        daoCajon.liberarCajonFisico(numCajon);
                        logica.actualizarEstadoCajonPorHardware(numCajon, "Libre");
                    }
                    
                    // Ahora sí, sincronizamos la RAM con la BD actualizada correctamente
                    logica.sincronizarMemoriaConDBLocal();
                    
                    // Disparamos la brocha de pintura en la pantalla
                    javax.swing.SwingUtilities.invokeLater(() -> {
                        if (panelDashboard != null) {
                            panelDashboard.refrescarMapa(); // Lee los datos nuevos de MySQL
                            panelDashboard.revalidate(); 
                            panelDashboard.repaint();    
                        }
                    });
                    break;

                case "SOLICITA_SALIDA":
                    String uidTarjetaSalida = partes[1];
                    int bloqueo = daoCliente.verificarBloqueoSalida(uidTarjetaSalida);
                    if (bloqueo == 0) {
                        puertoCOM.writeBytes("OPEN_SALIDA\n".getBytes(), "OPEN_SALIDA\n".length());
                    } else {
                        puertoCOM.writeBytes("DENIED_SALIDA\n".getBytes(), "DENIED_SALIDA\n".length());
                    }
                    break;
            }
        } catch (Exception ex) {
            System.err.println("[TRAMA ERROR] Fallo al fragmentar: " + ex.getMessage());
        }
    }

    public void cerrarConexion() {
        this.corriendo = false;
        if (puertoCOM != null && puertoCOM.isOpen()) {
            puertoCOM.closePort();
        }
    }
}