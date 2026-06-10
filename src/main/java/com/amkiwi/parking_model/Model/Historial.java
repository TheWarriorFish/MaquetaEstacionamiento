/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.amkiwi.parking_model.Model;

import java.sql.Timestamp;

/**
 *
 * @author chuch
 */
public class Historial {
    private long id_registro;
    private String id_cliente;
    private String id_mesa;
    private Timestamp fecha_entrada;
    private Timestamp fecha_salida;
    
    public Historial(long id_registro, String id_cliente, String id_mesa, Timestamp fecha_entrada, Timestamp fecha_salida) {
        this.id_registro = id_registro;
        this.id_cliente = id_cliente;
        this.id_mesa = id_mesa;
        this.fecha_entrada = fecha_entrada;
        this.fecha_salida = fecha_salida;
    }
    
    public long getId_Registro() {return id_registro;}
    public void setId_Registro() {this.id_registro =id_registro;}
    
    public String getId_Cliente() {return id_cliente;}
    public void setId_Cliente() {this.id_cliente = id_cliente;}
    
    public String getId_Mesa() {return id_mesa;}
    public void setId_Mesa() {this.id_mesa = id_mesa;}
    
    public Timestamp getFecha_Entrada() {return fecha_entrada;}
    public void setFecha_Entrada() {this.fecha_entrada = fecha_entrada;}
    
    public Timestamp getFecha_Salida() {return fecha_salida;}
    public void setFecha_Salida() {this.fecha_salida = fecha_salida;}
}
