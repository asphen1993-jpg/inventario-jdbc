package co.edu.sena.inventario.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Administra la conexión JDBC con la base de datos MySQL.
 * Los valores pueden sobrescribirse con variables de entorno: DB_URL, DB_USUARIO y DB_CLAVE.
 */
public final class ConexionBD {

    private static final String URL_POR_DEFECTO =
            "jdbc:mysql://localhost:3306/inventario_db?serverTimezone=UTC&allowPublicKeyRetrieval=true&useSSL=false";
    private static final String USUARIO_POR_DEFECTO = "root";
    private static final String CLAVE_POR_DEFECTO = "";

    private ConexionBD() {
        // Clase utilitaria: no se instancia.
    }

    /**
     * Obtiene una nueva conexión a la base de datos.
     * Quien la solicite debe cerrarla, preferiblemente con try-with-resources.
     *
     * @return conexión activa con la base de datos
     * @throws SQLException si no es posible conectarse
     */
    public static Connection obtenerConexion() throws SQLException {
        String url = System.getenv().getOrDefault("DB_URL", URL_POR_DEFECTO);
        String usuario = System.getenv().getOrDefault("DB_USUARIO", USUARIO_POR_DEFECTO);
        String clave = System.getenv().getOrDefault("DB_CLAVE", CLAVE_POR_DEFECTO);
        return DriverManager.getConnection(url, usuario, clave);
    }
}
