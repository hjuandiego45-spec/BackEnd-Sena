import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class Principal extends JFrame {

    private JTextField txtNombre;
    private JComboBox<String> cbMunicipio;

    private JCheckBox chkRojo, chkAzul, chkVerde, chkAmarillo, chkNegro, chkBlanco;
    private JCheckBox chkMorado, chkRosado, chkNaranja, chkGris, chkCafe, chkCeleste;

    private JButton btnGuardar, btnConsultar;

    public Principal() {
        setTitle(".");
        setSize(420, 330);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panelPrincipal = new JPanel(new BorderLayout(8, 8));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel panelDatos = new JPanel(new GridLayout(2, 2, 8, 8));

        txtNombre = new JTextField();

        cbMunicipio = new JComboBox<>(new String[]{
                "Armenia", "Buenavista", "Calarcá", "Circasia", "Córdoba",
                "Filandia", "Génova", "La Tebaida", "Montenegro",
                "Pijao", "Quimbaya", "Salento"
        });

        panelDatos.add(new JLabel("Nombre:"));
        panelDatos.add(txtNombre);
        panelDatos.add(new JLabel("Municipio:"));
        panelDatos.add(cbMunicipio);

        JPanel panelColores = new JPanel(new GridLayout(4, 3, 5, 5));
        panelColores.setBorder(BorderFactory.createTitledBorder("Colores favoritos"));

        chkRojo = new JCheckBox("Rojo");
        chkAzul = new JCheckBox("Azul");
        chkVerde = new JCheckBox("Verde");
        chkAmarillo = new JCheckBox("Amarillo");
        chkNegro = new JCheckBox("Negro");
        chkBlanco = new JCheckBox("Blanco");
        chkMorado = new JCheckBox("Morado");
        chkRosado = new JCheckBox("Rosado");
        chkNaranja = new JCheckBox("Naranja");
        chkGris = new JCheckBox("Gris");
        chkCafe = new JCheckBox("Café");
        chkCeleste = new JCheckBox("Celeste");

        panelColores.add(chkRojo);
        panelColores.add(chkAzul);
        panelColores.add(chkVerde);
        panelColores.add(chkAmarillo);
        panelColores.add(chkNegro);
        panelColores.add(chkBlanco);
        panelColores.add(chkMorado);
        panelColores.add(chkRosado);
        panelColores.add(chkNaranja);
        panelColores.add(chkGris);
        panelColores.add(chkCafe);
        panelColores.add(chkCeleste);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));

        btnGuardar = new JButton("Guardar");
        btnConsultar = new JButton("Consultar");

        panelBotones.add(btnGuardar);
        panelBotones.add(btnConsultar);

        panelPrincipal.add(panelDatos, BorderLayout.NORTH);
        panelPrincipal.add(panelColores, BorderLayout.CENTER);
        panelPrincipal.add(panelBotones, BorderLayout.SOUTH);

        add(panelPrincipal);

        btnGuardar.addActionListener(e -> guardarDatos());
        btnConsultar.addActionListener(e -> new ConsultarDatos().setVisible(true));
    }

    private String obtenerColoresSeleccionados() {
        String colores = "";

        if (chkRojo.isSelected()) colores += "Rojo,";
        if (chkAzul.isSelected()) colores += "Azul,";
        if (chkVerde.isSelected()) colores += "Verde,";
        if (chkAmarillo.isSelected()) colores += "Amarillo,";
        if (chkNegro.isSelected()) colores += "Negro,";
        if (chkBlanco.isSelected()) colores += "Blanco,";
        if (chkMorado.isSelected()) colores += "Morado,";
        if (chkRosado.isSelected()) colores += "Rosado,";
        if (chkNaranja.isSelected()) colores += "Naranja,";
        if (chkGris.isSelected()) colores += "Gris,";
        if (chkCafe.isSelected()) colores += "Café,";
        if (chkCeleste.isSelected()) colores += "Celeste,";

        if (colores.endsWith(",")) {
            colores = colores.substring(0, colores.length() - 1);
        }

        return colores;
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        cbMunicipio.setSelectedIndex(0);

        chkRojo.setSelected(false);
        chkAzul.setSelected(false);
        chkVerde.setSelected(false);
        chkAmarillo.setSelected(false);
        chkNegro.setSelected(false);
        chkBlanco.setSelected(false);
        chkMorado.setSelected(false);
        chkRosado.setSelected(false);
        chkNaranja.setSelected(false);
        chkGris.setSelected(false);
        chkCafe.setSelected(false);
        chkCeleste.setSelected(false);
    }

    private void guardarDatos() {
        String nombre = txtNombre.getText().trim();
        String municipio = cbMunicipio.getSelectedItem().toString();
        String colores = obtenerColoresSeleccionados();

        if (nombre.isEmpty() || colores.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe completar todos los campos");
            return;
        }

        try {
            Connection con = ConexionBD.conectar();

            if (con == null) {
                JOptionPane.showMessageDialog(this, "No se pudo conectar a la base de datos");
                return;
            }

            String sql = "INSERT INTO personas (nombre, municipio, colores_favoritos) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, nombre);
            ps.setString(2, municipio);
            ps.setString(3, colores);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Datos guardados correctamente");

            ps.close();
            con.close();

            limpiarCampos();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Principal().setVisible(true);
        });
    }
}