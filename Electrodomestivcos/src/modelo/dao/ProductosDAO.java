package modelo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import modelo.conexion.ConexionDB;
import modelo.dto.ProductosDTO;

public class ProductosDAO {

	public String guardarProducto(ProductosDTO producto) {

		String sql = "INSERT INTO productos(nombre_producto, valor_unitario, cantidad_disponible) VALUES (?, ?, ?)";

		try (Connection con = ConexionDB.obtenerConexion();
			 PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, producto.getNombreProducto());
			ps.setDouble(2, producto.getValorUnitario());
			ps.setInt(3, producto.getCantidadDisponible());

			ps.executeUpdate();

			return "Producto registrado correctamente";

		} catch (Exception e) {
			return "Error al guardar producto: " + e.getMessage();
		}
	}

	public ProductosDTO buscarProductoPorNombre(String nombreProducto) {

		String sql = "SELECT * FROM productos WHERE nombre_producto = ?";
		ProductosDTO producto = null;

		try (Connection con = ConexionDB.obtenerConexion();
			 PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, nombreProducto);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				producto = new ProductosDTO();
				producto.setNombreProducto(rs.getString("nombre_producto"));
				producto.setValorUnitario(rs.getDouble("valor_unitario"));
				producto.setCantidadDisponible(rs.getInt("cantidad_disponible"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return producto;
	}

	public void descontarInventario(String nombreProducto, int cantidadVendida) {

		String sql = "UPDATE productos SET cantidad_disponible = cantidad_disponible - ? WHERE nombre_producto = ?";

		try (Connection con = ConexionDB.obtenerConexion();
			 PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setInt(1, cantidadVendida);
			ps.setString(2, nombreProducto);
			ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public ArrayList<ProductosDTO> obtenerListaProductos() {

		ArrayList<ProductosDTO> lista = new ArrayList<>();
		String sql = "SELECT * FROM productos";

		try (Connection con = ConexionDB.obtenerConexion();
			 PreparedStatement ps = con.prepareStatement(sql);
			 ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				ProductosDTO producto = new ProductosDTO();
				producto.setNombreProducto(rs.getString("nombre_producto"));
				producto.setValorUnitario(rs.getDouble("valor_unitario"));
				producto.setCantidadDisponible(rs.getInt("cantidad_disponible"));

				lista.add(producto);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return lista;
	}
}