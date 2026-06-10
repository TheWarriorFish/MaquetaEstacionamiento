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
    // Para el botón "Registrar": Inserta el modelo ya con su folio generado
    boolean insertar(Cliente cliente); 
    
    // Método CRUCIAL para el Folio_Generador: Verifica que el folio no se repita en la DB
    boolean existeFolio(String folio);
    
    // Para buscar info específica de un titular
    Cliente buscarPorFolio(String folio);
    
    // Para una tabla general de clientes (histórico de personas)
    List<Cliente> listarTodos();
}
