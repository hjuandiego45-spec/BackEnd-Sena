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
import modelo.dto.UsuariosDTO;
import modelo.dto.VentasDTO;

public class VentanaVentas extends JDialog {

	private static final long serialVersionUID = 1L;
	private JPanel panel;

	private JTextField txtDocumentoUsuario;
	private JTextField txtProducto;
	private JTextField txtCantidad;
	private JTextArea areaResultado;

	private JButton btnRealizarVenta;
	private JButton btnLimpiar;
	private JButton btnConsultar;

	private Cordinador cordinador;

	public VentanaVentas() {
		setTitle("Ventas");
		setModal(true);
		setBounds(100, 100, 820, 560);
		setLocationRelativeTo(null);
		setResizable(false);
		getContentPane().setLayout(null);

		panel = new JPanel();
		panel.setBackground(Color.WHITE);
		panel.setBounds(0, 0, 804, 521);
		panel.setLayout(null);
		getContentPane().add(panel);

		JLabel lblTitulo = new JLabel("REGISTRO DE VENTAS");
		lblTitulo.setForeground(new Color(70, 130, 180));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
		lblTitulo.setBounds(220, 20, 350, 35);
		panel.add(lblTitulo);

		panel.add(crearLabel("Documento usuario", 50, 100));
		panel.add(crearLabel("Producto", 50, 150));
		panel.add(crearLabel("Cantidad", 50, 200));

		txtDocumentoUsuario = crearTextField(220, 100);
		txtProducto = crearTextField(220, 150);
		txtCantidad = crearTextField(220, 200);

		panel.add(txtDocumentoUsuario);
		panel.add(txtProducto);
		panel.add(txtCantidad);

		btnRealizarVenta = new JButton("Realizar venta");
		btnRealizarVenta.setBounds(70, 280, 140, 35);
		panel.add(btnRealizarVenta);

		btnLimpiar = new JButton("Limpiar");
		btnLimpiar.setBounds(230, 280, 120, 35);
		panel.add(btnLimpiar);

		btnConsultar = new JButton("Consultar ventas");
		btnConsultar.setBounds(370, 280, 150, 35);
		panel.add(btnConsultar);

		areaResultado = new JTextArea();
		areaResultado.setEditable(false);
		areaResultado.setBounds(470, 100, 280, 320);
		panel.add(areaResultado);

		eventos();
	}

	public void setCordinador(Cordinador cordinador) {
		this.cordinador = cordinador;
	}

	private JLabel crearLabel(String texto, int x, int y) {
		JLabel label = new JLabel(texto);
		label.setFont(new Font("Arial", Font.PLAIN, 17));
		label.setBounds(x, y, 160, 25);
		return label;
	}

	private JTextField crearTextField(int x, int y) {
		JTextField txt = new JTextField();
		txt.setBounds(x, y, 180, 28);
		return txt;
	}

	private void eventos() {
		btnRealizarVenta.addActionListener(e -> realizarVenta());
		btnLimpiar.addActionListener(e -> limpiarCampos());
		btnConsultar.addActionListener(e -> consultarVentas());
	}

	private void realizarVenta() {
		try {
			String documento = txtDocumentoUsuario.getText().trim();
			String producto = txtProducto.getText().trim();
			int cantidad = Integer.parseInt(txtCantidad.getText().trim());

			UsuariosDTO usuarioBuscado = cordinador.buscarUsuarioPorDocumento(documento);
			ProductosDTO productoBuscado = cordinador.buscarProductoPorNombre(producto);

			String respuesta = cordinador.registrarVenta(documento, producto, cantidad);
			JOptionPane.showMessageDialog(this, respuesta);

			if (respuesta.equals("Venta registrada correctamente")) {
				VentasDTO ultimaVenta = cordinador.obtenerVentas().get(cordinador.obtenerVentas().size() - 1);

				areaResultado.setText(
						"Cliente: " + usuarioBuscado.getNombre() + " " + usuarioBuscado.getApellido()
						+ "\nProducto: " + productoBuscado.getNombreProducto()
						+ "\nCantidad: " + ultimaVenta.getCantidadComprada()
						+ "\nTotal compra: " + ultimaVenta.getTotalCompra()
						+ "\nDescuento: " + ultimaVenta.getDescuento()
						+ "\nTotal pagar: " + ultimaVenta.getTotalPagar()
				);
			}

		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "La cantidad debe ser numérica");
		}
	}

	private void consultarVentas() {
		StringBuilder sb = new StringBuilder();
		if (cordinador.obtenerVentas().isEmpty()) {
			sb.append("No hay ventas registradas");
		} else {
			for (VentasDTO v : cordinador.obtenerVentas()) {
				sb.append("Cliente: ").append(v.getUsuario().getNombre()).append(" ").append(v.getUsuario().getApellido())
				  .append("\nProducto: ").append(v.getProducto().getNombreProducto())
				  .append("\nCantidad: ").append(v.getCantidadComprada())
				  .append("\nTotal: ").append(v.getTotalCompra())
				  .append("\nDescuento: ").append(v.getDescuento())
				  .append("\nTotal pagar: ").append(v.getTotalPagar())
				  .append("\n-------------------------\n");
			}
		}
		areaResultado.setText(sb.toString());
	}

	private void limpiarCampos() {
		txtDocumentoUsuario.setText("");
		txtProducto.setText("");
		txtCantidad.setText("");
		areaResultado.setText("");
	}
}