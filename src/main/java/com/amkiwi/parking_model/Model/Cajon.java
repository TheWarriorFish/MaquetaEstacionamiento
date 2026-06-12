package com.amkiwi.parking_model.Model;

import java.time.LocalDateTime;

public class Cajon {
    private int id;
    private String estado; // Puede ser: "LIBRE" u "OCUPADO"
    private String folioTicket;
    private String placaVehiculo;
    
    public Cajon(int id){   
        this.id = id;
        this.estado = "LIBRE";
    }
    
// Getters y Setters
    public int getId() { return id; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getFolioTicket() { return folioTicket; }
    public void setFolioTicket(String folioTicket) { this.folioTicket = folioTicket; }
    public String getPlacaVehiculo() { return placaVehiculo; }
    public void setPlacaVehiculo(String placaVehiculo) { this.placaVehiculo = placaVehiculo; }

    @Override
    public String toString() { return "Cajón " + id; }
}