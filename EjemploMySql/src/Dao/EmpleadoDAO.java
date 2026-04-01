package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import Vo.EmpleadoVO;
import conexion.Conexion;

public class EmpleadoDAO {
	
	public String registrarEmpleado(EmpleadoVO miEmpleado) {
		String resultado = "";

		Connection connection = null;
		Conexion conexion = new Conexion();
		PreparedStatement preStatement = null;

		connection = conexion.getConnection();
		String consulta = "INSERT INTO empleado (documento,nombre,sexo,direccion,telefono,salario,password,tipo)"
				+ "  VALUES (?,?,?,?,?,?,?,?)";
		

		try {
			preStatement = connection.prepareStatement(consulta);
			preStatement.setString(1, miEmpleado.getDocumento());
			preStatement.setString(2, miEmpleado.getNombre());
			preStatement.setString(3, miEmpleado.getSexo());
			preStatement.setString(4, miEmpleado.getDireccion());
			preStatement.setString(5, miEmpleado.getTelefono());
			preStatement.setString(6, miEmpleado.getSalario()+"");
			preStatement.setString(7, miEmpleado.getDocumento());
			preStatement.setString(8, miEmpleado.getTipo()+"");
			preStatement.execute();

			resultado = "ok";

		} catch (SQLException e) {
			System.out.println("No se pudo registrar el empleado: " + e.getMessage());
			e.printStackTrace();
			resultado = "No se pudo registrar el empleado";
		} finally {
			conexion.desconectar();
		}

		return resultado;
	}
	
	public EmpleadoVO consultarUsuario(String doc) {
		Connection connection=null;
		Conexion miConexion=new Conexion();
		PreparedStatement statement=null;
		ResultSet result=null;
		
		EmpleadoVO miEmpleado=new EmpleadoVO();
		
		connection=miConexion.getConnection();
		
		String consulta="SELECT * FROM empleado where documento= ? ";
		
		try {
			if (connection!=null) {
				statement=connection.prepareStatement(consulta);
				statement.setString(1, doc);
				
				result=statement.executeQuery();
				
				while(result.next()==true){
					miEmpleado=new EmpleadoVO();
					miEmpleado.setDocumento(result.getString("documento"));
					miEmpleado.setNombre(result.getString("nombre"));
					miEmpleado.setSexo(result.getString("sexo"));
					miEmpleado.setDireccion(result.getString("direccion"));
					miEmpleado.setTelefono(result.getString("telefono"));
					miEmpleado.setSalario(Double.parseDouble(result.getString("salario")));
					miEmpleado.setPassword(result.getString("password"));
					miEmpleado.setTipo(Integer.parseInt(result.getString("tipo")));
				}		
				   miConexion.desconectar();
			}else{
				miEmpleado=null;
			}
			
			   
		} catch (SQLException e) {
			System.out.println("Error en la consulta del usuario: "+e.getMessage());
			e.printStackTrace();
		}
		
		return miEmpleado;
	}

}
