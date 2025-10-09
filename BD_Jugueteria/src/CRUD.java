import javax.swing.*;
import java.awt.*;
import java.sql.*;  

public class CRUD {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            crearPantallaCrud();
        });
    }

    public static void crearPantallaCrud() {
        JFrame frame = new JFrame("Juguetería - CRUD de Productos");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 450);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(33, 45, 62));

        JLabel titulo = new JLabel("Gestión de Productos");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setBounds(180, 10, 300, 30);
        panel.add(titulo);

        // Etiquetas y campos
        JLabel lblId = new JLabel("ID:");
        JLabel lblProducto = new JLabel("Producto:");
        JLabel lblCategoria = new JLabel("Categoría:");
        JLabel lblPrecio = new JLabel("Precio:");
        JLabel lblStock = new JLabel("Stock:");

        JTextField txtId = new JTextField();
        JTextField txtProducto = new JTextField();
        JComboBox<String> cmbCategoria = new JComboBox<>(new String[]{"Juguete", "Peluches", "Electrónicos", "Educativos"});
        JTextField txtPrecio = new JTextField();
        JTextField txtStock = new JTextField();

        JLabel[] etiquetas = {lblId, lblProducto, lblCategoria, lblPrecio, lblStock};
        JTextField[] campos = {txtId, txtProducto, txtPrecio, txtStock};

        int y = 60;
        for (int i = 0; i < etiquetas.length; i++) {
            etiquetas[i].setBounds(50, y, 100, 25);
            etiquetas[i].setForeground(Color.WHITE);
            etiquetas[i].setFont(new Font("Arial", Font.PLAIN, 14));
            panel.add(etiquetas[i]);

            if (i == 2) { // categoría
                cmbCategoria.setBounds(150, y, 180, 25);
                panel.add(cmbCategoria);
            } else {
                campos[i < 2 ? i : i - 1].setBounds(150, y, 180, 25);
                panel.add(campos[i < 2 ? i : i - 1]);
            }

            y += 40;
        }

        // Botones
        JButton btnGuardar = new JButton("Guardar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnBuscar = new JButton("Buscar");
        JButton btnSalir = new JButton("Salir");

        JButton[] botones = {btnGuardar, btnActualizar, btnEliminar, btnBuscar, btnSalir};
        int x = 50;

        for (JButton btn : botones) {
            btn.setBounds(x, 270, 100, 30);
            btn.setBackground(new Color(0, 153, 204));
            btn.setForeground(Color.WHITE);
            btn.setFont(new Font("Arial", Font.BOLD, 12));
            btn.setFocusPainted(false);
            panel.add(btn);
            x += 105;
        }
        
        btnGuardar.addActionListener(e -> {
    try (Connection con = Conexion.conectar()) {
        String sql = "INSERT INTO productos (ID_Producto, Nombre, categoria, precio, stock) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setInt(1, Integer.parseInt(txtId.getText()));
        stmt.setString(2, txtProducto.getText());
        stmt.setString(3, cmbCategoria.getSelectedItem().toString());
        stmt.setDouble(4, Double.parseDouble(txtPrecio.getText()));
        stmt.setInt(5, Integer.parseInt(txtStock.getText()));
        stmt.executeUpdate();
        JOptionPane.showMessageDialog(frame, "Producto guardado");
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(frame, "Error al guardar: " + ex.getMessage());
    }
});
        
        btnBuscar.addActionListener(e -> {
    try (Connection con = Conexion.conectar()) {
        String sql = "SELECT * FROM productos WHERE ID_Producto = ?";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setInt(1, Integer.parseInt(txtId.getText()));
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            txtProducto.setText(rs.getString("Nombre"));
            cmbCategoria.setSelectedItem(rs.getString("categoria"));
            txtPrecio.setText(String.valueOf(rs.getDouble("precio")));
            txtStock.setText(String.valueOf(rs.getInt("stock")));
        } else {
            JOptionPane.showMessageDialog(frame, "Producto no encontrado");
        }
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(frame, "Error al buscar: " + ex.getMessage());
    }
});
        
        
        btnActualizar.addActionListener(e -> {
    try (Connection con = Conexion.conectar()) {
        String sql = "UPDATE productos SET Nombre=?, categoria=?, precio=?, stock=? WHERE ID_Producto=?";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setString(1, txtProducto.getText());
        stmt.setString(2, cmbCategoria.getSelectedItem().toString());
        stmt.setDouble(3, Double.parseDouble(txtPrecio.getText()));
        stmt.setInt(4, Integer.parseInt(txtStock.getText()));
        stmt.setInt(5, Integer.parseInt(txtId.getText()));
        stmt.executeUpdate();
        JOptionPane.showMessageDialog(frame, "Producto actualizado");
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(frame, "Error al actualizar: " + ex.getMessage());
    }
});
        
        btnEliminar.addActionListener(e -> {
    try (Connection con = Conexion.conectar()) {
        String sql = "DELETE FROM productos WHERE ID_Producto=?";
        PreparedStatement stmt = con.prepareStatement(sql);
        stmt.setInt(1, Integer.parseInt(txtId.getText()));
        stmt.executeUpdate();
        JOptionPane.showMessageDialog(frame, "Producto eliminado");
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(frame, "Error al eliminar: " + ex.getMessage());
    }
});





        // Acción de salir
        btnSalir.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(frame, "¿Deseas salir?", "Confirmación", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                frame.dispose();
            }
        });

        frame.add(panel);
        frame.setVisible(true);
    }
}
