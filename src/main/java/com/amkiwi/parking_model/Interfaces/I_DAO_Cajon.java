/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.amkiwi.parking_model.Interfaces;
import com.amkiwi.parking_model.Model.CajonPersistente;
import java.util.List;
/**
 *
 * @author chuch
 */
public interface I_DAO_Cajon {
    // Trae el estado actual en vivo de todos los cajones (Libre/Ocupado) para pintar el Dashboard
    List<CajonPersistente> obtenerEstadoCajones();
    
    // Vincula el folio del cliente al número de cajón cuando tu ultrasónico detecta el carro
    boolean ocuparCajonFisico(int numCajon, String folioCliente);
    
    // Limpia el cajón (pone folio_cliente = NULL) cuando tu ultrasónico detecta que el carro ya se quitó
    boolean liberarCajonFisico(int numCajon);    
}
