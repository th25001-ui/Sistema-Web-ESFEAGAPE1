package com.esfeagape.dao;

import com.esfeagape.modelo.Carrera;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object para la entidad Carrera.
 * Gestiona las operaciones CRUD de carreras en la base de datos.
 */
public class CarreraDAO {

    /**
     * Obtiene todas las carreras activas.
     * @return Lista de carreras
     */
    public List<Carrera> listarTodas() {
        List<Carrera> carreras = new ArrayList<>();
        String sql = "SELECT id, nombre, codigo, descripcion, estado FROM Carreras WHERE estado = 1 ORDER BY nombre";

        try (Connection conn = ConexionDB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Carrera c = new Carrera();
                c.setId(rs.getInt("id"));
                c.setNombre(rs.getString("nombre"));
                c.setCodigo(rs.getString("codigo"));
                c.setDescripcion(rs.getString("descripcion"));
                c.setEstado(rs.getBoolean("estado"));
                carreras.add(c);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar carreras: " + e.getMessage());
        }

        return carreras;
    }

    /**
     * Busca una carrera por su ID.
     * @param id ID de la carrera
     * @return Carrera encontrada o null
     */
    public Carrera buscarPorId(int id) {
        String sql = "SELECT id, nombre, codigo, descripcion, estado FROM Carreras WHERE id = ?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                Carrera c = new Carrera();
                c.setId(rs.getInt("id"));
                c.setNombre(rs.getString("nombre"));
                c.setCodigo(rs.getString("codigo"));
                c.setDescripcion(rs.getString("descripcion"));
                c.setEstado(rs.getBoolean("estado"));
                return c;
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar carrera: " + e.getMessage());
        }

        return null;
    }

    /**
     * Cuenta la cantidad de estudiantes inscritos en una carrera.
     * @param idCarrera ID de la carrera
     * @return número de estudiantes
     */
    public int contarEstudiantes(int idCarrera) {
        String sql = "SELECT COUNT(*) AS total FROM Estudiantes WHERE id_carrera = ?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idCarrera);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (SQLException e) {
            System.err.println("Error al contar estudiantes: " + e.getMessage());
        }

        return 0;
    }
}
