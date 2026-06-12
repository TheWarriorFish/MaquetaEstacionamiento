/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.amkiwi.parking_model.Model;

/**
 *
 * @author chuch
 */
public class CajonPersistente {
    private int numCajon;        // Mapea la columna 'num_cajon'
    private String estadoSensor;   // Mapea la columna 'estado_sensor'
    private String folioCliente;  // Mapea la columna 'folio_cliente'
    
    public CajonPersistente(int numCajon, String estadoSensor, String folioCliente) {
        this.numCajon = numCajon;
        this.estadoSensor = estadoSensor;
        this.folioCliente = folioCliente;    
    }
// Getters y Setters
    public int getNumCajon() { return numCajon; }
    public void setNumCajon(int numCajon) { this.numCajon = numCajon; }
    public String getEstadoSensor() { return estadoSensor; }
    public void setEstadoSensor(String estadoSensor) { this.estadoSensor = estadoSensor; }
    public String getFolioCliente() { return folioCliente; }
    public void setFolioCliente(String folioCliente) { this.folioCliente = folioCliente; }
}
