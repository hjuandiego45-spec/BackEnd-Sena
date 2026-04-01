package vista;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import controlador.Cordinador;
import modelo.dto.ProductosDTO;

public class VentanaProductos extends JDialog {

	private static final long serialVersionUID = 1L;
	private JPanel panel;

	private JTextField txtNombreProducto;
	private JTextField txtValorUnitario;
	private JTextField txtCantidadDisponible;
	private JTextArea areaProductos;

	private JButton btnGuardar;
	private JButton btnLimpiar;
	private JButton btnConsultar;

	private Cordinador cordinador;

	public VentanaProductos() {
		setTitle("Productos");
		setModal(true);
		setBounds(100, 100, 800, 560);
		setLocationRelativeTo(null);
		setResizable(false);
		getContentPane().setLayout(null);

		panel = new JPanel();
		panel.setBackground(Color.WHITE);
		panel.setBounds(0, 0, 784, 521);
		panel.setLayout(null);
		getContentPane().add(panel);

		JLabel lblTitulo = new JLabel("REGISTRO DE PRODUCTOS");
		lblTitulo.setForeground(new Color(70, 130, 180));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
		lblTitulo.setBounds(200, 20, 380, 35);
		panel.add(lblTitulo);

		panel.add(crearLabel("Producto", 50, 100));
		panel.add(crearLabel("Valor unitario", 50, 150));
		panel.add(crearLabel("Cantidad", 50, 200));

		txtNombreProducto = crearTextField(180, 100);
		txtValorUnitario = crearTextField(180, 150);
		txtCantidadDisponible = crearTextField(180, 200);

		panel.add(txtNombreProducto);
		panel.add(txtValorUnitario);
		panel.add(txtCantidadDisponible);

		btnGuardar = new JButton("Guardar");
		btnGuardar.setBounds(60, 280, 120, 35);
		panel.add(btnGuardar);

		btnLimpiar = new JButton("Limpiar");
		btnLimpiar.setBounds(200, 280, 120, 35);
		panel.add(btnLimpiar);

		btnConsultar = new JButton("Consultar");
		btnConsultar.setBounds(340, 280, 120, 35);
		panel.add(btnConsultar);

		areaProductos = new JTextArea();
		areaProductos.setEditable(false);
		areaProductos.setBounds(430, 100, 300, 300);
		panel.add(areaProductos);

		eventos();
	}

	public void setCordinador(Cordinador cordinador) {
		this.cordinador = cordinador;
	}

	private JLabel crearLabel(String texto, int x, int y) {
		JLabel label = new JLabel(texto);
		label.setFont(new Font("Arial", Font.PLAIN, 17));
		label.setBounds(x, y, 120, 25);
		return label;
	}

	private JTextField crearTextField(int x, int y) {
		JTextField txt = new JTextField();
		txt.setBounds(x, y, 200, 28);
		return txt;
	}

	private void eventos() {
		btnGuardar.addActionListener(e -> guardarProducto());
		btnLimpiar.addActionListener(e -> limpiarCampos());
		btnConsultar.addActionListener(e -> consultarProductos());
	}

	private void guardarProducto() {
		try {
			ProductosDTO producto = new ProductosDTO(
					txtNombreProducto.getText().trim(),
					Double.parseDouble(txtValorUnitario.getText().trim()),
					Integer.parseInt(txtCantidadDisponible.getText().trim())
			);

			String respuesta = cordinador.guardarProducto(producto);
			JOptionPane.showMessageDialog(this, respuesta);

		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "Valor unitario y cantidad deben ser numéricos");
		}
	}

	private void consultarProductos() {
		StringBuilder sb = new StringBuilder();
		if (cordinador.obtenerProductos().isEmpty()) {
			sb.append("No hay productos registrados");
		} else {
			for (ProductosDTO p : cordinador.obtenerProductos()) {
				sb.append("Producto: ").append(p.getNombreProducto())
				  .append("\nValor unitario: ").append(p.getValorUnitario())
				  .append("\nCantidad disponible: ").append(p.getCantidadDisponible())
				  .append("\n-------------------------\n");
			}
		}
		areaProductos.setText(sb.toString());
	}

	private void limpiarCampos() {
		txtNombreProducto.setText("");
		txtValorUnitario.setText("");
		txtCantidadDisponible.setText("");
		areaProductos.setText("");
	}
}