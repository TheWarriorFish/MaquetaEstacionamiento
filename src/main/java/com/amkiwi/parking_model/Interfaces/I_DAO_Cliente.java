/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.amkiwi.parking_model.Interfaces;

import com.amkiwi.parking_model.Model.Cliente;
import java.util.List;

/**
 *
 * @author chuch
 */
public interface I_DAO_Cliente {
    // Para la pluma de entrada: Inserta el carro a XAMPP con bloqueo_salida = 1
    boolean registrarEntrada(Cliente cliente);
    
    // Para la pantalla de cobro: Pone estado_pago = 'Pagado' (El Trigger calcula el dinero y pone bloqueo = 0)
    boolean procesarPago(String folio);
    
    // Para la pluma de salida: Verifica si la tarjeta NFC ya pagó (retorna el valor de bloqueo_salida: 0 o 1)
    int verificarBloqueoSalida(String uidNfc); 
    
    // Para buscar un carro por su folio o placa en la ventana de cobros
    Cliente buscarVehiculoActivo(String criterio);
    
    // Para la pestaña de Reportes e historial general
    List<Cliente> obtenerHistorial();
}
