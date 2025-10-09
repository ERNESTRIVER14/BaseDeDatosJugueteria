import javax.swing.*;
import java.awt.*;




public class Login {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            crearVentanaLogin();
        });
    }

    public static void crearVentanaLogin() {
        JFrame frame = new JFrame("Login - Juguetería");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 250);
        frame.setLocationRelativeTo(null); // Centrar

        JPanel panel = new JPanel();
        panel.setBackground(new Color(33, 45, 62));
        panel.setLayout(null);

        JLabel titulo = new JLabel("Inicio de Sesión");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setBounds(120, 10, 200, 30);
        panel.add(titulo);

        JLabel usuarioLabel = new JLabel("Usuario:");
        usuarioLabel.setForeground(Color.WHITE);
        usuarioLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        usuarioLabel.setBounds(50, 60, 80, 25);
        panel.add(usuarioLabel);

        JTextField usuarioText = new JTextField();
        usuarioText.setBounds(140, 60, 180, 25);
        panel.add(usuarioText);

        JLabel contraseñaLabel = new JLabel("Contraseña:");
        contraseñaLabel.setForeground(Color.WHITE);
        contraseñaLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        contraseñaLabel.setBounds(50, 100, 80, 25);
        panel.add(contraseñaLabel);

        JPasswordField contraseñaText = new JPasswordField();
        contraseñaText.setBounds(140, 100, 180, 25);
        panel.add(contraseñaText);

        JButton loginButton = new JButton("Ingresar");
        loginButton.setBounds(140, 150, 180, 30);
        loginButton.setBackground(new Color(0, 153, 204));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(loginButton);

        loginButton.addActionListener(e -> {
            String user = usuarioText.getText();
            String pass = new String(contraseñaText.getPassword());

            if (user.equals("admin") && pass.equals("1234")) {
                JOptionPane.showMessageDialog(frame, "¡Bienvenido!");
                frame.dispose(); // Cierra la ventana de login
                abrirPantallaPrincipal();
            } else {
                JOptionPane.showMessageDialog(frame, "Usuario o contraseña incorrectos");
            }
        });

        frame.add(panel);
        frame.setVisible(true);
    }

    public static void abrirPantallaPrincipal() {
    CRUD.crearPantallaCrud(); // Llama directamente la ventana principal
}

}
