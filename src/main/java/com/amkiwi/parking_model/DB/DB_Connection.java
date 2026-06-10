/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.amkiwi.parking_model.DB;

/**
 *
 * @author chuch
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB_Connection {
      //Parametros de conexion con la DB local dentro de la RaspberryPi  
       private static final String HOST = "localhost"; 
       private static final String PORT = "3306";        
       private static final String DB_NAME = "Restaurant";
      // URL de conexión 
       private static final String URL = "jdbc:mysql://" + HOST + ":" + PORT + "/" + DB_NAME +"?useSSL=false&serverTimezone=UTC";
       private static final String USER = "root"; 
       private static final String PASSWORD = "202423048";
       
       public static Connection conectar() {
          Connection conn = null; 
          try {
              conn = DriverManager.getConnection(URL, USER, PASSWORD);
              System.out.println("Conexion Exitosa");
          } catch (SQLException e) {
              System.out.println("Error de Conexion:" + e.getMessage());
          }
          return conn;
       }
}
