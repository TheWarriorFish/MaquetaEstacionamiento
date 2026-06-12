package com.amkiwi.parking_model.GUI;

import javax.swing.*;
import java.awt.*;
import com.amkiwi.parking_model.Service.EstacionamientoLogic;
import com.amkiwi.parking_model.Service.SerialConnection;

public class MainFrame extends JFrame {
    
   private JPanel menuLateral; 
   private JPanel contenedorPrincipal;
   private CardLayout cardLayout;
   
   // Atributos globales de la clase para el control del Hardware
   private SerialConnection motorSerial;
   private Thread hiloHardware;
   
   public MainFrame() {
       setTitle("Administración De Estacionamiento");
       setSize(1280, 778);
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       setLocationRelativeTo(null);
       
       // 1. Construye toda la interfaz gráfica y levanta el puerto serial de forma ordenada
       initComponentes();
       
       // EVENTO DE SEGURIDAD: Si cierran la app con la "X", liberamos los puertos USB limpiamente
       this.addWindowListener(new java.awt.event.WindowAdapter() {
           @Override
           public void windowClosing(java.awt.event.WindowEvent windowEvent) {
               if (motorSerial != null) {
                   motorSerial.cerrarConexion();
               }
           }
       });
   }
   
   private void initComponentes() {
       
       this.setLayout(new BorderLayout());
       
       // Configuración del Menú Lateral
       menuLateral = new JPanel();
       menuLateral.setBackground(Color.decode("#252525"));
       menuLateral.setPreferredSize(new Dimension(250, 700));
       menuLateral.setLayout(new BoxLayout(menuLateral, BoxLayout.Y_AXIS));
       
       JLabel lblTitulo = new JLabel("PARKING ADMIN");
       lblTitulo.setForeground(Color.WHITE);
       lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
       lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 20, 30, 20));
       lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
       menuLateral.add(lblTitulo);
       
       JButton btnDashboard = crearBotonMenu("DASHBOARD");
       JButton btnAccesos = crearBotonMenu("ENTRADAS Y SALIDAS");
       JButton btnTarifas = crearBotonMenu("TARIFAS Y PAGOS");
       JButton btnReportes = crearBotonMenu("REPORTES Y DATOS");
       
       menuLateral.add(btnDashboard);
       menuLateral.add(Box.createRigidArea(new Dimension(0, 10)));
       menuLateral.add(btnAccesos);
       menuLateral.add(Box.createRigidArea(new Dimension(0, 10)));
       menuLateral.add(btnTarifas);
       menuLateral.add(Box.createRigidArea(new Dimension(0, 10)));
       menuLateral.add(btnReportes);

       // 2. Instancia del motor lógico

       EstacionamientoLogic logicaCompartida = new EstacionamientoLogic(); 
       
       // 2. CREAMOS LOS PANELES PRIMERO (Para poder dárselos al Hardware)
       PanelDashboard panelDashboardReal = new PanelDashboard(logicaCompartida);
       PanelAccesos panelAccesosReal = new PanelAccesos(logicaCompartida);
       PanelTarifas panelTarifasReal = new PanelTarifas(logicaCompartida);
       JPanel panel4 = new JPanel(); 
       panel4.add(new JLabel("Reportes"));

       // 3. ENCLAVE DEL PUERTO SERIAL UNIFICADO
       String puertoDetectado = "COM4"; 
       int baudiosConfigurados = 115200; 
       
       System.out.println("[SISTEMA] Inicializando enlace con microcontroladores...");
       
       // 🔥 Le inyectamos el panelDashboardReal al motorSerial
       motorSerial = new SerialConnection(puertoDetectado, baudiosConfigurados, logicaCompartida, panelDashboardReal);
       
       hiloHardware = new Thread(motorSerial);
       hiloHardware.start();    
       
       cardLayout = new CardLayout();
       contenedorPrincipal = new JPanel(cardLayout);
       
       // Añadimos los componentes al contenedor con sus tarjetas
       contenedorPrincipal.add(panelDashboardReal, "PantallaDashboard");
       contenedorPrincipal.add(panelAccesosReal, "PantallaAccesos");
       contenedorPrincipal.add(panelTarifasReal, "PantallaTarifas");
       contenedorPrincipal.add(panel4, "PantallaReportes");

       // Escuchadores de los botones del menú lateral
       btnDashboard.addActionListener(e -> {
           cardLayout.show(contenedorPrincipal, "PantallaDashboard");
           panelDashboardReal.refrescarMapa();
       });
       
       btnAccesos.addActionListener(e -> {
           cardLayout.show(contenedorPrincipal, "PantallaAccesos");
           panelAccesosReal.actualizarComboCajonesLibres();
       });
       
       btnTarifas.addActionListener(e -> cardLayout.show(contenedorPrincipal, "PantallaTarifas"));
       btnReportes.addActionListener(e -> cardLayout.show(contenedorPrincipal, "PantallaReportes"));
       
       this.add(menuLateral, BorderLayout.WEST);
       this.add(contenedorPrincipal, BorderLayout.CENTER);
   }
   
   private JButton crearBotonMenu(String texto) {
       JButton boton = new JButton(texto);
       boton.setMaximumSize(new Dimension(220, 40));
       boton.setAlignmentX(Component.CENTER_ALIGNMENT);
       boton.setFocusPainted(false);
       
       boton.setBackground(Color.decode("#383838"));
       boton.setForeground(Color.WHITE);
       boton.setFont(new Font("Arial", Font.PLAIN, 14));
       boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
       boton.setBorder(BorderFactory.createLineBorder(Color.decode("#4A4A4A"), 1));
       return boton;
   }
   
public static void main(String [] args) {
    try {
        // 1. 🔥 CANDADO 1: Forzamos la arquitectura de la PC (Intel/AMD de 64 bits)
        System.setProperty("os.arch", "x86_64");
        
        // 2. 🔥 EL TRUCO MAESTRO: Carpeta temporal dinámica y única.
        // Usamos el reloj del sistema para que el nombre NUNCA se repita.
        // Ejemplo: "temp_hw_17180293849"
        String rutaDinamica = System.getProperty("user.dir") + java.io.File.separator + "temp_hw_" + System.currentTimeMillis();
        java.io.File carpeta = new java.io.File(rutaDinamica);
        carpeta.mkdirs(); 
        
        // 3. Le decimos a Java que use esta nueva zona virgen
        System.setProperty("java.io.tmpdir", rutaDinamica);
        System.out.println("[SISTEMA] Zona dinámica creada y blindada en: " + rutaDinamica);
        
    } catch (Exception e) {
        System.err.println("[ERROR CONFIG] Fallo en el arranque del entorno: " + e.getMessage());
    }

    // Lanzamos la interfaz gráfica
    SwingUtilities.invokeLater(() -> {
       new MainFrame().setVisible(true);
    });
}
}