package modelo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import modelo.conexion.ConexionDB;
import modelo.dto.ProductosDTO;
import modelo.dto.UsuariosDTO;
import modelo.dto.VentasDTO;

public class VentasDAO {

	public String guardarVenta(VentasDTO venta) {

		String sqlUsuario = "SELECT id_usuario FROM usuarios WHERE documento = ?";
		String sqlProducto = "SELECT id_producto FROM productos WHERE nombre_producto = ?";
		String sqlVenta = "INSERT INTO ventas(id_usuario, id_producto, cantidad_comprada, total_compra, descuento, total_pagar) VALUES (?, ?, ?, ?, ?, ?)";

		try (Connection con = ConexionDB.obtenerConexion()) {

			int idUsuario = 0;
			int idProducto = 0;

			try (PreparedStatement psUsuario = con.prepareStatement(sqlUsuario)) {
				psUsuario.setString(1, venta.getUsuario().getDocumento());
				ResultSet rsUsuario = psUsuario.executeQuery();

				if (rsUsuario.next()) {
					idUsuario = rsUsuario.getInt("id_usuario");
				} else {
					return "No se encontró el usuario en la base de datos";
				}
			}

			try (PreparedStatement psProducto = con.prepareStatement(sqlProducto)) {
				psProducto.setString(1, venta.getProducto().getNombreProducto());
				ResultSet rsProducto = psProducto.executeQuery();

				if (rsProducto.next()) {
					idProducto = rsProducto.getInt("id_producto");
				} else {
					return "No se encontró el producto en la base de datos";
				}
			}

			try (PreparedStatement psVenta = con.prepareStatement(sqlVenta)) {
				psVenta.setInt(1, idUsuario);
				psVenta.setInt(2, idProducto);
				psVenta.setInt(3, venta.getCantidadComprada());
				psVenta.setDouble(4, venta.getTotalCompra());
				psVenta.setDouble(5, venta.getDescuento());
				psVenta.setDouble(6, venta.getTotalPagar());

				psVenta.executeUpdate();
			}

			return "Venta registrada correctamente";

		} catch (Exception e) {
			return "Error al guardar venta: " + e.getMessage();
		}
	}

	public ArrayList<VentasDTO> obtenerListaVentas() {

		ArrayList<VentasDTO> lista = new ArrayList<>();

		String sql = "SELECT "
				+ "u.nombre, u.apellido, u.documento, u.edad, u.telefono, u.tipo, "
				+ "p.nombre_producto, p.valor_unitario, "
				+ "v.cantidad_comprada, v.total_compra, v.descuento, v.total_pagar "
				+ "FROM ventas v "
				+ "INNER JOIN usuarios u ON v.id_usuario = u.id_usuario "
				+ "INNER JOIN productos p ON v.id_producto = p.id_producto";

		try (Connection con = ConexionDB.obtenerConexion();
			 PreparedStatement ps = con.prepareStatement(sql);
			 ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				UsuariosDTO usuario = new UsuariosDTO();
				usuario.setNombre(rs.getString("nombre"));
				usuario.setApellido(rs.getString("apellido"));
				usuario.setDocumento(rs.getString("documento"));
				usuario.setEdad(rs.getInt("edad"));
				usuario.setTelefono(rs.getString("telefono"));
				usuario.setTipo(rs.getString("tipo"));

				ProductosDTO producto = new ProductosDTO();
				producto.setNombreProducto(rs.getString("nombre_producto"));
				producto.setValorUnitario(rs.getDouble("valor_unitario"));

				VentasDTO venta = new VentasDTO();
				venta.setUsuario(usuario);
				venta.setProducto(producto);
				venta.setCantidadComprada(rs.getInt("cantidad_comprada"));
				venta.setTotalCompra(rs.getDouble("total_compra"));
				venta.setDescuento(rs.getDouble("descuento"));
				venta.setTotalPagar(rs.getDouble("total_pagar"));

				lista.add(venta);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return lista;
	}
}