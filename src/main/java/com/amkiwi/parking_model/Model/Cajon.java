package com.amkiwi.parking_model.Model;

import java.time.LocalDateTime;

public class Cajon {
    
    private int id;
    private String estado;
    private Vehiculo vehiculoAsignado;
    

    private String folioTicket;
    private LocalDateTime horaEntradaReal;
    private String placaVehiculo;
    private String tipoVehiculo;
    
    public Cajon(int id){   
        this.id = id;
        this.estado = "LIBRE";
        this.vehiculoAsignado = null;
    }
    
    public int getId(){ return id; }
    public String getEstado(){ return estado; }
    public void setEstado(String estado){ this.estado = estado; }

    public Vehiculo getVehiculoAsignado(){ return vehiculoAsignado; }
    public void setVehiculoAsignado(Vehiculo vehiculoAsignado){ this.vehiculoAsignado = vehiculoAsignado; }
    
    public String getFolioTicket() { return folioTicket; }
    public void setFolioTicket(String folioTicket) { this.folioTicket = folioTicket; }

    public LocalDateTime getHoraEntradaReal() { return horaEntradaReal; }
    public void setHoraEntradaReal(LocalDateTime horaEntradaReal) { this.horaEntradaReal = horaEntradaReal; }

    public String getPlacaVehiculo() { return placaVehiculo; }
    public void setPlacaVehiculo(String placaVehiculo) { this.placaVehiculo = placaVehiculo; }

    public String getTipoVehiculo() { return tipoVehiculo; }
    public void setTipoVehiculo(String tipoVehiculo) { this.tipoVehiculo = tipoVehiculo; }

    @Override
    public String toString() {
        return "Cajón " + id;
    }
}