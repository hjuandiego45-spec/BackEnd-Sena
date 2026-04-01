package vista;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import controlador.Cordinador;

public class VentanaPrincipal extends JDialog {

	private static final long serialVersionUID = 1L;
	private JPanel panel;
	private JButton btnUsuarios;
	private JButton btnProductos;
	private JButton btnVentas;
	private JButton btnReportes;
	private JButton btnSalir;

	private Cordinador cordinador;

	public VentanaPrincipal() {
		setTitle("Menú principal");
		setModal(true);
		setBounds(100, 100, 700, 500);
		setLocationRelativeTo(null);
		setResizable(false);
		getContentPane().setLayout(null);

		panel = new JPanel();
		panel.setBackground(Color.WHITE);
		panel.setBounds(0, 0, 684, 461);
		panel.setLayout(null);
		getContentPane().add(panel);

		JLabel lblTitulo = new JLabel("SISTEMA DE VENTAS");
		lblTitulo.setForeground(new Color(70, 130, 180));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 28));
		lblTitulo.setBounds(180, 30, 320, 35);
		panel.add(lblTitulo);

		btnUsuarios = new JButton("Registro De Usuarios");
		btnUsuarios.setBounds(240, 110, 200, 40);
		panel.add(btnUsuarios);

		btnProductos = new JButton("Registro De Productos");
		btnProductos.setBounds(240, 170, 200, 40);
		panel.add(btnProductos);

		btnVentas = new JButton("Registro De Ventas");
		btnVentas.setBounds(240, 230, 200, 40);
		panel.add(btnVentas);

		btnReportes = new JButton("Reportes");
		btnReportes.setBounds(240, 290, 200, 40);
		panel.add(btnReportes);

		btnSalir = new JButton("Salir");
		btnSalir.setBounds(240, 350, 200, 40);
		panel.add(btnSalir);

		eventos();
	}

	public void setCordinador(Cordinador cordinador) {
		this.cordinador = cordinador;
	}

	private void eventos() {
		btnUsuarios.addActionListener(e -> cordinador.getRelaciones().getVentanaUsuarios().setVisible(true));
		btnProductos.addActionListener(e -> cordinador.getRelaciones().getVentanaProductos().setVisible(true));
		btnVentas.addActionListener(e -> cordinador.getRelaciones().getVentanaVentas().setVisible(true));
		btnReportes.addActionListener(e -> cordinador.getRelaciones().getVentanaReportes().setVisible(true));
		btnSalir.addActionListener(e -> System.exit(0));
	}
}