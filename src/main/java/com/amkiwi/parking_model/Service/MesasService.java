/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.amkiwi.parking_model.Service;
import com.amkiwi.parking_model.DAO_Local.DAOMesasImpl;
import com.amkiwi.parking_model.Model.Mesas;
import java.util.*;

/**
 *
 * @author chuch
 */
public class MesasService {
    private DAOMesasImpl dao = new DAOMesasImpl();
    
    public List<Mesas> listarMesas() {
        return dao.obtenerTodas();
    }
    
    //Logica pendiente
    /*public boolean updateEstadoMesas(Mesas tab) {
        return dao.actualizarEstado(tab); 
    }*/
}
