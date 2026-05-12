
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class VentanaPagos extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    private JComboBox<String> cmbVenta;
    private JComboBox<String> cmbMetodo;
    private JTextField txtMonto, txtReferencia;
    private int[] ventaIds;

    public VentanaPagos() {
        setTitle("Gestión de Pagos — JETRO");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panelForm = new JPanel(new GridLayout(8, 2, 8, 8));
        panelForm.setBorder(BorderFactory.createTitledBorder("Datos del Pago"));
        panelForm.setPreferredSize(new Dimension(300, 0));

        cmbVenta     = new JComboBox<>();
        cmbMetodo    = new JComboBox<>(new String[]{"efectivo", "transferencia", "tarjeta", "nequi"});
        txtMonto     = new JTextField();
        txtReferencia= new JTextField();

        panelForm.add(new JLabel("Venta:"));       panelForm.add(cmbVenta);
        panelForm.add(new JLabel("Método pago:")); panelForm.add(cmbMetodo);
        panelForm.add(new JLabel("Monto:"));       panelForm.add(txtMonto);
        panelForm.add(new JLabel("Referencia:"));  panelForm.add(txtReferencia);

        JButton btnGuardar    = new JButton("💾 Guardar");
        JButton btnActualizar = new JButton("✏️ Actualizar");
        JButton btnEliminar   = new JButton("🗑 Eliminar");
        JButton btnLimpiar    = new JButton("🔄 Limpiar");

        panelForm.add(btnGuardar);
        panelForm.add(btnActualizar);
        panelForm.add(btnEliminar);
        panelForm.add(btnLimpiar);



        modelo = new DefaultTableModel(
            new String[]{"ID", "Venta", "Cliente", "Fecha", "Método", "Monto", "Referencia"}, 0
        );
        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        setLayout(new BorderLayout(10, 10));
        add(panelForm, BorderLayout.WEST);
        add(scroll, BorderLayout.CENTER);

        cargarVentas();
        cargarTabla();

        tabla.getSelectionModel().addListSelectionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila >= 0) {
                cmbMetodo.setSelectedItem(modelo.getValueAt(fila, 4).toString());
                txtMonto.setText(modelo.getValueAt(fila, 5).toString());
                Object ref = modelo.getValueAt(fila, 6);
                txtReferencia.setText(ref != null ? ref.toString() : "");
            }
        });

        btnGuardar.addActionListener(e -> guardarPago());
        btnActualizar.addActionListener(e -> actualizarPago());
        btnEliminar.addActionListener(e -> eliminarPago());
        btnLimpiar.addActionListener(e -> limpiarFormulario());

    
    }

    private void cargarVentas() {
        Connection cx = ConexionDB.obtenerConexion();
        if (cx != null) {
            try {
                ResultSet rs = cx.createStatement().executeQuery(
                    "SELECT v.id_venta, c.nombre, v.total FROM ventas v " +
                    "JOIN pedidos p ON p.id_pedido = v.id_pedido " +
                    "JOIN clientes c ON c.id_cliente = p.id_cliente " +
                    "ORDER BY v.id_venta");
                java.util.List<Integer> ids = new java.util.ArrayList<>();
                while (rs.next()) {
                    cmbVenta.addItem("Venta #" + rs.getInt("id_venta") +
                        " — " + rs.getString("nombre") +
                        " ($" + rs.getDouble("total") + ")");
                    ids.add(rs.getInt("id_venta"));
                }
                ventaIds = ids.stream().mapToInt(i -> i).toArray();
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
                    "SELECT pg.id_pago, pg.id_venta, c.nombre AS cliente, " +
                    "pg.fecha_pago, pg.metodo_pago, pg.monto, pg.referencia " +
                    "FROM pagos pg " +
                    "JOIN ventas v ON v.id_venta = pg.id_venta " +
                    "JOIN pedidos p ON p.id_pedido = v.id_pedido " +
                    "JOIN clientes c ON c.id_cliente = p.id_cliente " +
                    "ORDER BY pg.fecha_pago DESC");
                while (rs.next()) {
                    modelo.addRow(new Object[]{
                        rs.getInt("id_pago"),
                        rs.getInt("id_venta"),
                        rs.getString("cliente"),
                        rs.getString("fecha_pago"),
                        rs.getString("metodo_pago"),
                        rs.getDouble("monto"),
                        rs.getString("referencia")
                    });
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(cx);
        }
    }

    private void guardarPago() {
        String montoStr  = txtMonto.getText().trim();
        String metodo    = cmbMetodo.getSelectedItem().toString();
        String referencia= txtReferencia.getText().trim();
        int idVenta      = ventaIds[cmbVenta.getSelectedIndex()];

        if (montoStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El monto es obligatorio.");
            return;
        }
        double monto;
        try {
            monto = Double.parseDouble(montoStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El monto debe ser un número.");
            return;
        }

        new PagoDAO().insertarPago(new Pago(0, idVenta, null, metodo, monto,
            referencia.isEmpty() ? null : referencia));
        JOptionPane.showMessageDialog(this, "✅ Pago registrado.");
        cargarTabla();
        limpiarFormulario();
    }

    private void eliminarPago() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un pago de la tabla.");
            return;
        }
        int id = (int) modelo.getValueAt(fila, 0);
        int confirmar = JOptionPane.showConfirmDialog(this,
            "¿Eliminar pago ID " + id + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirmar == JOptionPane.YES_OPTION) {
            new PagoDAO().eliminarPago(id);
            JOptionPane.showMessageDialog(this, "✅ Pago eliminado.");
            cargarTabla();
            limpiarFormulario();
        }
    }

    private void limpiarFormulario() {
        cmbVenta.setSelectedIndex(0);
        cmbMetodo.setSelectedIndex(0);
        txtMonto.setText("");
        txtReferencia.setText("");
        tabla.clearSelection();
    }

    private void actualizarPago() {
    int fila = tabla.getSelectedRow();
    if (fila < 0) {
        JOptionPane.showMessageDialog(this,
            "Selecciona un pago de la tabla para actualizar.");
        return;
    }

    String montoStr   = txtMonto.getText().trim();
    String metodo     = cmbMetodo.getSelectedItem().toString();
    String referencia = txtReferencia.getText().trim();

    if (montoStr.isEmpty()) {
        JOptionPane.showMessageDialog(this, "El monto es obligatorio.");
        return;
    }

    double monto;
    try {
        monto = Double.parseDouble(montoStr);
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "El monto debe ser un número.");
        return;
    }

    int idPago  = (int) modelo.getValueAt(fila, 0);
    int idVenta = (int) modelo.getValueAt(fila, 1);

    new PagoDAO().actualizarPago(
        new Pago(idPago, idVenta, null, metodo, monto,
            referencia.isEmpty() ? null : referencia)
    );
    JOptionPane.showMessageDialog(this, "✅ Pago actualizado correctamente.");
    cargarTabla();
    limpiarFormulario();
}
    
}