package modelo.conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionDB {

    private static final String URL = "jdbc:mysql://localhost:3306/backend?serverTimezone=UTC";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "1020";

    public static Connection obtenerConexion() {
        Connection conexion = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            System.out.println("Conexión exitosa a MySQL");
        } catch (Exception error) {
            System.out.println("Error al conectar");
            error.printStackTrace();
        }
        return conexion;
    }
}