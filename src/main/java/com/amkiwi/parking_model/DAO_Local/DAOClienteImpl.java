/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.amkiwi.parking_model.DAO_Local;
import com.amkiwi.parking_model.DB.BDConn;
import com.amkiwi.parking_model.Interfaces.I_DAO_Cliente;
import com.amkiwi.parking_model.Model.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author chuch
 */
public class DAOClienteImpl implements I_DAO_Cliente {

    @Override
    public boolean registrarEntrada(Cliente cliente) {
        String sql = "INSERT INTO Clientes (folio, placa_vehiculo, tipo_vehiculo, uid_nfc, hora_entrada) VALUES (?, ?, ?, ?, NOW())";
        try (Connection conn = BDConn.conexionBD(); PreparedStatement ps = conn.prepareStatement(sql)) {
          ps.setString(1, cliente.getFolio());
          ps.setString(2, cliente.getPlacaVehiculo());
          ps.setString(3, cliente.getTipoVehiculo());
          ps.setString(4, cliente.getUidNfc());
        }catch(SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean procesarPago(String folio) {
        // Al poner 'Pagado', el Trigger de XAMPP calcula el costo monetario y pone bloqueo_salida = 0 de forma automática
        String sql = "UPDATE Clientes SET estado_pago = 'Pagado' WHERE folio = ? AND estado_pago = 'Pendiente'";
        try (Connection conn = BDConn.conexionBD(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, folio);
            return ps.executeUpdate() > 0;
        }catch(SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    @Override
    public int verificarBloqueoSalida(String uidNfc) {
        // Trae el estatus de bloqueo del último registro de esa tarjeta NFC
        String sql = "SELECT bloqueo_salida FROM Clientes WHERE uid_nfc = ? ORDER BY hora_entrada DESC LIMIT 1";
        try (Connection conn = BDConn.conexionBD(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, uidNfc);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("bloqueo_salida");
                }
            }            
        }catch(SQLException e) {
            e.printStackTrace();
        }
        return -1; //Retorna -1 si el UID de la tarjeta ni siquiera existe en el sistema
    }

    @Override
    public Cliente buscarVehiculoActivo(String criterio) {
        String sql = "SELECT * FROM Clientes WHERE (folio = ? OR placa_vehiculo = ?) AND estado_pago = 'Pendiente'";
        try (Connection conn = BDConn.conexionBD(); PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, criterio);
        ps.setString(2, criterio);
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return new Cliente(
                        rs.getString("folio"), rs.getString("placa_vehiculo"),
                        rs.getString("tipo_vehiculo"), rs.getString("uid_nfc"),
                        rs.getTimestamp("hora_entrada").toLocalDateTime(), null,
                        rs.getDouble("monto_total"), rs.getString("estado_pago"),
                        rs.getInt("bloqueo_salida")
                    );
                }
            }    
        }catch(SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Cliente> obtenerHistorial() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM Clientes ORDER BY hora_entrada DESC";
        try (Connection conn = BDConn.conexionBD(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
        while (rs.next()) {
                lista.add(new Cliente(
                    rs.getString("folio"), rs.getString("placa_vehiculo"),
                    rs.getString("tipo_vehiculo"), rs.getString("uid_nfc"),
                    rs.getTimestamp("hora_entrada").toLocalDateTime(),
                    rs.getTimestamp("hora_salida") != null ? rs.getTimestamp("hora_salida").toLocalDateTime() : null,
                    rs.getDouble("monto_total"), rs.getString("estado_pago"),
                    rs.getInt("bloqueo_salida")
                ));
            }    
        }catch(SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
    
    
}
