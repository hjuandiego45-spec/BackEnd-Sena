package modelo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import modelo.conexion.ConexionDB;
import modelo.dto.UsuariosDTO;

public class UsuariosDAO {

	public String guardarUsuario(UsuariosDTO usuario) {

		String sql = "INSERT INTO usuarios(nombre, apellido, documento, edad, telefono, tipo) VALUES (?, ?, ?, ?, ?, ?)";

		try (Connection con = ConexionDB.obtenerConexion();
			 PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, usuario.getNombre());
			ps.setString(2, usuario.getApellido());
			ps.setString(3, usuario.getDocumento());
			ps.setInt(4, usuario.getEdad());
			ps.setString(5, usuario.getTelefono());
			ps.setString(6, usuario.getTipo());

			ps.executeUpdate();

			return "Usuario registrado correctamente";

		} catch (Exception e) {
			return "Error al guardar usuario: " + e.getMessage();
		}
	}

	public UsuariosDTO buscarUsuarioPorDocumento(String documento) {

		String sql = "SELECT * FROM usuarios WHERE documento = ?";
		UsuariosDTO usuario = null;

		try (Connection con = ConexionDB.obtenerConexion();
			 PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, documento);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				usuario = new UsuariosDTO();
				usuario.setNombre(rs.getString("nombre"));
				usuario.setApellido(rs.getString("apellido"));
				usuario.setDocumento(rs.getString("documento"));
				usuario.setEdad(rs.getInt("edad"));
				usuario.setTelefono(rs.getString("telefono"));
				usuario.setTipo(rs.getString("tipo"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return usuario;
	}

	public ArrayList<UsuariosDTO> obtenerListaUsuarios() {

		ArrayList<UsuariosDTO> lista = new ArrayList<>();
		String sql = "SELECT * FROM usuarios";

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

				lista.add(usuario);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return lista;
	}
}