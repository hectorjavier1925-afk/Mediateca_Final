package mediateca.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import org.apache.log4j.Logger;

public class ConexionDB {

    private static final Logger logger = Logger.getLogger(ConexionDB.class);

    private static final String URL      = "jdbc:mysql://localhost:3306/mediateca";
    private static final String USUARIO  = "root";
    private static final String PASSWORD = "1234";

    private static Connection conexion = null;

    public static Connection getConexion() {
        try {
            if (conexion == null || conexion.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
                logger.info("Conexión a la base de datos establecida correctamente.");
            }
        } catch (ClassNotFoundException e) {
            logger.error("Driver MySQL no encontrado: " + e.getMessage(), e);
        } catch (SQLException e) {
            logger.error("Error al conectar con la base de datos: " + e.getMessage(), e);
        }
        return conexion;
    }

    public static void cerrarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
                logger.info("Conexión cerrada correctamente.");
            }
        } catch (SQLException e) {
            logger.error("Error al cerrar la conexión: " + e.getMessage(), e);
        }
    }
}
