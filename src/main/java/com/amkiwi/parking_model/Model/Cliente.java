/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.amkiwi.parking_model.Model;

/**
 *
 * @author chuch
 */
public class Cliente {
    private long id_cliente;
    private String folio;
    private String nombre;
    private String companions;
    
    public Cliente(long id_cliente, String folio, String nombre, String companions) {
        this.id_cliente = id_cliente;
        this.folio = folio;
        this.nombre = nombre;
        this.companions = companions;
    }
    
    public long getId_Cliente() {return id_cliente;}
    public void setId_Cliente() {this.id_cliente = id_cliente;}
    public String getFolio() {return folio;}
    public void setFolio() {this.folio = folio;}
    public String getNombre() {return nombre;}
    public void setNombre() {this.nombre = nombre;}
    public String getCompanions() {return companions;}
    public void setCompanions() {this.companions = companions;}
}
