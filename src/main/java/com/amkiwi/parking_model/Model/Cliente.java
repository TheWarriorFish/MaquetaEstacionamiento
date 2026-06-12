/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.amkiwi.parking_model.Model;

import java.time.LocalDateTime;

/**
 *
 * @author chuch
 */
public class Cliente {
    private String folio;
    private String placaVehiculo;
    private String tipoVehiculo;
    private String uidNfc;
    private LocalDateTime horaEntrada;
    private LocalDateTime horaSalida;
    private double montoTotal;
    private String estadoPago;
    private int bloqueoSalida;
    
    public Cliente(String folio, String placaVehiculo, String tipoVehiculo, String uidNfc, LocalDateTime horaEntrada, LocalDateTime horaSalida, double montoTotal, String estadoPago, int bloqueoSalida) {
        this.folio = folio;
        this.placaVehiculo = placaVehiculo;
        this.tipoVehiculo = tipoVehiculo;
        this.uidNfc = uidNfc;
        this.horaEntrada = horaEntrada;
        this.horaSalida = horaSalida;
        this.montoTotal = montoTotal;
        this.estadoPago = estadoPago;
        this.bloqueoSalida = bloqueoSalida;
    }
    
// Getters y Setters
    public String getFolio() { return folio; }
    public void setFolio(String folio) { this.folio = folio; }
    public String getPlacaVehiculo() { return placaVehiculo; }
    public void setPlacaVehiculo(String placaVehiculo) { this.placaVehiculo = placaVehiculo; }
    public String getTipoVehiculo() { return tipoVehiculo; }
    public void setTipoVehiculo(String tipoVehiculo) { this.tipoVehiculo = tipoVehiculo; }
    public String getUidNfc() { return uidNfc; }
    public void setUidNfc(String uidNfc) { this.uidNfc = uidNfc; }
    public LocalDateTime getHoraEntrada() { return horaEntrada; }
    public void setHoraEntrada(LocalDateTime horaEntrada) { this.horaEntrada = horaEntrada; }
    public LocalDateTime getHoraSalida() { return horaSalida; }
    public void setHoraSalida(LocalDateTime horaSalida) { this.horaSalida = horaSalida; }
    public double getMontoTotal() { return montoTotal; }
    public void setMontoTotal(double montoTotal) { this.montoTotal = montoTotal; }
    public String getEstadoPago() { return estadoPago; }
    public void setEstadoPago(String estadoPago) { this.estadoPago = estadoPago; }
    public int getBloqueoSalida() { return bloqueoSalida; }
    public void setBloqueoSalida(int bloqueoSalida) { this.bloqueoSalida = bloqueoSalida; }
}
