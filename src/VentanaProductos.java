

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class VentanaProductos extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    private JTextField txtNombre, txtTipo, txtPrecio, txtDescripcion;
    private JComboBox<String> cmbEstado;

    public VentanaProductos() {
        setTitle("Gestión de Productos — JETRO");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Cambiar GridLayout de 7 a 8
        JPanel panelForm = new JPanel(new GridLayout(8, 2, 8, 8));
        panelForm.setBorder(BorderFactory.createTitledBorder("Datos del Producto"));
        panelForm.setPreferredSize(new Dimension(280, 0));

        txtNombre      = new JTextField();
        txtTipo        = new JTextField();
        txtPrecio      = new JTextField();
        txtDescripcion = new JTextField();
        cmbEstado      = new JComboBox<>(new String[]{"activo", "inactivo"});

        panelForm.add(new JLabel("Nombre:"));      panelForm.add(txtNombre);
        panelForm.add(new JLabel("Tipo:"));        panelForm.add(txtTipo);
        panelForm.add(new JLabel("Precio:"));      panelForm.add(txtPrecio);
        panelForm.add(new JLabel("Descripción:")); panelForm.add(txtDescripcion);
        panelForm.add(new JLabel("Estado:"));      panelForm.add(cmbEstado);

        JButton btnGuardar    = new JButton("💾 Guardar");
        JButton btnActualizar = new JButton("✏️ Actualizar");
        JButton btnEliminar   = new JButton("🗑 Eliminar");
        JButton btnLimpiar    = new JButton("🔄 Limpiar");

        panelForm.add(btnGuardar);
        panelForm.add(btnActualizar);
        panelForm.add(btnEliminar);
        panelForm.add(btnLimpiar);

        modelo = new DefaultTableModel(
            new String[]{"ID", "Nombre", "Tipo", "Precio", "Estado"}, 0
        );
        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        setLayout(new BorderLayout(10, 10));
        add(panelForm, BorderLayout.WEST);
        add(scroll, BorderLayout.CENTER);

        cargarTabla();

        tabla.getSelectionModel().addListSelectionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila >= 0) {
                txtNombre.setText(modelo.getValueAt(fila, 1).toString());
                txtTipo.setText(modelo.getValueAt(fila, 2).toString());
                txtPrecio.setText(modelo.getValueAt(fila, 3).toString());
                cmbEstado.setSelectedItem(modelo.getValueAt(fila, 4).toString());
            }
        });

        btnGuardar.addActionListener(e -> guardarProducto());
        btnActualizar.addActionListener(e -> actualizarProducto());
        btnEliminar.addActionListener(e -> eliminarProducto());
        btnLimpiar.addActionListener(e -> limpiarFormulario());
    }

    private void cargarTabla() {
        modelo.setRowCount(0);
        Connection cx = ConexionDB.obtenerConexion();
        if (cx != null) {
            try {
                ResultSet rs = cx.createStatement().executeQuery("SELECT * FROM productos");
                while (rs.next()) {
                    modelo.addRow(new Object[]{
                        rs.getInt("id_producto"),
                        rs.getString("nombre"),
                        rs.getString("tipo"),
                        rs.getDouble("precio"),
                        rs.getString("estado")
                    });
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(cx);
        }
    }

    private void guardarProducto() {
        String nombre      = txtNombre.getText().trim();
        String tipo        = txtTipo.getText().trim();
        String precioStr   = txtPrecio.getText().trim();
        String descripcion = txtDescripcion.getText().trim();
        String estado      = cmbEstado.getSelectedItem().toString();

        if (nombre.isEmpty() || precioStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nombre y precio son obligatorios.");
            return;
        }

        double precio;
        try {
            precio = Double.parseDouble(precioStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El precio debe ser un número.");
            return;
        }

        int fila = tabla.getSelectedRow();
        ProductoDAO dao = new ProductoDAO();

        if (fila >= 0) {
            int id = (int) modelo.getValueAt(fila, 0);
            dao.actualizarProducto(new Producto(id, nombre, tipo, precio, descripcion, estado));
            JOptionPane.showMessageDialog(this, "✅ Producto actualizado.");
        } else {
            dao.insertarProducto(new Producto(0, nombre, tipo, precio, descripcion, estado));
            JOptionPane.showMessageDialog(this, "✅ Producto guardado.");
        }

        cargarTabla();
        limpiarFormulario();
    }

    private void eliminarProducto() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un producto de la tabla.");
            return;
        }
        int id = (int) modelo.getValueAt(fila, 0);
        int confirmar = JOptionPane.showConfirmDialog(this,
            "¿Eliminar producto ID " + id + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirmar == JOptionPane.YES_OPTION) {
            new ProductoDAO().eliminarProducto(id);
            JOptionPane.showMessageDialog(this, "✅ Producto eliminado.");
            cargarTabla();
            limpiarFormulario();
        }
    }

    private void limpiarFormulario() {
        txtNombre.setText("");
        txtTipo.setText("");
        txtPrecio.setText("");
        txtDescripcion.setText("");
        cmbEstado.setSelectedIndex(0);
        tabla.clearSelection();
  
    }

    private void actualizarProducto() {
    int fila = tabla.getSelectedRow();
    if (fila < 0) {
        JOptionPane.showMessageDialog(this,
            "Selecciona un producto de la tabla para actualizar.");
        return;
    }

    String nombre      = txtNombre.getText().trim();
    String tipo        = txtTipo.getText().trim();
    String precioStr   = txtPrecio.getText().trim();
    String descripcion = txtDescripcion.getText().trim();
    String estado      = cmbEstado.getSelectedItem().toString();

    if (nombre.isEmpty() || precioStr.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Nombre y precio son obligatorios.");
        return;
    }

    double precio;
    try {
        precio = Double.parseDouble(precioStr);
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "El precio debe ser un número.");
        return;
    }

    int id = (int) modelo.getValueAt(fila, 0);
    new ProductoDAO().actualizarProducto(
        new Producto(id, nombre, tipo, precio, descripcion, estado)
    );
    JOptionPane.showMessageDialog(this, "✅ Producto actualizado correctamente.");
    cargarTabla();
    limpiarFormulario();
}
}
