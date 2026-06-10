/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.amkiwi.parking_model.Interfaces;

import com.amkiwi.parking_model.Model.Historial;
import java.util.List;
/**
 *
 * @author chuch
 */
public interface I_DAO_Historial {
    // Al presionar "Asignar Mesa": Crea el registro (dispara tu Trigger de 'Ocupado')
    boolean registrarEntrada(Historial registro);
    
    // Al finalizar el temporizador de 5 min: Registra fecha_salida (dispara Trigger de 'Libre')
    boolean registrarSalida(String numMesa);
    
    // Para la tabla de "Monitoreo": Muestra quién está en qué mesa ahorita (JOIN Cliente-Mesa)
    List<Historial> obtenerServiciosActivos();
    
    // Para reportes: Lista todo lo que ha pasado en el día
    List<Historial> obtenerReporteDelDia();
}
