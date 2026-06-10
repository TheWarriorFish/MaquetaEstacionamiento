/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.amkiwi.parking_model.Interfaces;

import com.amkiwi.parking_model.Model.Mesas;
import java.util.List;
/**
 *
 * @author chuch
 */
public interface I_DAO_Mesas {
    // Para pintar tu panel de mesas: trae ID, número, capacidad y status
    List<Mesas> obtenerTodas();
    
    // Para el botón de "Salida" y el temporizador: cambia el status en la DB
    boolean actualizarEstado(String numMesa, String nuevoEstado);
    
    // Para validar antes de asignar si la mesa está 'Libre'
    Mesas obtenerPorNumero(String numMesa);
    
    // Para filtrar en la GUI solo las que se pueden ocupar
    List<Mesas> listarDisponibles();
}
