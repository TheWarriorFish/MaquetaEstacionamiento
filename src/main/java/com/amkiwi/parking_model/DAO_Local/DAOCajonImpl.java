/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.amkiwi.parking_model.DAO_Local;

import com.amkiwi.parking_model.DB.BDConn;
import com.amkiwi.parking_model.Interfaces.I_DAO_Cajon;
import com.amkiwi.parking_model.Model.CajonPersistente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author chuch
 */
public class DAOCajonImpl implements I_DAO_Cajon {

    @Override
    public List<CajonPersistente> obtenerEstadoCajones() {
        List<CajonPersistente> lista = new ArrayList<>();
        String sql = "SELECT num_cajon, estado_sensor, folio_cliente FROM estacionamiento ORDER BY num_cajon ASC";
        try (Connection conn = BDConn.conexionBD(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new CajonPersistente(
                    rs.getInt("num_cajon"),
                    rs.getString("estado_sensor"),
                    rs.getString("folio_cliente")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    @Override
    public boolean ocuparCajonFisico(int numCajon, String folioCliente) {
// Asegúrate de que el nombre de tu tabla sea "cajones" o cámbialo por el que usas
        String sql = "UPDATE estacionamiento SET estado_sensor   = 'Ocupado' WHERE num_cajon = ?";
        
        try {
            // Aquí usamos tu misma lógica de conexión a XAMPP
            java.sql.Connection conn = BDConn.conexionBD(); // Ajusta esto a tu clase de conexión real
            java.sql.PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, numCajon);
            
            int filasAfectadas = ps.executeUpdate();
            ps.close();
            conn.close();
            
            return filasAfectadas > 0;
            
        } catch (Exception e) {
            System.err.println("[DB ERROR] Error al ocupar el cajón físico: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean liberarCajonFisico(int numCajon) {
        String sql = "UPDATE estacionamiento SET folio_cliente = NULL WHERE num_cajon = ?";
        try (Connection conn = BDConn.conexionBD(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, numCajon);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
