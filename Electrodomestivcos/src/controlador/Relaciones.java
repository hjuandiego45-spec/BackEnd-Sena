package controlador;

import vista.VentanaPrincipal;
import vista.VentanaProductos;
import vista.VentanaReportes;
import vista.VentanaUsuarios;
import vista.VentanaVentas;

public class Relaciones {

	private Cordinador cordinador;
	private VentanaPrincipal ventanaPrincipal;
	private VentanaUsuarios ventanaUsuarios;
	private VentanaProductos ventanaProductos;
	private VentanaVentas ventanaVentas;
	private VentanaReportes ventanaReportes;

	public void setCordinador(Cordinador cordinador) {
		this.cordinador = cordinador;
	}

	public Cordinador getCordinador() {
		return cordinador;
	}

	public VentanaPrincipal getVentanaPrincipal() {
		return ventanaPrincipal;
	}

	public void setVentanaPrincipal(VentanaPrincipal ventanaPrincipal) {
		this.ventanaPrincipal = ventanaPrincipal;
	}

	public VentanaUsuarios getVentanaUsuarios() {
		return ventanaUsuarios;
	}

	public void setVentanaUsuarios(VentanaUsuarios ventanaUsuarios) {
		this.ventanaUsuarios = ventanaUsuarios;
	}

	public VentanaProductos getVentanaProductos() {
		return ventanaProductos;
	}

	public void setVentanaProductos(VentanaProductos ventanaProductos) {
		this.ventanaProductos = ventanaProductos;
	}

	public VentanaVentas getVentanaVentas() {
		return ventanaVentas;
	}

	public void setVentanaVentas(VentanaVentas ventanaVentas) {
		this.ventanaVentas = ventanaVentas;
	}

	public VentanaReportes getVentanaReportes() {
		return ventanaReportes;
	}

	public void setVentanaReportes(VentanaReportes ventanaReportes) {
		this.ventanaReportes = ventanaReportes;
	}

	public void iniciar() {
		ventanaPrincipal.setVisible(true);
	}
}