/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.amkiwi.parking_model.DAO_Local;

import com.amkiwi.parking_model.Interfaces.I_DAO_Mesas;
import com.amkiwi.parking_model.DB.DB_Connection;
import com.amkiwi.parking_model.Model.Mesas;
import java.util.*;
import java.sql.*;
/**
 *
 * @author chuch
 */
public class DAOMesasImpl implements I_DAO_Mesas {

    @Override
    public List<Mesas> obtenerTodas() { //listar las mesas disponibles
        List<Mesas> list = new ArrayList<>();
        String sql = "SELECT * FROM mesas";
        try (Connection conn = DB_Connection.conectar(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while(rs.next()) {
                Mesas mes = new Mesas(
                        rs.getLong("id_mesa"),
                        rs.getString("num_mesa"),
                        rs.getInt("capacidad"),
                        rs.getString("status")
                );
                list.add(mes);
            }
        }catch(SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean actualizarEstado(String numMesa, String nuevoEstado) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Mesas obtenerPorNumero(String numMesa) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Mesas> listarDisponibles() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
