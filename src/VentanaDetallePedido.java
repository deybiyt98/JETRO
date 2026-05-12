
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class VentanaDetallePedido extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    private JComboBox<String> cmbPedido, cmbProducto;
    private JTextField txtCantidad, txtPrecioUnitario, txtSubtotal;
    private int[] pedidoIds, productoIds;
    private double[] productoPrecios;

    public VentanaDetallePedido() {
        setTitle("Detalle de Pedido — JETRO");
        setSize(950, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panelForm = new JPanel(new GridLayout(8, 2, 8, 8));
        panelForm.setBorder(BorderFactory.createTitledBorder("Agregar Producto al Pedido"));
        panelForm.setPreferredSize(new Dimension(310, 0));

        cmbPedido        = new JComboBox<>();
        cmbProducto      = new JComboBox<>();
        txtCantidad      = new JTextField();
        txtPrecioUnitario= new JTextField();
        txtSubtotal      = new JTextField();
        txtSubtotal.setEditable(false); // se calcula automático
        txtPrecioUnitario.setEditable(false); // se llena automático al elegir producto

        panelForm.add(new JLabel("Pedido:"));         panelForm.add(cmbPedido);
        panelForm.add(new JLabel("Producto:"));       panelForm.add(cmbProducto);
        panelForm.add(new JLabel("Cantidad:"));       panelForm.add(txtCantidad);
        panelForm.add(new JLabel("Precio unitario:")); panelForm.add(txtPrecioUnitario);
        panelForm.add(new JLabel("Subtotal:"));       panelForm.add(txtSubtotal);

        JButton btnGuardar  = new JButton(" Guardar");
        JButton btnEliminar = new JButton(" Eliminar");
        JButton btnLimpiar  = new JButton(" Limpiar");

        panelForm.add(btnGuardar);
        panelForm.add(btnEliminar);
        panelForm.add(btnLimpiar);

        modelo = new DefaultTableModel(
            new String[]{"ID", "Pedido", "Cliente", "Producto", "Cant", "P.Unit", "Subtotal"}, 0
        );
        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        setLayout(new BorderLayout(10, 10));
        add(panelForm, BorderLayout.WEST);
        add(scroll, BorderLayout.CENTER);

        cargarPedidos();
        cargarProductos();
        cargarTabla();

        // Al elegir producto → se llena precio automáticamente
        cmbProducto.addActionListener(e -> {
            int idx = cmbProducto.getSelectedIndex();
            if (idx >= 0 && productoPrecios != null) {
                txtPrecioUnitario.setText(String.valueOf(productoPrecios[idx]));
                calcularSubtotal();
            }
        });

        // Al escribir cantidad → se recalcula subtotal
        txtCantidad.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent e) {
                calcularSubtotal();
            }
        });

        // Al seleccionar fila de la tabla
        tabla.getSelectionModel().addListSelectionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila >= 0) {
                txtCantidad.setText(modelo.getValueAt(fila, 4).toString());
                txtPrecioUnitario.setText(modelo.getValueAt(fila, 5).toString());
                txtSubtotal.setText(modelo.getValueAt(fila, 6).toString());
            }
        });

        btnGuardar.addActionListener(ev -> guardarDetalle());
        btnEliminar.addActionListener(ev -> eliminarDetalle());
        btnLimpiar.addActionListener(ev -> limpiarFormulario());
    }

    private void calcularSubtotal() {
        try {
            int cantidad = Integer.parseInt(txtCantidad.getText().trim());
            double precio = Double.parseDouble(txtPrecioUnitario.getText().trim());
            txtSubtotal.setText(String.valueOf(cantidad * precio));
        } catch (NumberFormatException ex) {
            txtSubtotal.setText("");
        }
    }

    private void cargarPedidos() {
        Connection cx = ConexionDB.obtenerConexion();
        if (cx != null) {
            try {
                ResultSet rs = cx.createStatement().executeQuery(
                    "SELECT p.id_pedido, c.nombre FROM pedidos p " +
                    "JOIN clientes c ON c.id_cliente = p.id_cliente " +
                    "ORDER BY p.id_pedido");
                java.util.List<Integer> ids = new java.util.ArrayList<>();
                while (rs.next()) {
                    cmbPedido.addItem("Pedido #" + rs.getInt("id_pedido")
                        + " — " + rs.getString("nombre"));
                    ids.add(rs.getInt("id_pedido"));
                }
                pedidoIds = ids.stream().mapToInt(i -> i).toArray();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(cx);
        }
    }

    private void cargarProductos() {
        Connection cx = ConexionDB.obtenerConexion();
        if (cx != null) {
            try {
                ResultSet rs = cx.createStatement().executeQuery(
                    "SELECT id_producto, nombre, precio FROM productos WHERE estado='activo'");
                java.util.List<Integer> ids     = new java.util.ArrayList<>();
                java.util.List<Double>  precios = new java.util.ArrayList<>();
                while (rs.next()) {
                    cmbProducto.addItem(rs.getString("nombre")
                        + " ($" + rs.getDouble("precio") + ")");
                    ids.add(rs.getInt("id_producto"));
                    precios.add(rs.getDouble("precio"));
                }
                productoIds    = ids.stream().mapToInt(i -> i).toArray();
                productoPrecios= precios.stream().mapToDouble(d -> d).toArray();

                // Llenar precio del primer producto al abrir
                if (productoPrecios.length > 0) {
                    txtPrecioUnitario.setText(String.valueOf(productoPrecios[0]));
                }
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
                    "SELECT dp.id_detalle, p.id_pedido, c.nombre AS cliente, " +
                    "pr.nombre AS producto, dp.cantidad, dp.precio_unitario, dp.subtotal " +
                    "FROM detalle_pedido dp " +
                    "JOIN pedidos p ON p.id_pedido = dp.id_pedido " +
                    "JOIN clientes c ON c.id_cliente = p.id_cliente " +
                    "JOIN productos pr ON pr.id_producto = dp.id_producto " +
                    "ORDER BY p.id_pedido");
                while (rs.next()) {
                    modelo.addRow(new Object[]{
                        rs.getInt("id_detalle"),
                        rs.getInt("id_pedido"),
                        rs.getString("cliente"),
                        rs.getString("producto"),
                        rs.getInt("cantidad"),
                        rs.getDouble("precio_unitario"),
                        rs.getDouble("subtotal")
                    });
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(cx);
        }
    }

    private void guardarDetalle() {
        String cantStr = txtCantidad.getText().trim();

        if (cantStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "La cantidad es obligatoria.");
            return;
        }

        int cantidad;
        try {
            cantidad = Integer.parseInt(cantStr);
            if (cantidad <= 0) {
                JOptionPane.showMessageDialog(this, "La cantidad debe ser mayor a 0.");
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La cantidad debe ser un número entero.");
            return;
        }

        int    idPedido   = pedidoIds[cmbPedido.getSelectedIndex()];
        int    idProducto = productoIds[cmbProducto.getSelectedIndex()];
        double precio     = productoPrecios[cmbProducto.getSelectedIndex()];
        double subtotal   = cantidad * precio;

        new DetallePedidoDAO().insertarDetalle(
            new DetallePedido(0, idPedido, idProducto, cantidad, precio, subtotal)
        );
        JOptionPane.showMessageDialog(this, "✅ Detalle guardado.");
        cargarTabla();
        limpiarFormulario();
    }

    private void eliminarDetalle() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un detalle de la tabla.");
            return;
        }
        int id = (int) modelo.getValueAt(fila, 0);
        int confirmar = JOptionPane.showConfirmDialog(this,
            "¿Eliminar detalle ID " + id + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirmar == JOptionPane.YES_OPTION) {
            new DetallePedidoDAO().eliminarDetalle(id);
            JOptionPane.showMessageDialog(this, "✅ Detalle eliminado.");
            cargarTabla();
            limpiarFormulario();
        }
    }

    private void limpiarFormulario() {
        cmbPedido.setSelectedIndex(0);
        cmbProducto.setSelectedIndex(0);
        txtCantidad.setText("");
        txtSubtotal.setText("");
        if (productoPrecios != null && productoPrecios.length > 0) {
            txtPrecioUnitario.setText(String.valueOf(productoPrecios[0]));
        }
        tabla.clearSelection();
    }
}