package com.amkiwi.parking_model.Service;

import java.util.ArrayList;
import java.util.List;
import com.amkiwi.parking_model.Model.Cajon;
import com.amkiwi.parking_model.Model.CajonPersistente;
import com.amkiwi.parking_model.Model.Cliente;
import com.amkiwi.parking_model.Utils.Config;
import com.amkiwi.parking_model.DAO_Local.DAOClienteImpl;
import com.amkiwi.parking_model.DAO_Local.DAOCajonImpl;

public class EstacionamientoLogic {

    // 1. ATRIBUTOS DE OPERACIÓN
    private double tarifaAuto = 20.0;
    private double tarifaMoto = 10.0;
    private double tarifaCamioneta = 30.0;
    private ArrayList<Cajon> listaCajones;
    
    private final DAOCajonImpl daoCajones = new DAOCajonImpl();
    private final DAOClienteImpl daoCliente = new DAOClienteImpl();

    // 2. CONSTRUCTOR
    public EstacionamientoLogic() {
        listaCajones = new ArrayList<>();
        // Sincronización inicial offline con las tablas de XAMPP al encender el sistema
        sincronizarMemoriaConDBLocal();
    }
    
    // 3. MÉTODOS DE LÓGICA DE NEGOCIO Y SINCRONIZACIÓN
    /**
     * Consulta las tablas de XAMPP de forma offline y mapea los estados hacia
     * la lista RAM que maneja los colores de la interfaz gráfica.
     */
    public final void sincronizarMemoriaConDBLocal() {
        listaCajones.clear();
        
        // Traemos el estado del monitor en vivo de la base de datos
        List<CajonPersistente> cajonesDB = daoCajones.obtenerEstadoCajones();
        
        if (cajonesDB.isEmpty()) {
            // Inicialización por defecto en caso de que la base local esté limpia
            for (int i = 1; i <= Config.TOTAL_CAJONES; i++) {
                listaCajones.add(new Cajon(i));
            }
        } else {
            // Sincronizamos cada fila física de MySQL con un objeto gráfico de la pantalla
            for (CajonPersistente cp : cajonesDB) {
                Cajon c = new Cajon(cp.getNumCajon());
                c.setEstado(cp.getEstadoSensor().toUpperCase());
                
                // Si el cajón físico está guardado como OCUPADO, recuperamos sus datos de ticket
                if (cp.getFolioCliente() != null) {
                    c.setFolioTicket(cp.getFolioCliente());
                    
                    // Buscamos los datos del vehículo de forma offline en la tabla Clientes
                    Cliente cl = daoCliente.buscarVehiculoActivo(cp.getFolioCliente());
                    if (cl != null) {
                        c.setPlacaVehiculo(cl.getPlacaVehiculo());
                    }
                }
                listaCajones.add(c);
            }
        }
    }

    /**
     * Método puente que invoca el hilo de lectura serial (jSerialComm)
     * cuando tu ESP32 reporta un cambio físico en los sensores ultrasónicos.
     */
    public void actualizarEstadoCajonPorHardware(int numCajon, String nuevoEstado) {
        for (Cajon c : listaCajones) {
            if (c.getId() == numCajon) {
                c.setEstado(nuevoEstado.toUpperCase());
                if (nuevoEstado.equalsIgnoreCase("LIBRE")) {
                    c.setPlacaVehiculo(null);
                    c.setFolioTicket(null);
                }
                break;
            }
        }
    }

    /**
     * Método puente solicitado por el Panel de Accesos para amarrar la interfaz
     * con el DAO sin causar problemas por errores de dedo en la escritura del método.
     */
    public boolean occuparCajonFisico(int numCajon, String folioCliente) {
        return daoCajones.ocuparCajonFisico(numCajon, folioCliente);
    }

    /**
     * Método puente solicitado por el Panel de Accesos para liberar el cajón
     * físico de forma segura desde la acción del botón de cobros.
     */
    public boolean liberarCajonFisico(int numCajon) {
        return daoCajones.liberarCajonFisico(numCajon);
    }

    // 4. GETTERS Y SETTERS
    public ArrayList<Cajon> getListaCajones() { 
        return listaCajones; 
    }
    
    public double getTarifaAuto() { return tarifaAuto; }
    public double getTarifaMoto() { return tarifaMoto; }
    public double getTarifaCamioneta() { return tarifaCamioneta; }
    
    public void actualizarTarifas(double a, double m, double ca) {
        this.tarifaAuto = a; 
        this.tarifaMoto = m; 
        this.tarifaCamioneta = ca;
    }
}