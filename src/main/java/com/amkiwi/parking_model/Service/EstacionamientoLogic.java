
package com.amkiwi.parking_model.Service;

import java.util.ArrayList;
import com.amkiwi.parking_model.Model.Cajon;

import com.amkiwi.parking_model.Utils.Config;


public class EstacionamientoLogic {

    private double tarifaAuto = 20.0;
    private double tarifaMoto = 10.0;
    private double tarifaCamioneta = 30.0;

    
    public double getTarifaAuto() { return tarifaAuto; }
    public double getTarifaMoto() { return tarifaMoto; }
    public double getTarifaCamioneta() { return tarifaCamioneta; }

    public void actualizarTarifas(double auto, double moto, double camioneta) {
    this.tarifaAuto = auto;
    this.tarifaMoto = moto;
    this.tarifaCamioneta = camioneta;
    }
    
    private ArrayList<Cajon> listaCajones;
    
    public EstacionamientoLogic() {
        
        listaCajones = new ArrayList<>(); 
        //con esto creamos los cajones automaticamente leyendo las filas y columnas de Config
        for (int i = 1; i<=Config.TOTAL_CAJONES; i++){
            
            listaCajones.add(new Cajon(i));
            
        }
        
    }
    
    public ArrayList<Cajon> getListaCajones(){
        return listaCajones;
    }
    

    
}
