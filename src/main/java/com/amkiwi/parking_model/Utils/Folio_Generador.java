/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.amkiwi.parking_model.Utils;
import java.security.SecureRandom;
/**
 *
 * @author chuch
 */
public class Folio_Generador {
        // Caracteres permitidos en el folio
    private static final String CHAR_POOL = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final SecureRandom RANDOM = new SecureRandom();
    
    /**
     * Genera un folio alfanumérico de longitud especificada.
     * @param length Longitud del folio (mínimo 1)
     * @return Folio generado
     */
    public static String generarFolio(int length) {
        if (length <= 0) {
            throw new IllegalArgumentException("La longitud debe ser mayor que cero.");
        }
        StringBuilder folio = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int index = RANDOM.nextInt(CHAR_POOL.length());
            folio.append(CHAR_POOL.charAt(index));
        }
        return folio.toString();
    }

}

