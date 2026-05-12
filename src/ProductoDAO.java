import java.sql.*;

public class ProductoDAO {

    public void listarProductos() {
        Connection conexion = ConexionDB.obtenerConexion();
        if (conexion != null) {
            try {
                Statement stmt = conexion.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM productos");
                System.out.println("\n===== PRODUCTOS =====");
                while (rs.next()) {
                    System.out.println(rs.getInt("id_producto") + " | " +
                        rs.getString("nombre") + " | " +
                        rs.getString("tipo") + " | $" +
                        rs.getDouble("precio"));
                }
                rs.close(); stmt.close();
            } catch (SQLException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conexion);
        }
    }

    public void insertarProducto(Producto p) {
        Connection conexion = ConexionDB.obtenerConexion();
        if (conexion != null) {
            try {
                String sql = "INSERT INTO productos (nombre, tipo, precio, descripcion, estado) VALUES (?,?,?,?,?)";
                PreparedStatement ps = conexion.prepareStatement(sql);
                ps.setString(1, p.getNombre());
                ps.setString(2, p.getTipo());
                ps.setDouble(3, p.getPrecio());
                ps.setString(4, p.getDescripcion());
                ps.setString(5, p.getEstado());
                int filas = ps.executeUpdate();
                if (filas > 0) System.out.println("✅ Producto insertado: " + p.getNombre());
                ps.close();
            } catch (SQLException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conexion);
        }
    }

    public void actualizarProducto(Producto p) {
        Connection conexion = ConexionDB.obtenerConexion();
        if (conexion != null) {
            try {
                String sql = "UPDATE productos SET nombre=?, tipo=?, precio=?, descripcion=?, estado=? WHERE id_producto=?";
                PreparedStatement ps = conexion.prepareStatement(sql);
                ps.setString(1, p.getNombre());
                ps.setString(2, p.getTipo());
                ps.setDouble(3, p.getPrecio());
                ps.setString(4, p.getDescripcion());
                ps.setString(5, p.getEstado());
                ps.setInt(6, p.getIdProducto());
                int filas = ps.executeUpdate();
                if (filas > 0) System.out.println("✅ Producto actualizado ID: " + p.getIdProducto());
                ps.close();
            } catch (SQLException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conexion);
        }
    }

    public void eliminarProducto(int id) {
        Connection conexion = ConexionDB.obtenerConexion();
        if (conexion != null) {
            try {
                PreparedStatement ps = conexion.prepareStatement("DELETE FROM productos WHERE id_producto=?");
                ps.setInt(1, id);
                int filas = ps.executeUpdate();
                if (filas > 0) System.out.println("✅ Producto eliminado ID: " + id);
                ps.close();
            } catch (SQLException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conexion);
        }
    }
}