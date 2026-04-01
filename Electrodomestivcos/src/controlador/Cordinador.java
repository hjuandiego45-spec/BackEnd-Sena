package controlador;

import java.util.ArrayList;

import modelo.Procesos;
import modelo.dao.ProductosDAO;
import modelo.dao.UsuariosDAO;
import modelo.dao.VentasDAO;
import modelo.dto.ProductosDTO;
import modelo.dto.UsuariosDTO;
import modelo.dto.VentasDTO;

public class Cordinador {

	private Relaciones relaciones;
	private Procesos procesos;
	private UsuariosDAO usuariosDAO;
	private ProductosDAO productosDAO;
	private VentasDAO ventasDAO;

	public Cordinador() {
		procesos = new Procesos();
		usuariosDAO = new UsuariosDAO();
		productosDAO = new ProductosDAO();
		ventasDAO = new VentasDAO();
	}

	public void setRelaciones(Relaciones relaciones) {
		this.relaciones = relaciones;
	}

	public Relaciones getRelaciones() {
		return relaciones;
	}

	public String guardarUsuario(UsuariosDTO usuario) {
		String validacion = procesos.validarUsuario(usuario);
		if (!validacion.equals("OK")) {
			return validacion;
		}
		return usuariosDAO.guardarUsuario(usuario);
	}

	public String guardarProducto(ProductosDTO producto) {
		String validacion = procesos.validarProducto(producto);
		if (!validacion.equals("OK")) {
			return validacion;
		}
		return productosDAO.guardarProducto(producto);
	}

	public String registrarVenta(String documentoUsuario, String nombreProducto, int cantidad) {
		UsuariosDTO usuario = usuariosDAO.buscarUsuarioPorDocumento(documentoUsuario);
		if (usuario == null) {
			return "El usuario no se encuentra registrado";
		}

		ProductosDTO producto = productosDAO.buscarProductoPorNombre(nombreProducto);
		if (producto == null) {
			return "El producto no se encuentra registrado";
		}

		String validacion = procesos.validarCantidadVenta(cantidad, producto.getCantidadDisponible());
		if (!validacion.equals("OK")) {
			return validacion;
		}

		VentasDTO venta = procesos.realizarVenta(usuario, producto, cantidad);

		String resultadoVenta = ventasDAO.guardarVenta(venta);
		if (resultadoVenta.equals("Venta registrada correctamente")) {
			productosDAO.descontarInventario(producto.getNombreProducto(), cantidad);
		}

		return resultadoVenta;
	}

	public UsuariosDTO buscarUsuarioPorDocumento(String documento) {
		return usuariosDAO.buscarUsuarioPorDocumento(documento);
	}

	public ProductosDTO buscarProductoPorNombre(String nombreProducto) {
		return productosDAO.buscarProductoPorNombre(nombreProducto);
	}

	public ArrayList<UsuariosDTO> obtenerUsuarios() {
		return usuariosDAO.obtenerListaUsuarios();
	}

	public ArrayList<ProductosDTO> obtenerProductos() {
		return productosDAO.obtenerListaProductos();
	}

	public ArrayList<VentasDTO> obtenerVentas() {
		return ventasDAO.obtenerListaVentas();
	}

	public String generarReporteGeneral() {
		StringBuilder sb = new StringBuilder();

		sb.append("===== USUARIOS REGISTRADOS =====\n");
		ArrayList<UsuariosDTO> usuarios = usuariosDAO.obtenerListaUsuarios();
		if (usuarios.isEmpty()) {
			sb.append("No hay usuarios registrados\n");
		} else {
			for (UsuariosDTO u : usuarios) {
				sb.append("Nombre: ").append(u.getNombre()).append(" ").append(u.getApellido())
				  .append(" | Documento: ").append(u.getDocumento())
				  .append(" | Tipo: ").append(u.getTipo()).append("\n");
			}
		}

		sb.append("\n===== PRODUCTOS REGISTRADOS =====\n");
		ArrayList<ProductosDTO> productos = productosDAO.obtenerListaProductos();
		if (productos.isEmpty()) {
			sb.append("No hay productos registrados\n");
		} else {
			for (ProductosDTO p : productos) {
				sb.append("Producto: ").append(p.getNombreProducto())
				  .append(" | Valor: ").append(p.getValorUnitario())
				  .append(" | Stock: ").append(p.getCantidadDisponible()).append("\n");
			}
		}

		sb.append("\n===== VENTAS REALIZADAS =====\n");
		ArrayList<VentasDTO> ventas = ventasDAO.obtenerListaVentas();
		if (ventas.isEmpty()) {
			sb.append("No hay ventas registradas\n");
		} else {
			for (VentasDTO v : ventas) {
				sb.append("Cliente: ").append(v.getUsuario().getNombre()).append(" ").append(v.getUsuario().getApellido())
				  .append(" | Producto: ").append(v.getProducto().getNombreProducto())
				  .append(" | Cantidad: ").append(v.getCantidadComprada())
				  .append(" | Total pagar: ").append(v.getTotalPagar()).append("\n");
			}
		}

		return sb.toString();
	}
}