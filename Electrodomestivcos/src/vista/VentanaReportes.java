package vista;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

import controlador.Cordinador;

public class VentanaReportes extends JDialog {

	private static final long serialVersionUID = 1L;
	private JPanel panel;
	private JTextArea areaReportes;
	private JButton btnMostrarReporte;
	private JButton btnLimpiar;

	private Cordinador cordinador;

	public VentanaReportes() {
		setTitle("Reportes");
		setModal(true);
		setBounds(100, 100, 850, 600);
		setLocationRelativeTo(null);
		setResizable(false);
		getContentPane().setLayout(null);

		panel = new JPanel();
		panel.setBackground(Color.WHITE);
		panel.setBounds(0, 0, 834, 561);
		panel.setLayout(null);
		getContentPane().add(panel);

		JLabel lblTitulo = new JLabel("REPORTES GENERALES");
		lblTitulo.setForeground(new Color(70, 130, 180));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
		lblTitulo.setBounds(230, 20, 360, 35);
		panel.add(lblTitulo);

		btnMostrarReporte = new JButton("Mostrar reporte");
		btnMostrarReporte.setBounds(220, 80, 160, 35);
		panel.add(btnMostrarReporte);

		btnLimpiar = new JButton("Limpiar");
		btnLimpiar.setBounds(420, 80, 120, 35);
		panel.add(btnLimpiar);

		areaReportes = new JTextArea();
		areaReportes.setEditable(false);
		areaReportes.setBounds(50, 140, 730, 360);
		panel.add(areaReportes);

		eventos();
	}

	public void setCordinador(Cordinador cordinador) {
		this.cordinador = cordinador;
	}

	private void eventos() {
		btnMostrarReporte.addActionListener(e -> areaReportes.setText(cordinador.generarReporteGeneral()));
		btnLimpiar.addActionListener(e -> areaReportes.setText(""));
	}
}