/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import model.cita;
import util.DBConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CitaDAO {

    public void insertar(cita cita) {
        String sql = "INSERT INTO citas (cliente, servicio, empleado, fecha_hora) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cita.getCliente());
            stmt.setString(2, cita.getServicio());
            stmt.setString(3, cita.getEmpleado());
            stmt.setTimestamp(4, Timestamp.valueOf(cita.getFechaHora()));
            stmt.executeUpdate();
            System.out.println("Cita insertada correctamente.");
        } catch (SQLException e) {
            System.err.println("Error al insertar: " + e.getMessage());
        }
    }

    public List<cita> listar() {
        List<cita> citas = new ArrayList<>();
        String sql = "SELECT * FROM citas";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Timestamp ts = rs.getTimestamp("fecha_hora");
                LocalDateTime fecha = ts != null ? ts.toLocalDateTime() : null;
                cita cita = new cita(
                        rs.getInt("id"),
                        rs.getString("cliente"),
                        rs.getString("servicio"),
                        rs.getString("empleado"),
                        fecha
                );
                citas.add(cita);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar: " + e.getMessage());
        }
        return citas;
    }

    public void actualizar(cita cita) {
        String sql = "UPDATE citas SET cliente=?, servicio=?, empleado=?, fecha_hora=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, cita.getCliente());
            stmt.setString(2, cita.getServicio());
            stmt.setString(3, cita.getEmpleado());
            stmt.setTimestamp(4, Timestamp.valueOf(cita.getFechaHora()));
            stmt.setInt(5, cita.getId());
            int filas = stmt.executeUpdate();
            System.out.println("Cita actualizada. Filas afectadas: " + filas);
        } catch (SQLException e) {
            System.err.println("Error al actualizar: " + e.getMessage());
        }
    }

    public void eliminar(int id) {
        String sql = "DELETE FROM citas WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            int filas = stmt.executeUpdate();
            System.out.println("Cita eliminada. Filas afectadas: " + filas);
        } catch (SQLException e) {
            System.err.println("Error al eliminar: " + e.getMessage());
        }
    }
}

/**
 *
 * @author LENOVO
 */
