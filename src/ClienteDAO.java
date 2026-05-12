
import java.sql.*;

public class ClienteDAO {

    public void listarClientes() {
        Connection conexion = ConexionDB.obtenerConexion();
        if (conexion != null) {
            try {
                Statement stmt = conexion.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM clientes");
                System.out.println("\n===== CLIENTES =====");
                while (rs.next()) {
                    System.out.println(rs.getInt("id_cliente") + " | " +
                        rs.getString("nombre") + " | " +
                        rs.getString("telefono") + " | " +
                        rs.getString("correo"));
                }
                rs.close(); stmt.close();
            } catch (SQLException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conexion);
        }
    }

    public void insertarCliente(Cliente c) {
        Connection conexion = ConexionDB.obtenerConexion();
        if (conexion != null) {
            try {
                String sql = "INSERT INTO clientes (nombre, telefono, correo, direccion) VALUES (?,?,?,?)";
                PreparedStatement ps = conexion.prepareStatement(sql);
                ps.setString(1, c.getNombre());
                ps.setString(2, c.getTelefono());
                ps.setString(3, c.getCorreo());
                ps.setString(4, c.getDireccion());
                int filas = ps.executeUpdate();
                if (filas > 0) System.out.println("✅ Cliente insertado: " + c.getNombre());
                ps.close();
            } catch (SQLException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conexion);
        }
    }

    public void actualizarCliente(Cliente c) {
        Connection conexion = ConexionDB.obtenerConexion();
        if (conexion != null) {
            try {
                String sql = "UPDATE clientes SET nombre=?, telefono=?, correo=?, direccion=? WHERE id_cliente=?";
                PreparedStatement ps = conexion.prepareStatement(sql);
                ps.setString(1, c.getNombre());
                ps.setString(2, c.getTelefono());
                ps.setString(3, c.getCorreo());
                ps.setString(4, c.getDireccion());
                ps.setInt(5, c.getIdCliente());
                int filas = ps.executeUpdate();
                if (filas > 0) System.out.println("✅ Cliente actualizado ID: " + c.getIdCliente());
                ps.close();
            } catch (SQLException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conexion);
        }
    }

    public void eliminarCliente(int id) {
        Connection conexion = ConexionDB.obtenerConexion();
        if (conexion != null) {
            try {
                PreparedStatement ps = conexion.prepareStatement("DELETE FROM clientes WHERE id_cliente=?");
                ps.setInt(1, id);
                int filas = ps.executeUpdate();
                if (filas > 0) System.out.println("✅ Cliente eliminado ID: " + id);
                ps.close();
            } catch (SQLException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conexion);
        }
    }
}