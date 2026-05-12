

import java.sql.*;

public class VentaDAO {

    public void listarVentas() {
        Connection conexion = ConexionDB.obtenerConexion();
        if (conexion != null) {
            try {
                Statement stmt = conexion.createStatement();
                String sql = "SELECT v.id_venta, c.nombre AS cliente, v.fecha_venta, v.total, v.estado " +
                             "FROM ventas v " +
                             "JOIN pedidos p ON p.id_pedido = v.id_pedido " +
                             "JOIN clientes c ON c.id_cliente = p.id_cliente";
                ResultSet rs = stmt.executeQuery(sql);
                System.out.println("\n===== VENTAS =====");
                while (rs.next()) {
                    System.out.println(rs.getInt("id_venta") + " | " +
                        rs.getString("cliente") + " | " +
                        rs.getString("fecha_venta") + " | $" +
                        rs.getDouble("total") + " | " +
                        rs.getString("estado"));
                }
                rs.close(); stmt.close();
            } catch (SQLException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conexion);
        }
    }

    public void insertarVenta(Venta v) {
        Connection conexion = ConexionDB.obtenerConexion();
        if (conexion != null) {
            try {
                String sql = "INSERT INTO ventas (id_pedido, total, estado) VALUES (?,?,?)";
                PreparedStatement ps = conexion.prepareStatement(sql);
                ps.setInt(1, v.getIdPedido());
                ps.setDouble(2, v.getTotal());
                ps.setString(3, v.getEstado());
                int filas = ps.executeUpdate();
                if (filas > 0) System.out.println("✅ Venta insertada.");
                ps.close();
            } catch (SQLException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conexion);
        }
    }

    public void actualizarVenta(Venta v) {
        Connection conexion = ConexionDB.obtenerConexion();
        if (conexion != null) {
            try {
                String sql = "UPDATE ventas SET total=?, estado=? WHERE id_venta=?";
                PreparedStatement ps = conexion.prepareStatement(sql);
                ps.setDouble(1, v.getTotal());
                ps.setString(2, v.getEstado());
                ps.setInt(3, v.getIdVenta());
                int filas = ps.executeUpdate();
                if (filas > 0) System.out.println("✅ Venta actualizada ID: " + v.getIdVenta());
                ps.close();
            } catch (SQLException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conexion);
        }
    }

    public void eliminarVenta(int id) {
        Connection conexion = ConexionDB.obtenerConexion();
        if (conexion != null) {
            try {
                PreparedStatement ps = conexion.prepareStatement("DELETE FROM ventas WHERE id_venta=?");
                ps.setInt(1, id);
                int filas = ps.executeUpdate();
                if (filas > 0) System.out.println("✅ Venta eliminada ID: " + id);
                ps.close();
            } catch (SQLException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conexion);
        }
    }
}