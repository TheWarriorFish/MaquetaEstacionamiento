package com.amkiwi.parking_model.DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class BDConn {
    //private static final String DRIVER = "org.mariadb.jdbc.Driver";
    private static final String HOST = "localhost"; 
    private static final String PORT = "3306";        
    private static final String DB_NAME = "estacionamiento_db"; // Base de datos unificada
    
    // URL con parámetros modernos de Maven para evitar bugs de zona horaria y seguridad SSL local
    private static final String URL = "jdbc:mysql://" + HOST + ":" + PORT + "/" + DB_NAME 
            + "?useSSL=false"
            + "&serverTimezone=UTC"
            + "&allowPublicKeyRetrieval=true";
            
    private static final String USER = "root"; 
    
    // NOTA: Si tu XAMPP local no tiene contraseña, deja este campo vacío como ""
    private static final String PASSWD = ""; 
       
    /**
     * Establece y retorna el puente de conexión físico con XAMPP de forma local.
     * @return Connection objeto de conexión activo.
     */    
    
    public static Connection conexionBD() {
    Connection conn = null;
    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        conn = DriverManager.getConnection(URL, USER, PASSWD);
            System.out.println("[DB OK] Conexión establecida con la base de datos de la maqueta.");
        } catch (ClassNotFoundException e) {
            System.err.println("[DB ERROR] No se encontró el Driver de MySQL en tu pom.xml: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("[DB ERROR] Fallo al conectar a XAMPP local (Verifica que MySQL esté encendido): " + e.getMessage());
        }
    return conn;
    }
}
