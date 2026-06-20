package com.esfeagape.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase utilitaria para gestionar la conexión a SQL Server.
 * Utiliza JDBC con el driver mssql-jdbc de Microsoft.
 */
public class ConexionDB {

    // ============================================================
    // CONFIGURACIÓN DE CONEXIÓN - Modificar según tu entorno
    // ============================================================
  private static final String SERVIDOR = "TESH\\SQLEXPRESS";
private static final String PUERTO = "1433";
private static final String BASE_DATOS = "ESFE_AGAPE_DB";

// Windows Authentication
private static final boolean USAR_WINDOWS_AUTH = false;

// SQL Server Authentication
private static final String USUARIO = "sa";
private static final String CONTRASENA = "123456";
    /**
     * Obtiene una conexión a la base de datos SQL Server.
     * @return Connection objeto de conexión activo
     * @throws SQLException si no se puede establecer la conexión
     */
    public static Connection getConnection() throws SQLException {
        String url;

        if (USAR_WINDOWS_AUTH) {
            url = String.format(
                "jdbc:sqlserver://%s:%s;databaseName=%s;integratedSecurity=true;encrypt=true;trustServerCertificate=true",
                SERVIDOR, PUERTO, BASE_DATOS
            );
            return DriverManager.getConnection(url);
        } else {
            url = String.format(
                "jdbc:sqlserver://%s:%s;databaseName=%s;encrypt=true;trustServerCertificate=true",
                SERVIDOR, PUERTO, BASE_DATOS
            );
            return DriverManager.getConnection(url, USUARIO, CONTRASENA);
        }
    }

    /**
     * Prueba la conexión a la base de datos.
     * @return true si la conexión fue exitosa
     */
    public static boolean probarConexion() {
        try (Connection conn = getConnection()) {
            System.out.println("✓ Conexión exitosa a SQL Server: " + BASE_DATOS);
            return true;
        } catch (SQLException e) {
            System.err.println("✗ Error de conexión: " + e.getMessage());
            return false;
        }
    }

    /**
     * Cierra una conexión de forma segura.
     * @param conn la conexión a cerrar
     */
    public static void cerrarConexion(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar conexión: " + e.getMessage());
            }
        }
    }
}
