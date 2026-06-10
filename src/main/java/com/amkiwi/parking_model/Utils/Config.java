package com.amkiwi.parking_model.Utils;

import java.awt.Color;

public class Config {
    
    //si queremos cambiar la cantidad de cajones, será modifiacndo el numero en COLUMNAS
    public static final int FILAS = 2;
    public static final int COLUMNAS = 5;
    public static final int TOTAL_CAJONES = FILAS * COLUMNAS;
    
    public static final Color COLOR_LIBRE = new Color(46, 204, 113);
    public static final Color COLOR_OCUPADO = new Color(231, 76, 60);
    public static final Color COLOR_APARTADO = new Color(52, 152, 219);
    
}
