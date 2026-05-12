
import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtClave;

    public Login() {
        setTitle("JETRO — Iniciar Sesión");
        setSize(380, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(20, 20, 20));

        // ---- TÍTULO ----
        JLabel titulo = new JLabel("⚡ JETRO", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 32));
        titulo.setForeground(new Color(255, 200, 0));
        titulo.setBorder(BorderFactory.createEmptyBorder(25, 0, 5, 0));

        JLabel sub = new JLabel("Ingresa tus credenciales", SwingConstants.CENTER);
        sub.setFont(new Font("Arial", Font.PLAIN, 12));
        sub.setForeground(new Color(150, 150, 150));
        sub.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        JPanel norte = new JPanel(new BorderLayout());
        norte.setBackground(new Color(20, 20, 20));
        norte.add(titulo, BorderLayout.CENTER);
        norte.add(sub,    BorderLayout.SOUTH);
        panel.add(norte, BorderLayout.NORTH);

        // ---- FORMULARIO ----
        JPanel form = new JPanel(new GridLayout(4, 1, 8, 8));
        form.setBackground(new Color(20, 20, 20));
        form.setBorder(BorderFactory.createEmptyBorder(0, 40, 10, 40));

        txtUsuario = new JTextField();
        txtUsuario.setFont(new Font("Arial", Font.PLAIN, 13));
        txtUsuario.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(255,200,0)), "Usuario",
            0, 0, new Font("Arial", Font.PLAIN, 10), new Color(255,200,0)));
        txtUsuario.setBackground(new Color(40, 40, 40));
        txtUsuario.setForeground(Color.WHITE);
        txtUsuario.setCaretColor(Color.WHITE);

        txtClave = new JPasswordField();
        txtClave.setFont(new Font("Arial", Font.PLAIN, 13));
        txtClave.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(255,200,0)), "Contraseña",
            0, 0, new Font("Arial", Font.PLAIN, 10), new Color(255,200,0)));
        txtClave.setBackground(new Color(40, 40, 40));
        txtClave.setForeground(Color.WHITE);
        txtClave.setCaretColor(Color.WHITE);

        JButton btnEntrar = new JButton("INGRESAR");
        btnEntrar.setFont(new Font("Arial", Font.BOLD, 14));
        btnEntrar.setBackground(new Color(255, 200, 0));
        btnEntrar.setForeground(new Color(20, 20, 20));
        btnEntrar.setFocusPainted(false);
        btnEntrar.setBorderPainted(false);
        btnEntrar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel hint = new JLabel("Usuario: admin  |  Clave: 1234", SwingConstants.CENTER);
        hint.setFont(new Font("Arial", Font.PLAIN, 10));
        hint.setForeground(new Color(100, 100, 100));

        form.add(txtUsuario);
        form.add(txtClave);
        form.add(btnEntrar);
        form.add(hint);
        panel.add(form, BorderLayout.CENTER);

        add(panel);

        // ---- ACCIÓN INGRESAR ----
        btnEntrar.addActionListener(e -> validarLogin());

        // Enter en el campo clave también inicia sesión
        txtClave.addActionListener(e -> validarLogin());
    }

    private void validarLogin() {
        String usuario = txtUsuario.getText().trim();
        String clave   = new String(txtClave.getPassword()).trim();

        if (usuario.equals("admin") && clave.equals("1234")) {
            dispose(); // cierra el login
            new MenuPrincipal().setVisible(true); // abre el menú
        } else {
            JOptionPane.showMessageDialog(this,
                "❌ Usuario o contraseña incorrectos.\nIntenta de nuevo.",
                "Error de acceso", JOptionPane.ERROR_MESSAGE);
            txtClave.setText("");
            txtClave.requestFocus();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Login().setVisible(true));
    }
}