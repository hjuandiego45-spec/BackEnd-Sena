package gui;

import java.awt.Font;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

import entidades.Estudiante;
import logica.Procesos;

public class VentanaPrincipal extends JFrame implements ActionListener {

    JPanel miPanel;
    JLabel lblTitulo, lblNombre, lblDocumento, lblNota1, lblNota2, lblNota3;
    JTextField txtNombre, txtNota1, txtNota2, txtNota3;
    private JTextField txtDocuemnto;
    private JTextField txtResultado;

    JButton btnCalcular, btnLimpiar, btnConsultar;

    private Procesos miProceso = new Procesos();
    private JTextField textField;
    private JLabel lblMateria;

    public VentanaPrincipal() {
        iniciarComponentes();
        setTitle("Calcular el promedio del estudiante");
        setSize(544, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void iniciarComponentes() {

        miPanel = new JPanel();
        miPanel.setLayout(null);
        getContentPane().add(miPanel);

        lblTitulo = new JLabel("PROMEDIO DE ESTUDIANTES");
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 24));
        lblTitulo.setBounds(0, 22, 520, 30);
        miPanel.add(lblTitulo);

        lblNombre = new JLabel("NOMBRE:");
        lblNombre.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblNombre.setBounds(77, 101, 80, 30);
        miPanel.add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setFont(new Font("Tahoma", Font.PLAIN, 14));
        txtNombre.setBounds(170, 101, 200, 30);
        miPanel.add(txtNombre);

        lblDocumento = new JLabel("DOCUMENTO:");
        lblDocumento.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblDocumento.setBounds(77, 141, 102, 30);
        miPanel.add(lblDocumento);

        txtDocuemnto = new JTextField();
        txtDocuemnto.setFont(new Font("Tahoma", Font.PLAIN, 14));
        txtDocuemnto.setBounds(170, 141, 200, 30);
        miPanel.add(txtDocuemnto);

        lblNota1 = new JLabel("Nota 1:");
        lblNota1.setBounds(35, 245, 80, 30);
        miPanel.add(lblNota1);

        txtNota1 = new JTextField();
        txtNota1.setBounds(77, 246, 80, 30);
        miPanel.add(txtNota1);

        lblNota2 = new JLabel("Nota 2:");
        lblNota2.setBounds(173, 245, 80, 30);
        miPanel.add(lblNota2);

        txtNota2 = new JTextField();
        txtNota2.setBounds(220, 246, 80, 30);
        miPanel.add(txtNota2);

        lblNota3 = new JLabel("Nota 3:");
        lblNota3.setBounds(318, 245, 80, 30);
        miPanel.add(lblNota3);

        txtNota3 = new JTextField();
        txtNota3.setBounds(364, 246, 80, 30);
        miPanel.add(txtNota3);

        txtResultado = new JTextField();
        txtResultado.setBounds(198, 326, 143, 30);
        txtResultado.setEditable(false);
        txtResultado.setOpaque(true);
        txtResultado.setBackground(Color.WHITE);
        miPanel.add(txtResultado);

        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(50, 400, 100, 30);
        btnLimpiar.addActionListener(this);
        miPanel.add(btnLimpiar);

        btnCalcular = new JButton("Guardar");
        btnCalcular.setBounds(220, 400, 100, 30);
        btnCalcular.addActionListener(this);
        miPanel.add(btnCalcular);

        btnConsultar = new JButton("Calcular");
        btnConsultar.setBounds(391, 400, 100, 30);
        btnConsultar.addActionListener(this);
        miPanel.add(btnConsultar);
        
        textField = new JTextField();
        textField.setFont(new Font("Tahoma", Font.PLAIN, 14));
        textField.setBounds(170, 181, 200, 30);
        miPanel.add(textField);
        
        JLabel lblResultado = new JLabel("Resultado");
        lblResultado.setBounds(131, 325, 80, 30);
        miPanel.add(lblResultado);
        
        lblMateria = new JLabel("MATERIA:");
        lblMateria.setFont(new Font("Tahoma", Font.PLAIN, 14));
        lblMateria.setBounds(77, 181, 102, 30);
        miPanel.add(lblMateria);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnCalcular) {

            String nombre = txtNombre.getText().trim();
            String documento = txtDocuemnto.getText().trim();

            if (nombre.isEmpty() || documento.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Nombre y documento son obligatorios");
                return;
            }

            double nota1;
            double nota2;
            double nota3;

            try {
                nota1 = Double.parseDouble(txtNota1.getText().trim());
                nota2 = Double.parseDouble(txtNota2.getText().trim());
                nota3 = Double.parseDouble(txtNota3.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Ingrese solo números válidos en las notas");
                return;
            }

            if (nota1 < 1 || nota1 > 5 || nota2 < 1 || nota2 > 5 || nota3 < 1 || nota3 > 5) {
                JOptionPane.showMessageDialog(null, "Las notas deben estar entre 1 y 5");
                return;
            }

            Estudiante miEstudiante = new Estudiante();
            miEstudiante.setNombre(nombre);
            miEstudiante.setDocumento(documento);
            miEstudiante.setNota1(nota1);
            miEstudiante.setNota2(nota2);
            miEstudiante.setNota3(nota3);

            double promedio = miProceso.calcularPromedio(nota1, nota2, nota3);
            miEstudiante.setPromedio(promedio);

            miProceso.calcularResultado(miEstudiante);

            txtResultado.setText(String.valueOf(promedio));
            txtMensaje.setText(miEstudiante.getResultado());

            if (promedio >= 3.5) {
                txtResultado.setBackground(Color.GREEN);
            } else {
                txtResultado.setBackground(Color.RED);
            }

            miProceso.guardarEstudiante(documento, miEstudiante);
        }

        if (e.getSource() == btnConsultar) {

            String documento = txtDocuemnto.getText().trim();

            if (documento.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Ingrese un documento para consultar");
                return;
            }

            Estudiante est = miProceso.consultarEstudiante(documento);

            if (est != null) {

                txtNombre.setText(est.getNombre());
                txtDocuemnto.setText(est.getDocumento());
                txtNota1.setText(String.valueOf(est.getNota1()));
                txtNota2.setText(String.valueOf(est.getNota2()));
                txtNota3.setText(String.valueOf(est.getNota3()));
                txtResultado.setText(String.valueOf(est.getPromedio()));
                txtMensaje.setText(est.getResultado());

                if (est.getPromedio() >= 3.5) {
                    txtResultado.setBackground(Color.GREEN);
                } else {
                    txtResultado.setBackground(Color.RED);
                }

            } else {
                JOptionPane.showMessageDialog(null, "Estudiante no encontrado");
            }
        }

        if (e.getSource() == btnLimpiar) {
            txtNombre.setText("");
            txtDocuemnto.setText("");
            txtNota1.setText("");
            txtNota2.setText("");
            txtNota3.setText("");
            txtResultado.setText("");
            txtMensaje.setText("");
            txtResultado.setBackground(Color.WHITE);
        }
    }
}