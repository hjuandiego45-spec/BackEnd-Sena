package controlador;

import vista.VentanaPrincipal;
import vista.VentanaProductos;
import vista.VentanaReportes;
import vista.VentanaUsuarios;
import vista.VentanaVentas;

public class Principal {

	public static void main(String[] args) {

		Cordinador cordinador = new Cordinador();
		Relaciones relaciones = new Relaciones();

		VentanaPrincipal ventanaPrincipal = new VentanaPrincipal();
		VentanaUsuarios ventanaUsuarios = new VentanaUsuarios();
		VentanaProductos ventanaProductos = new VentanaProductos();
		VentanaVentas ventanaVentas = new VentanaVentas();
		VentanaReportes ventanaReportes = new VentanaReportes();

		relaciones.setCordinador(cordinador);
		relaciones.setVentanaPrincipal(ventanaPrincipal);
		relaciones.setVentanaUsuarios(ventanaUsuarios);
		relaciones.setVentanaProductos(ventanaProductos);
		relaciones.setVentanaVentas(ventanaVentas);
		relaciones.setVentanaReportes(ventanaReportes);

		cordinador.setRelaciones(relaciones);

		ventanaPrincipal.setCordinador(cordinador);
		ventanaUsuarios.setCordinador(cordinador);
		ventanaProductos.setCordinador(cordinador);
		ventanaVentas.setCordinador(cordinador);
		ventanaReportes.setCordinador(cordinador);

		relaciones.iniciar();
	}
}