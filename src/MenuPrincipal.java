
import javax.swing.*;
import java.awt.*;

public class MenuPrincipal extends JFrame {

    public MenuPrincipal() {
        setTitle("Sistema JETRO");
        setSize(520, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(20, 20, 20));

        // ---- ENCABEZADO ----
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setBackground(new Color(20, 20, 20));
        encabezado.setBorder(BorderFactory.createEmptyBorder(25, 0, 10, 0));

        JLabel titulo = new JLabel("⚡ JETRO", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 38));
        titulo.setForeground(new Color(255, 200, 0));

        JLabel subtitulo = new JLabel("Sistema de Gestión Empresarial", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitulo.setForeground(new Color(180, 180, 180));

        encabezado.add(titulo,    BorderLayout.CENTER);
        encabezado.add(subtitulo, BorderLayout.SOUTH);
        panel.add(encabezado, BorderLayout.NORTH);

        // ---- BOTONES ----
        JPanel panelBotones = new JPanel(new GridLayout(3, 2, 12, 12));
        panelBotones.setBackground(new Color(20, 20, 20));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(15, 40, 15, 40));

        JButton btnClientes  = crearBoton("👤 Clientes",      new Color(52, 152, 219));
        JButton btnProductos = crearBoton("📦 Productos",     new Color(46, 204, 113));
        JButton btnPedidos   = crearBoton("🛒 Pedidos",       new Color(155, 89, 182));
        JButton btnDetalle   = crearBoton("📋 Detalle Pedido",new Color(230, 126, 34));
        JButton btnVentas    = crearBoton("💰 Ventas",        new Color(231, 76,  60));
        JButton btnPagos     = crearBoton("💳 Pagos",         new Color(26,  188, 156));

        panelBotones.add(btnClientes);
        panelBotones.add(btnProductos);
        panelBotones.add(btnPedidos);
        panelBotones.add(btnDetalle);
        panelBotones.add(btnVentas);
        panelBotones.add(btnPagos);
        panel.add(panelBotones, BorderLayout.CENTER);

        // ---- PIE ----
        JLabel pie = new JLabel("© 2025 JETRO — Proyecto Integrador", SwingConstants.CENTER);
        pie.setForeground(new Color(100, 100, 100));
        pie.setFont(new Font("Arial", Font.PLAIN, 11));
        pie.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        panel.add(pie, BorderLayout.SOUTH);

        add(panel);

        // ---- ACCIONES ----
        btnClientes.addActionListener(e  -> new VentanaClientes().setVisible(true));
        btnProductos.addActionListener(e -> new VentanaProductos().setVisible(true));
        btnPedidos.addActionListener(e   -> new VentanaPedidos().setVisible(true));
        btnDetalle.addActionListener(e   -> new VentanaDetallePedido().setVisible(true));
        btnVentas.addActionListener(e    -> new VentanaVentas().setVisible(true));
        btnPagos.addActionListener(e     -> new VentanaPagos().setVisible(true));
    }

    private JButton crearBoton(String texto, Color color) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Efecto hover — oscurece al pasar el mouse
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(color.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(color);
            }
        });
        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MenuPrincipal().setVisible(true));
    }
}

