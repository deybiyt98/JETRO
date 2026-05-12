

import java.sql.*;

public class DetallePedidoDAO {

    public void listarDetalles() {
        Connection conexion = ConexionDB.obtenerConexion();
        if (conexion != null) {
            try {
                Statement stmt = conexion.createStatement();
                String sql = "SELECT dp.id_detalle, c.nombre AS cliente, p.id_pedido, " +
                             "pr.nombre AS producto, dp.cantidad, dp.subtotal " +
                             "FROM detalle_pedido dp " +
                             "JOIN pedidos p ON p.id_pedido = dp.id_pedido " +
                             "JOIN clientes c ON c.id_cliente = p.id_cliente " +
                             "JOIN productos pr ON pr.id_producto = dp.id_producto";
                ResultSet rs = stmt.executeQuery(sql);
                System.out.println("\n===== DETALLE PEDIDOS =====");
                while (rs.next()) {
                    System.out.println(rs.getInt("id_detalle") + " | " +
                        rs.getString("cliente") + " | Pedido:" +
                        rs.getInt("id_pedido") + " | " +
                        rs.getString("producto") + " | Cant:" +
                        rs.getInt("cantidad") + " | $" +
                        rs.getDouble("subtotal"));
                }
                rs.close(); stmt.close();
            } catch (SQLException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conexion);
        }
    }

    public void insertarDetalle(DetallePedido d) {
        Connection conexion = ConexionDB.obtenerConexion();
        if (conexion != null) {
            try {
                String sql = "INSERT INTO detalle_pedido (id_pedido, id_producto, cantidad, precio_unitario, subtotal) VALUES (?,?,?,?,?)";
                PreparedStatement ps = conexion.prepareStatement(sql);
                ps.setInt(1, d.getIdPedido());
                ps.setInt(2, d.getIdProducto());
                ps.setInt(3, d.getCantidad());
                ps.setDouble(4, d.getPrecioUnitario());
                ps.setDouble(5, d.getSubtotal());
                int filas = ps.executeUpdate();
                if (filas > 0) System.out.println("✅ Detalle insertado.");
                ps.close();
            } catch (SQLException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conexion);
        }
    }

    public void eliminarDetalle(int id) {
        Connection conexion = ConexionDB.obtenerConexion();
        if (conexion != null) {
            try {
                PreparedStatement ps = conexion.prepareStatement("DELETE FROM detalle_pedido WHERE id_detalle=?");
                ps.setInt(1, id);
                int filas = ps.executeUpdate();
                if (filas > 0) System.out.println("✅ Detalle eliminado ID: " + id);
                ps.close();
            } catch (SQLException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conexion);
        }
    }
}