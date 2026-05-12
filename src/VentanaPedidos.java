
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class VentanaPedidos extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    private JComboBox<String> cmbCliente;
    private JComboBox<String> cmbEstado;
    private JTextField txtObservaciones;
    private int[] clienteIds;

    public VentanaPedidos() {
        setTitle("Gestión de Pedidos — JETRO");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panelForm = new JPanel(new GridLayout(7, 2, 8, 8));
        panelForm.setBorder(BorderFactory.createTitledBorder("Datos del Pedido"));
        panelForm.setPreferredSize(new Dimension(290, 0));

        cmbCliente       = new JComboBox<>();
        cmbEstado        = new JComboBox<>(new String[]{"pendiente", "procesando", "entregado", "cancelado"});
        txtObservaciones = new JTextField();

        panelForm.add(new JLabel("Cliente:"));        panelForm.add(cmbCliente);
        panelForm.add(new JLabel("Estado:"));         panelForm.add(cmbEstado);
        panelForm.add(new JLabel("Observaciones:"));  panelForm.add(txtObservaciones);

        JButton btnGuardar    = new JButton("💾 Guardar");
        JButton btnActualizar = new JButton("✏️ Actualizar");
        JButton btnEliminar   = new JButton("🗑 Eliminar");
        JButton btnLimpiar    = new JButton("🔄 Limpiar");

        panelForm.add(btnGuardar);
        panelForm.add(btnActualizar);
        panelForm.add(btnEliminar);
        panelForm.add(btnLimpiar);

        modelo = new DefaultTableModel(
            new String[]{"ID", "Cliente", "Fecha", "Estado", "Observaciones"}, 0
        );
        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        setLayout(new BorderLayout(10, 10));
        add(panelForm, BorderLayout.WEST);
        add(scroll, BorderLayout.CENTER);

        cargarClientes();
        cargarTabla();

        tabla.getSelectionModel().addListSelectionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila >= 0) {
                String nombreCliente = modelo.getValueAt(fila, 1).toString();
                for (int i = 0; i < cmbCliente.getItemCount(); i++) {
                    if (cmbCliente.getItemAt(i).equals(nombreCliente)) {
                        cmbCliente.setSelectedIndex(i);
                        break;
                    }
                }
                cmbEstado.setSelectedItem(modelo.getValueAt(fila, 3).toString());
                Object obs = modelo.getValueAt(fila, 4);
                txtObservaciones.setText(obs != null ? obs.toString() : "");
            }
        });

        btnGuardar.addActionListener(e -> guardarPedido());
        btnActualizar.addActionListener(e -> actualizarPedido());
        btnEliminar.addActionListener(e -> eliminarPedido());
        btnLimpiar.addActionListener(e -> limpiarFormulario());
    }

    private void cargarClientes() {
        Connection cx = ConexionDB.obtenerConexion();
        if (cx != null) {
            try {
                ResultSet rs = cx.createStatement().executeQuery(
                    "SELECT id_cliente, nombre FROM clientes ORDER BY nombre");
                java.util.List<Integer> ids = new java.util.ArrayList<>();
                while (rs.next()) {
                    cmbCliente.addItem(rs.getString("nombre"));
                    ids.add(rs.getInt("id_cliente"));
                }
                clienteIds = ids.stream().mapToInt(i -> i).toArray();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error al cargar clientes: " + e.getMessage());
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
                    "SELECT p.id_pedido, c.nombre AS cliente, p.fecha, p.estado, p.observaciones " +
                    "FROM pedidos p JOIN clientes c ON c.id_cliente = p.id_cliente " +
                    "ORDER BY p.fecha DESC");
                while (rs.next()) {
                    modelo.addRow(new Object[]{
                        rs.getInt("id_pedido"),
                        rs.getString("cliente"),
                        rs.getString("fecha"),
                        rs.getString("estado"),
                        rs.getString("observaciones")
                    });
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(cx);
        }
    }

    private void guardarPedido() {
        int idCliente   = clienteIds[cmbCliente.getSelectedIndex()];
        String estado   = cmbEstado.getSelectedItem().toString();
        String obs      = txtObservaciones.getText().trim();

        int fila = tabla.getSelectedRow();
        PedidoDAO dao = new PedidoDAO();

        if (fila >= 0) {
            int id = (int) modelo.getValueAt(fila, 0);
            dao.actualizarPedido(new Pedido(id, idCliente, null, estado, obs));
            JOptionPane.showMessageDialog(this, "✅ Pedido actualizado.");
        } else {
            dao.insertarPedido(new Pedido(0, idCliente, null, estado, obs));
            JOptionPane.showMessageDialog(this, "✅ Pedido guardado.");
        }

        cargarTabla();
        limpiarFormulario();
    }

    private void eliminarPedido() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un pedido de la tabla.");
            return;
        }
        int id = (int) modelo.getValueAt(fila, 0);
        int confirmar = JOptionPane.showConfirmDialog(this,
            "¿Eliminar pedido ID " + id + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirmar == JOptionPane.YES_OPTION) {
            new PedidoDAO().eliminarPedido(id);
            JOptionPane.showMessageDialog(this, "✅ Pedido eliminado.");
            cargarTabla();
            limpiarFormulario();
        }
    }

    private void limpiarFormulario() {
        cmbCliente.setSelectedIndex(0);
        cmbEstado.setSelectedIndex(0);
        txtObservaciones.setText("");
        tabla.clearSelection();
    }

    private void actualizarPedido() {
    int fila = tabla.getSelectedRow();
    if (fila < 0) {
        JOptionPane.showMessageDialog(this,
            "Selecciona un pedido de la tabla para actualizar.");
        return;
    }

    int    idCliente = clienteIds[cmbCliente.getSelectedIndex()];
    String estado    = cmbEstado.getSelectedItem().toString();
    String obs       = txtObservaciones.getText().trim();
    int    id        = (int) modelo.getValueAt(fila, 0);

    new PedidoDAO().actualizarPedido(
        new Pedido(id, idCliente, null, estado, obs)
    );
    JOptionPane.showMessageDialog(this, "✅ Pedido actualizado correctamente.");
    cargarTabla();
    limpiarFormulario();
}
}