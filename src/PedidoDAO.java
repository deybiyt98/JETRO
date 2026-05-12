

import java.sql.*;

public class PedidoDAO {

    public void listarPedidos() {
        Connection conexion = ConexionDB.obtenerConexion();
        if (conexion != null) {
            try {
                Statement stmt = conexion.createStatement();
                String sql = "SELECT p.id_pedido, c.nombre AS cliente, p.fecha, p.estado " +
                             "FROM pedidos p JOIN clientes c ON c.id_cliente = p.id_cliente";
                ResultSet rs = stmt.executeQuery(sql);
                System.out.println("\n===== PEDIDOS =====");
                while (rs.next()) {
                    System.out.println(rs.getInt("id_pedido") + " | " +
                        rs.getString("cliente") + " | " +
                        rs.getString("fecha") + " | " +
                        rs.getString("estado"));
                }
                rs.close(); stmt.close();
            } catch (SQLException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conexion);
        }
    }

    public void insertarPedido(Pedido p) {
        Connection conexion = ConexionDB.obtenerConexion();
        if (conexion != null) {
            try {
                String sql = "INSERT INTO pedidos (id_cliente, estado, observaciones) VALUES (?,?,?)";
                PreparedStatement ps = conexion.prepareStatement(sql);
                ps.setInt(1, p.getIdCliente());
                ps.setString(2, p.getEstado());
                ps.setString(3, p.getObservaciones());
                int filas = ps.executeUpdate();
                if (filas > 0) System.out.println("✅ Pedido insertado para cliente ID: " + p.getIdCliente());
                ps.close();
            } catch (SQLException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conexion);
        }
    }

    public void actualizarPedido(Pedido p) {
        Connection conexion = ConexionDB.obtenerConexion();
        if (conexion != null) {
            try {
                String sql = "UPDATE pedidos SET estado=?, observaciones=? WHERE id_pedido=?";
                PreparedStatement ps = conexion.prepareStatement(sql);
                ps.setString(1, p.getEstado());
                ps.setString(2, p.getObservaciones());
                ps.setInt(3, p.getIdPedido());
                int filas = ps.executeUpdate();
                if (filas > 0) System.out.println("✅ Pedido actualizado ID: " + p.getIdPedido());
                ps.close();
            } catch (SQLException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conexion);
        }
    }

    public void eliminarPedido(int id) {
        Connection conexion = ConexionDB.obtenerConexion();
        if (conexion != null) {
            try {
                PreparedStatement ps = conexion.prepareStatement("DELETE FROM pedidos WHERE id_pedido=?");
                ps.setInt(1, id);
                int filas = ps.executeUpdate();
                if (filas > 0) System.out.println("✅ Pedido eliminado ID: " + id);
                ps.close();
            } catch (SQLException e) {
                System.out.println("❌ Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conexion);
        }
    }
}