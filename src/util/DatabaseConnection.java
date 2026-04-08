package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Conexión a Base de Datos SQLite - Capa Util
 * 
 * Principio SOLID aplicado:
 * - S (Single Responsibility): Solo gestiona la conexión a la BD.
 * 
 * Patrón: Singleton — una sola instancia de conexión.
 */
public class DatabaseConnection {

    private static final String URL = "jdbc:sqlite:productos.db";
    private static Connection connection;

    // Constructor privado (Singleton)
    private DatabaseConnection() {}

    /**
     * Obtiene la conexión a la base de datos SQLite.
     * Si no existe, la crea automáticamente.
     */
    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                Class.forName("org.sqlite.JDBC");
                connection = DriverManager.getConnection(URL);
                System.out.println("✅ Conexión a SQLite establecida.");
            } catch (ClassNotFoundException e) {
                throw new SQLException("Driver SQLite no encontrado: " + e.getMessage());
            }
        }
        return connection;
    }

    /**
     * Cierra la conexión a la base de datos.
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("🔴 Conexión a SQLite cerrada.");
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar la conexión: " + e.getMessage());
        }
    }
}
