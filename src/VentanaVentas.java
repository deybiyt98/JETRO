
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class VentanaVentas extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    private JComboBox<String> cmbPedido;
    private JComboBox<String> cmbEstado;
    private JTextField txtTotal;
    private int[] pedidoIds;

    public VentanaVentas() {
        setTitle("Gestión de Ventas — JETRO");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panelForm = new JPanel(new GridLayout(7, 2, 8, 8));
        panelForm.setBorder(BorderFactory.createTitledBorder("Datos de la Venta"));
        panelForm.setPreferredSize(new Dimension(290, 0));

        cmbPedido  = new JComboBox<>();
        txtTotal   = new JTextField();
        cmbEstado  = new JComboBox<>(new String[]{"pendiente", "pagada", "anulada"});

        panelForm.add(new JLabel("Pedido:"));  panelForm.add(cmbPedido);
        panelForm.add(new JLabel("Total:"));   panelForm.add(txtTotal);
        panelForm.add(new JLabel("Estado:"));  panelForm.add(cmbEstado);

        JButton btnGuardar    = new JButton("💾 Guardar");
        JButton btnActualizar = new JButton("✏️ Actualizar");
        JButton btnEliminar   = new JButton("🗑 Eliminar");
        JButton btnLimpiar    = new JButton("🔄 Limpiar");

        panelForm.add(btnGuardar);
        panelForm.add(btnActualizar);
        panelForm.add(btnEliminar);
        panelForm.add(btnLimpiar);


        modelo = new DefaultTableModel(
            new String[]{"ID", "Pedido", "Cliente", "Fecha", "Total", "Estado"}, 0
        );
        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        setLayout(new BorderLayout(10, 10));
        add(panelForm, BorderLayout.WEST);
        add(scroll, BorderLayout.CENTER);

        cargarPedidos();
        cargarTabla();

        tabla.getSelectionModel().addListSelectionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila >= 0) {
                txtTotal.setText(modelo.getValueAt(fila, 4).toString());
                cmbEstado.setSelectedItem(modelo.getValueAt(fila, 5).toString());
            }
        });

        btnGuardar.addActionListener(e -> guardarVenta());
        btnActualizar.addActionListener(e -> actualizarVenta());
        btnEliminar.addActionListener(e -> eliminarVenta());
        btnLimpiar.addActionListener(e -> limpiarFormulario());

    }

    private void cargarPedidos() {
        Connection cx = ConexionDB.obtenerConexion();
        if (cx != null) {
            try {
                ResultSet rs = cx.createStatement().executeQuery(
                    "SELECT p.id_pedido, c.nombre FROM pedidos p " +
                    "JOIN clientes c ON c.id_cliente = p.id_cliente ORDER BY p.id_pedido");
                java.util.List<Integer> ids = new java.util.ArrayList<>();
                while (rs.next()) {
                    cmbPedido.addItem("Pedido #" + rs.getInt("id_pedido") + " — " + rs.getString("nombre"));
                    ids.add(rs.getInt("id_pedido"));
                }
                pedidoIds = ids.stream().mapToInt(i -> i).toArray();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(cx);
        }
    }

    private void cargarTabla() {
        modelo.setRowCount(0);
        Connection cx = ConexionDB.obtenerConexion();
        if (cx != null) {
            try {
                ResultSet rs = cx.createStatement().executeQuery(
                    "SELECT v.id_venta, v.id_pedido, c.nombre AS cliente, " +
                    "v.fecha_venta, v.total, v.estado " +
                    "FROM ventas v " +
                    "JOIN pedidos p ON p.id_pedido = v.id_pedido " +
                    "JOIN clientes c ON c.id_cliente = p.id_cliente " +
                    "ORDER BY v.fecha_venta DESC");
                while (rs.next()) {
                    modelo.addRow(new Object[]{
                        rs.getInt("id_venta"),
                        rs.getInt("id_pedido"),
                        rs.getString("cliente"),
                        rs.getString("fecha_venta"),
                        rs.getDouble("total"),
                        rs.getString("estado")
                    });
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(cx);
        }
    }

    private void guardarVenta() {
        String totalStr = txtTotal.getText().trim();
        String estado   = cmbEstado.getSelectedItem().toString();
        int idPedido    = pedidoIds[cmbPedido.getSelectedIndex()];

        if (totalStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El total es obligatorio.");
            return;
        }
        double total;
        try {
            total = Double.parseDouble(totalStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El total debe ser un número.");
            return;
        }

        int fila = tabla.getSelectedRow();
        VentaDAO dao = new VentaDAO();

        if (fila >= 0) {
            int id = (int) modelo.getValueAt(fila, 0);
            dao.actualizarVenta(new Venta(id, idPedido, null, total, estado));
            JOptionPane.showMessageDialog(this, "✅ Venta actualizada.");
        } else {
            dao.insertarVenta(new Venta(0, idPedido, null, total, estado));
            JOptionPane.showMessageDialog(this, "✅ Venta guardada.");
        }

        cargarTabla();
        limpiarFormulario();
    }

    private void eliminarVenta() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona una venta de la tabla.");
            return;
        }
        int id = (int) modelo.getValueAt(fila, 0);
        int confirmar = JOptionPane.showConfirmDialog(this,
            "¿Eliminar venta ID " + id + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirmar == JOptionPane.YES_OPTION) {
            new VentaDAO().eliminarVenta(id);
            JOptionPane.showMessageDialog(this, "✅ Venta eliminada.");
            cargarTabla();
            limpiarFormulario();
        }
    }

    private void limpiarFormulario() {
        cmbPedido.setSelectedIndex(0);
        txtTotal.setText("");
        cmbEstado.setSelectedIndex(0);
        tabla.clearSelection();
    }


    private void actualizarVenta() {
    int fila = tabla.getSelectedRow();
    if (fila < 0) {
        JOptionPane.showMessageDialog(this,
            "Selecciona una venta de la tabla para actualizar.");
        return;
    }

    String totalStr = txtTotal.getText().trim();
    String estado   = cmbEstado.getSelectedItem().toString();

    if (totalStr.isEmpty()) {
        JOptionPane.showMessageDialog(this, "El total es obligatorio.");
        return;
    }

    double total;
    try {
        total = Double.parseDouble(totalStr);
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "El total debe ser un número.");
        return;
    }

    int idVenta  = (int) modelo.getValueAt(fila, 0);
    int idPedido = (int) modelo.getValueAt(fila, 1);

    new VentaDAO().actualizarVenta(
        new Venta(idVenta, idPedido, null, total, estado)
    );
    JOptionPane.showMessageDialog(this, "✅ Venta actualizada correctamente.");
    cargarTabla();
    limpiarFormulario();
}
}