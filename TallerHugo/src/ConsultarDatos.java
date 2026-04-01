import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ConsultarDatos extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    private JButton btnActualizar;

    public ConsultarDatos() {
        setTitle(".");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Municipio");
        modelo.addColumn("Colores favoritos");

        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        btnActualizar = new JButton("Actualizar datos");
        btnActualizar.addActionListener(e -> cargarDatos());

        add(scroll, BorderLayout.CENTER);
        add(btnActualizar, BorderLayout.SOUTH);

        cargarDatos();
    }

    private void cargarDatos() {
        modelo.setRowCount(0);

        try {
            Connection con = ConexionBD.conectar();

            if (con == null) {
                JOptionPane.showMessageDialog(this, "No se pudo conectar a la base de datos");
                return;
            }

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM personas");

            while (rs.next()) {
                Object[] fila = {
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("municipio"),
                        rs.getString("colores_favoritos")
                };

                modelo.addRow(fila);
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al consultar: " + e.getMessage());
        }
    }
}