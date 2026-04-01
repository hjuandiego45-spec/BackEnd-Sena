package modelo;

import modelo.dto.ProductosDTO;
import modelo.dto.UsuariosDTO;
import modelo.dto.VentasDTO;

public class Procesos {

	public String validarUsuario(UsuariosDTO usuario) {
		if (usuario.getNombre().trim().isEmpty()) {
			return "Ingrese el nombre";
		}
		if (usuario.getApellido().trim().isEmpty()) {
			return "Ingrese el apellido";
		}
		if (usuario.getDocumento().trim().isEmpty()) {
			return "Ingrese el documento";
		}
		if (usuario.getTelefono().trim().isEmpty()) {
			return "Ingrese el teléfono";
		}
		if (usuario.getEdad() <= 0) {
			return "La edad debe ser mayor que cero";
		}
		return "OK";
	}

	public String validarProducto(ProductosDTO producto) {
		if (producto.getNombreProducto().trim().isEmpty()) {
			return "Ingrese el nombre del producto";
		}
		if (producto.getValorUnitario() <= 0) {
			return "El valor unitario debe ser mayor que cero";
		}
		if (producto.getCantidadDisponible() < 0) {
			return "La cantidad disponible no puede ser negativa";
		}
		return "OK";
	}

	public String validarCantidadVenta(int cantidadSolicitada, int cantidadDisponible) {
		if (cantidadSolicitada <= 0) {
			return "La cantidad de venta debe ser mayor que cero";
		}
		if (cantidadSolicitada > cantidadDisponible) {
			return "No hay suficiente inventario disponible";
		}
		return "OK";
	}

	public double calcularDescuento(String tipo, double totalCompra) {
		if (tipo == null) {
			return 0;
		}

		switch (tipo.toUpperCase()) {
		case "A":
			return totalCompra * 0.40;
		case "B":
			return totalCompra * 0.20;
		case "C":
			return totalCompra * 0.10;
		default:
			return 0;
		}
	}

	public VentasDTO realizarVenta(UsuariosDTO usuario, ProductosDTO producto, int cantidadComprada) {
		double totalCompra = producto.getValorUnitario() * cantidadComprada;
		double descuento = calcularDescuento(usuario.getTipo(), totalCompra);
		double totalPagar = totalCompra - descuento;

		VentasDTO venta = new VentasDTO();
		venta.setUsuario(usuario);
		venta.setProducto(producto);
		venta.setCantidadComprada(cantidadComprada);
		venta.setTotalCompra(totalCompra);
		venta.setDescuento(descuento);
		venta.setTotalPagar(totalPagar);

		return venta;
	}
}