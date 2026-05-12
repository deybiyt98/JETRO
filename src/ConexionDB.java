

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    private static final String URL     = "jdbc:mysql://localhost:3306/jetro";
    private static final String USUARIO = "root";
    private static final String CLAVE   = "root"; // ← cambia esto

    public static Connection obtenerConexion() {
        Connection conexion = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(URL, USUARIO, CLAVE);
            System.out.println("✅ Conexión exitosa a la BD jetro");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ Driver no encontrado. Verifica el .jar");
        } catch (SQLException e) {
            System.out.println("❌ Error SQL: " + e.getMessage());
        }
        return conexion;
    }

    public static void cerrarConexion(Connection conexion) {
        if (conexion != null) {
            try {
                conexion.close();
                System.out.println("🔒 Conexión cerrada.");
            } catch (SQLException e) {
                System.out.println("❌ Error al cerrar: " + e.getMessage());
            }
        }
    }
}