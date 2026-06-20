package com.esfeagape.dao;

import com.esfeagape.modelo.Estudiante;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object para la entidad Estudiante.
 * Gestiona todas las operaciones CRUD de estudiantes en la base de datos.
 */
public class EstudianteDAO {

    // Almacena el último mensaje de error para mostrarlo en la UI
    private String ultimoError = "";

    /**
     * Obtiene el último mensaje de error ocurrido.
     * @return mensaje de error o cadena vacía si no hubo error
     */
    public String getUltimoError() {
        return ultimoError;
    }

    /**
     * Inserta un nuevo estudiante en la base de datos.
     * @param e Estudiante a insertar
     * @return true si la inserción fue exitosa
     */
    public boolean insertar(Estudiante e) {
        ultimoError = "";
        String sql = "INSERT INTO Estudiantes (nombre_completo, carnet, anio_academico, id_carrera) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, e.getNombreCompleto());
            pstmt.setString(2, e.getCarnet());
            pstmt.setString(3, e.getAnioAcademico());
            pstmt.setInt(4, e.getIdCarrera());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException ex) {
            ultimoError = ex.getMessage();
            System.err.println("Error al insertar estudiante: " + ex.getMessage());
            ex.printStackTrace();
            return false;
        }
    }

    /**
     * Actualiza los datos de un estudiante existente.
     * @param e Estudiante con datos actualizados
     * @return true si la actualización fue exitosa
     */
    public boolean actualizar(Estudiante e) {
        String sql = "UPDATE Estudiantes SET nombre_completo = ?, carnet = ?, anio_academico = ?, id_carrera = ? WHERE id = ?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, e.getNombreCompleto());
            pstmt.setString(2, e.getCarnet());
            pstmt.setString(3, e.getAnioAcademico());
            pstmt.setInt(4, e.getIdCarrera());
            pstmt.setInt(5, e.getId());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.err.println("Error al actualizar estudiante: " + ex.getMessage());
            return false;
        }
    }

    /**
     * Elimina un estudiante por su ID.
     * @param id ID del estudiante a eliminar
     * @return true si la eliminación fue exitosa
     */
    public boolean eliminar(int id) {
        String sql = "DELETE FROM Estudiantes WHERE id = ?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.err.println("Error al eliminar estudiante: " + ex.getMessage());
            return false;
        }
    }

    /**
     * Busca estudiantes por carnet (búsqueda exacta).
     * @param carnet Carnet del estudiante
     * @return Lista de estudiantes encontrados
     */
    public List<Estudiante> buscarPorCarnet(String carnet) {
        List<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT e.id, e.nombre_completo, e.carnet, e.anio_academico, e.id_carrera, " +
                     "c.nombre AS nombre_carrera, e.fecha_registro " +
                     "FROM Estudiantes e INNER JOIN Carreras c ON e.id_carrera = c.id " +
                     "WHERE e.carnet LIKE ?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + carnet + "%");
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                lista.add(mapearEstudiante(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar por carnet: " + e.getMessage());
        }

        return lista;
    }

    /**
     * Busca estudiantes por nombre (búsqueda parcial).
     * @param nombre Nombre o parte del nombre
     * @return Lista de estudiantes encontrados
     */
    public List<Estudiante> buscarPorNombre(String nombre) {
        List<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT e.id, e.nombre_completo, e.carnet, e.anio_academico, e.id_carrera, " +
                     "c.nombre AS nombre_carrera, e.fecha_registro " +
                     "FROM Estudiantes e INNER JOIN Carreras c ON e.id_carrera = c.id " +
                     "WHERE e.nombre_completo LIKE ?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + nombre + "%");
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                lista.add(mapearEstudiante(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar por nombre: " + e.getMessage());
        }

        return lista;
    }

    /**
     * Lista todos los estudiantes con información de su carrera.
     * @return Lista completa de estudiantes
     */
    public List<Estudiante> listarTodos() {
        List<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT e.id, e.nombre_completo, e.carnet, e.anio_academico, e.id_carrera, " +
                     "c.nombre AS nombre_carrera, e.fecha_registro " +
                     "FROM Estudiantes e INNER JOIN Carreras c ON e.id_carrera = c.id " +
                     "ORDER BY e.id DESC";

        try (Connection conn = ConexionDB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(mapearEstudiante(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar estudiantes: " + e.getMessage());
        }

        return lista;
    }

    /**
     * Lista estudiantes filtrados por carrera.
     * @param idCarrera ID de la carrera
     * @return Lista de estudiantes de esa carrera
     */
    public List<Estudiante> listarPorCarrera(int idCarrera) {
        List<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT e.id, e.nombre_completo, e.carnet, e.anio_academico, e.id_carrera, " +
                     "c.nombre AS nombre_carrera, e.fecha_registro " +
                     "FROM Estudiantes e INNER JOIN Carreras c ON e.id_carrera = c.id " +
                     "WHERE e.id_carrera = ? ORDER BY e.nombre_completo";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idCarrera);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                lista.add(mapearEstudiante(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar por carrera: " + e.getMessage());
        }

        return lista;
    }

    /**
     * Lista estudiantes filtrados por año académico.
     * @param anio Año académico ("Primer Año" o "Segundo Año")
     * @return Lista de estudiantes de ese año
     */
    public List<Estudiante> listarPorAnio(String anio) {
        List<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT e.id, e.nombre_completo, e.carnet, e.anio_academico, e.id_carrera, " +
                     "c.nombre AS nombre_carrera, e.fecha_registro " +
                     "FROM Estudiantes e INNER JOIN Carreras c ON e.id_carrera = c.id " +
                     "WHERE e.anio_academico = ? ORDER BY e.nombre_completo";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, anio);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                lista.add(mapearEstudiante(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar por año: " + e.getMessage());
        }

        return lista;
    }

    /**
     * Lista estudiantes filtrados por carrera y año académico.
     * @param idCarrera ID de la carrera (0 para todas)
     * @param anio Año académico (null o vacío para todos)
     * @param busqueda Texto de búsqueda (null o vacío para todos)
     * @return Lista filtrada de estudiantes
     */
    public List<Estudiante> listarFiltrado(int idCarrera, String anio, String busqueda) {
        List<Estudiante> lista = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
            "SELECT e.id, e.nombre_completo, e.carnet, e.anio_academico, e.id_carrera, " +
            "c.nombre AS nombre_carrera, e.fecha_registro " +
            "FROM Estudiantes e INNER JOIN Carreras c ON e.id_carrera = c.id WHERE 1=1");

        List<Object> params = new ArrayList<>();

        if (idCarrera > 0) {
            sql.append(" AND e.id_carrera = ?");
            params.add(idCarrera);
        }
        if (anio != null && !anio.isEmpty() && !anio.equals("Todos")) {
            sql.append(" AND e.anio_academico = ?");
            params.add(anio);
        }
        if (busqueda != null && !busqueda.isEmpty()) {
            sql.append(" AND (e.nombre_completo LIKE ? OR e.carnet LIKE ?)");
            params.add("%" + busqueda + "%");
            params.add("%" + busqueda + "%");
        }

        sql.append(" ORDER BY e.id DESC");

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {

            for (int i = 0; i < params.size(); i++) {
                Object param = params.get(i);
                if (param instanceof Integer) {
                    pstmt.setInt(i + 1, (Integer) param);
                } else {
                    pstmt.setString(i + 1, (String) param);
                }
            }

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                lista.add(mapearEstudiante(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar filtrado: " + e.getMessage());
        }

        return lista;
    }

    /**
     * Cuenta el total de estudiantes registrados.
     * @return Total de estudiantes
     */
    public int contarTotal() {
        String sql = "SELECT COUNT(*) AS total FROM Estudiantes";

        try (Connection conn = ConexionDB.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (SQLException e) {
            System.err.println("Error al contar total: " + e.getMessage());
        }

        return 0;
    }

    /**
     * Cuenta los estudiantes de una carrera específica.
     * @param idCarrera ID de la carrera
     * @return Cantidad de estudiantes
     */
    public int contarPorCarrera(int idCarrera) {
        String sql = "SELECT COUNT(*) AS total FROM Estudiantes WHERE id_carrera = ?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idCarrera);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (SQLException e) {
            System.err.println("Error al contar por carrera: " + e.getMessage());
        }

        return 0;
    }

    /**
     * Verifica si ya existe un estudiante con el carnet dado.
     * @param carnet Carnet a verificar
     * @param excludeId ID a excluir de la búsqueda (para edición), 0 para no excluir
     * @return true si el carnet ya existe
     */
    public boolean existeCarnet(String carnet, int excludeId) {
        String sql = "SELECT COUNT(*) AS total FROM Estudiantes WHERE carnet = ? AND id != ?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, carnet);
            pstmt.setInt(2, excludeId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("total") > 0;
            }
        } catch (SQLException e) {
            System.err.println("Error al verificar carnet: " + e.getMessage());
        }

        return false;
    }

    /**
     * Mapea un ResultSet a un objeto Estudiante.
     */
    private Estudiante mapearEstudiante(ResultSet rs) throws SQLException {
        Estudiante e = new Estudiante();
        e.setId(rs.getInt("id"));
        e.setNombreCompleto(rs.getString("nombre_completo"));
        e.setCarnet(rs.getString("carnet"));
        e.setAnioAcademico(rs.getString("anio_academico"));
        e.setIdCarrera(rs.getInt("id_carrera"));
        e.setNombreCarrera(rs.getString("nombre_carrera"));

        Timestamp ts = rs.getTimestamp("fecha_registro");
        if (ts != null) {
            e.setFechaRegistro(ts.toLocalDateTime());
        }

        return e;
    }
}
