package vista;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import controlador.Cordinador;
import modelo.dto.UsuariosDTO;

public class VentanaUsuarios extends JDialog {

	private static final long serialVersionUID = 1L;
	private JPanel panel;

	private JTextField txtNombre;
	private JTextField txtApellido;
	private JTextField txtDocumento;
	private JTextField txtEdad;
	private JTextField txtTelefono;
	private JComboBox<String> cbmAfiliacion;
	private JTextArea areaUsuarios;

	private JButton btnGuardar;
	private JButton btnLimpiar;
	private JButton btnConsultar;

	private Cordinador cordinador;

	public VentanaUsuarios() {
		setTitle("Usuarios");
		setModal(true);
		setBounds(100, 100, 800, 600);
		setLocationRelativeTo(null);
		setResizable(false);
		getContentPane().setLayout(null);

		panel = new JPanel();
		panel.setBackground(Color.WHITE);
		panel.setBounds(0, 0, 784, 561);
		panel.setLayout(null);
		getContentPane().add(panel);

		JLabel lblTitulo = new JLabel("REGISTRO DE USUARIOS");
		lblTitulo.setForeground(new Color(70, 130, 180));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
		lblTitulo.setBounds(220, 20, 350, 35);
		panel.add(lblTitulo);

		panel.add(crearLabel("Nombre", 50, 90));
		panel.add(crearLabel("Apellido", 50, 130));
		panel.add(crearLabel("Documento", 50, 170));
		panel.add(crearLabel("Edad", 50, 210));
		panel.add(crearLabel("Teléfono", 50, 250));
		panel.add(crearLabel("Tipo", 50, 290));

		txtNombre = crearTextField(180, 90);
		txtApellido = crearTextField(180, 130);
		txtDocumento = crearTextField(180, 170);
		txtEdad = crearTextField(180, 210);
		txtTelefono = crearTextField(180, 250);

		panel.add(txtNombre);
		panel.add(txtApellido);
		panel.add(txtDocumento);
		panel.add(txtEdad);
		panel.add(txtTelefono);

		cbmAfiliacion = new JComboBox<String>();
		cbmAfiliacion.addItem("Seleccione");
		cbmAfiliacion.addItem("A");
		cbmAfiliacion.addItem("B");
		cbmAfiliacion.addItem("C");
		cbmAfiliacion.setBounds(180, 290, 200, 28);
		panel.add(cbmAfiliacion);

		btnGuardar = new JButton("Guardar");
		btnGuardar.setBounds(60, 350, 120, 35);
		panel.add(btnGuardar);

		btnLimpiar = new JButton("Limpiar");
		btnLimpiar.setBounds(200, 350, 120, 35);
		panel.add(btnLimpiar);

		btnConsultar = new JButton("Consultar");
		btnConsultar.setBounds(340, 350, 120, 35);
		panel.add(btnConsultar);

		areaUsuarios = new JTextArea();
		areaUsuarios.setEditable(false);
		areaUsuarios.setBounds(430, 90, 300, 340);
		panel.add(areaUsuarios);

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
		btnGuardar.addActionListener(e -> guardarUsuario());
		btnLimpiar.addActionListener(e -> limpiarCampos());
		btnConsultar.addActionListener(e -> consultarUsuarios());
	}

	private void guardarUsuario() {
		try {
			String tipo = cbmAfiliacion.getSelectedIndex() == 0 ? "" : cbmAfiliacion.getSelectedItem().toString();

			UsuariosDTO usuario = new UsuariosDTO(
					txtNombre.getText().trim(),
					txtApellido.getText().trim(),
					txtDocumento.getText().trim(),
					Integer.parseInt(txtEdad.getText().trim()),
					txtTelefono.getText().trim(),
					tipo
			);

			String respuesta = cordinador.guardarUsuario(usuario);
			JOptionPane.showMessageDialog(this, respuesta);

		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "La edad debe ser numérica");
		}
	}

	private void consultarUsuarios() {
		StringBuilder sb = new StringBuilder();
		if (cordinador.obtenerUsuarios().isEmpty()) {
			sb.append("No hay usuarios registrados");
		} else {
			for (UsuariosDTO u : cordinador.obtenerUsuarios()) {
				sb.append("Nombre: ").append(u.getNombre()).append(" ").append(u.getApellido())
				  .append("\nDocumento: ").append(u.getDocumento())
				  .append("\nEdad: ").append(u.getEdad())
				  .append("\nTeléfono: ").append(u.getTelefono())
				  .append("\nTipo: ").append(u.getTipo().isEmpty() ? "Sin tipo" : u.getTipo())
				  .append("\n-------------------------\n");
			}
		}
		areaUsuarios.setText(sb.toString());
	}

	private void limpiarCampos() {
		txtNombre.setText("");
		txtApellido.setText("");
		txtDocumento.setText("");
		txtEdad.setText("");
		txtTelefono.setText("");
		cbmAfiliacion.setSelectedIndex(0);
		areaUsuarios.setText("");
	}
}