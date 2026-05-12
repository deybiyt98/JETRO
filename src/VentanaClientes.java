

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class VentanaClientes extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    private JTextField txtNombre, txtTelefono, txtCorreo, txtDireccion;

    public VentanaClientes() {
        setTitle("Gestión de Clientes — JETRO");
        setSize(1000, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // ---- Panel formulario (izquierda) ----
        JPanel panelForm = new JPanel(new GridLayout(7, 2, 8, 8));
        panelForm.setBorder(BorderFactory.createTitledBorder("Datos del Cliente"));
        panelForm.setPreferredSize(new Dimension(280, 0));

        txtNombre    = new JTextField();
        txtTelefono  = new JTextField();
        txtCorreo    = new JTextField();
        txtDireccion = new JTextField();

        panelForm.add(new JLabel("Nombre:"));      panelForm.add(txtNombre);
        panelForm.add(new JLabel("Teléfono:"));    panelForm.add(txtTelefono);
        panelForm.add(new JLabel("Correo:"));      panelForm.add(txtCorreo);
        panelForm.add(new JLabel("Dirección:"));   panelForm.add(txtDireccion);
    
        
JButton btnGuardar    = new JButton("💾 Guardar");
JButton btnActualizar = new JButton("✏️ Actualizar");
JButton btnEliminar   = new JButton("🗑 Eliminar");
JButton btnLimpiar    = new JButton("🔄 Limpiar");

panelForm.add(btnGuardar);
panelForm.add(btnActualizar);
panelForm.add(btnEliminar);
panelForm.add(btnLimpiar);



        // ---- Panel tabla (derecha) ----
        modelo = new DefaultTableModel(
            new String[]{"ID", "Nombre", "Teléfono", "Correo", "Dirección"}, 0
        );
        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        // ---- Layout principal ----
        setLayout(new BorderLayout(10, 10));
        add(panelForm, BorderLayout.WEST);
        add(scroll, BorderLayout.CENTER);

        // ---- Cargar datos al abrir ----
        cargarTabla();

        // ---- Seleccionar fila → llena formulario ----
        tabla.getSelectionModel().addListSelectionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila >= 0) {
                txtNombre.setText(modelo.getValueAt(fila, 1).toString());
                txtTelefono.setText(modelo.getValueAt(fila, 2).toString());
                txtCorreo.setText(modelo.getValueAt(fila, 3).toString());
                txtDireccion.setText(modelo.getValueAt(fila, 4).toString());
            }
        });

        // ---- Acciones botones ----
      btnGuardar.addActionListener(e -> guardarCliente());
btnActualizar.addActionListener(e -> actualizarCliente());
btnEliminar.addActionListener(e -> eliminarCliente());
btnLimpiar.addActionListener(e -> limpiarFormulario());
    }

    private void cargarTabla() {
        modelo.setRowCount(0); // limpiar tabla
        Connection cx = ConexionDB.obtenerConexion();
        if (cx != null) {
            try {
                ResultSet rs = cx.createStatement().executeQuery("SELECT * FROM clientes");
                while (rs.next()) {
                    modelo.addRow(new Object[]{
                        rs.getInt("id_cliente"),
                        rs.getString("nombre"),
                        rs.getString("telefono"),
                        rs.getString("correo"),
                        rs.getString("direccion")
                    });
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error al cargar: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(cx);
        }
    }

    private void guardarCliente() {
        String nombre    = txtNombre.getText().trim();
        String telefono  = txtTelefono.getText().trim();
        String correo    = txtCorreo.getText().trim();
        String direccion = txtDireccion.getText().trim();

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El nombre es obligatorio.");
            return;
        }

        int filaSeleccionada = tabla.getSelectedRow();
        ClienteDAO dao = new ClienteDAO();

        if (filaSeleccionada >= 0) {
            // UPDATE — hay fila seleccionada
            int id = (int) modelo.getValueAt(filaSeleccionada, 0);
            dao.actualizarCliente(new Cliente(id, nombre, telefono, correo, direccion));
            JOptionPane.showMessageDialog(this, "✅ Cliente actualizado.");
        } else {
            // INSERT — no hay fila seleccionada
            dao.insertarCliente(new Cliente(0, nombre, telefono, correo, direccion));
            JOptionPane.showMessageDialog(this, "✅ Cliente guardado.");
        }

        cargarTabla();
        limpiarFormulario();
    }

    private void eliminarCliente() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un cliente de la tabla.");
            return;
        }
        int id = (int) modelo.getValueAt(fila, 0);
        int confirmar = JOptionPane.showConfirmDialog(this,
            "¿Eliminar cliente ID " + id + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirmar == JOptionPane.YES_OPTION) {
            new ClienteDAO().eliminarCliente(id);
            JOptionPane.showMessageDialog(this, "✅ Cliente eliminado.");
            cargarTabla();
            limpiarFormulario();
        }
    }

    private void limpiarFormulario() {
        txtNombre.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtDireccion.setText("");
        tabla.clearSelection();
    }

    private void actualizarCliente() {
    int fila = tabla.getSelectedRow();
    if (fila < 0) {
        JOptionPane.showMessageDialog(this,
            "Selecciona un cliente de la tabla para actualizar.");
        return;
    }

    String nombre    = txtNombre.getText().trim();
    String telefono  = txtTelefono.getText().trim();
    String correo    = txtCorreo.getText().trim();
    String direccion = txtDireccion.getText().trim();

    if (nombre.isEmpty()) {
        JOptionPane.showMessageDialog(this, "El nombre es obligatorio.");
        return;
    }

    int id = (int) modelo.getValueAt(fila, 0);
    new ClienteDAO().actualizarCliente(
        new Cliente(id, nombre, telefono, correo, direccion)
    );
    JOptionPane.showMessageDialog(this, "✅ Cliente actualizado correctamente.");
    cargarTabla();
    limpiarFormulario();
}
}