/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.amkiwi.parking_model.Model;

/**
 *
 * @author chuch
 */
public class Mesas {
    private long id_mesa;
    private String num_mesa;
    private int capacidad;
    private String status;
    
    public Mesas(long id_mesa, String num_mesa, int capacidad, String status) {
        this.id_mesa = id_mesa;
        this.num_mesa = num_mesa;
        this.capacidad = capacidad;
        this.status = status;
    }
    
    public long getId_Mesa() {return id_mesa;}
    public void setId_Mesa() {this.id_mesa = id_mesa;}
    
    public String getNum_Mesa() {return num_mesa;}
    public void setNum_Mesa() {this.num_mesa = num_mesa;}
    
    public int getCapacidad() {return capacidad;}
    public void setCapacidad() {this.capacidad = capacidad;}
    
    public String getStatus() {return status;}
    public void setStatus() {this.status = status;}
}
