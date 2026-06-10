
package com.amkiwi.parking_model.Model;

public class Vehiculo {
    
    private String placa;
    private String tipo; //para definir si va a ser carro, moto o camioneta
    
    public Vehiculo(String placa, String tipo){
        this.placa = placa;
        this.tipo = tipo;
    }
    
    public String getPlaca(){ return placa;}
    public void setPlaca(String placa){this.placa = placa;} 
    public String getTipo(){ return tipo;}
    public void setTipo(String tipo){this.tipo = tipo;} 
}
