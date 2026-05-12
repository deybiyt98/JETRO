import java.sql.*;

public class PagoDAO {

    public void listarPagos() {
        Connection conexion = ConexionDB.obtenerConexion();
        if (conexion != null) {
            try {
                Statement stmt = conexion.createStatement();
                String sql = "SELECT pg.id_pago, c.nombre AS cliente, pg.fecha_pago, pg.metodo_pago, pg.monto " +
                             "FROM pagos pg " +
                             "JOIN ventas v ON v.id_venta = pg.id_venta " +
                             "JOIN pedidos p ON p.id_pedido = v.id_pedido " +
                             "JOIN clientes c ON c.id_cliente = p.id_cliente";
                ResultSet rs = stmt.executeQuery(sql);
                System.out.println("\n===== PAGOS =====");
                while (rs.next()) {
                    System.out.println(rs.getInt("id_pago") + " | " +
                        rs.getString("cliente") + " | " +
                        rs.getString("fecha_pago") + " | " +
                        rs.getString("metodo_pago") + " | $" +
                        rs.getDouble("monto"));
                }
                rs.close(); stmt.close();
            } catch (SQLException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conexion);
        }
    }

    public void insertarPago(Pago p) {
        Connection conexion = ConexionDB.obtenerConexion();
        if (conexion != null) {
            try {
                String sql = "INSERT INTO pagos (id_venta, metodo_pago, monto, referencia) VALUES (?,?,?,?)";
                PreparedStatement ps = conexion.prepareStatement(sql);
                ps.setInt(1, p.getIdVenta());
                ps.setString(2, p.getMetodoPago());
                ps.setDouble(3, p.getMonto());
                ps.setString(4, p.getReferencia());
                int filas = ps.executeUpdate();
                if (filas > 0) System.out.println("✅ Pago insertado.");
                ps.close();
            } catch (SQLException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conexion);
        }
    }

    public void eliminarPago(int id) {
        Connection conexion = ConexionDB.obtenerConexion();
        if (conexion != null) {
            try {
                PreparedStatement ps = conexion.prepareStatement("DELETE FROM pagos WHERE id_pago=?");
                ps.setInt(1, id);
                int filas = ps.executeUpdate();
                if (filas > 0) System.out.println("✅ Pago eliminado ID: " + id);
                ps.close();
            } catch (SQLException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conexion);
        }
    }

    public void actualizarPago(Pago pago) {
        Connection conexion = ConexionDB.obtenerConexion();
        if (conexion != null) {
            try {
                PreparedStatement ps = conexion.prepareStatement(
                    "UPDATE pagos SET id_venta=?, metodo_pago=?, monto=?, referencia=? WHERE id_pago=?"
                );
                ps.setInt(1, pago.getIdVenta());
                ps.setString(2, pago.getMetodoPago());
                ps.setDouble(3, pago.getMonto());
                ps.setString(4, pago.getReferencia());
                ps.setInt(5, pago.getIdPago());
                int filas = ps.executeUpdate();
                if (filas > 0) System.out.println("✅ Pago actualizado ID: " + pago.getIdPago());
                ps.close();
            } catch (SQLException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conexion);
        }
    }
}