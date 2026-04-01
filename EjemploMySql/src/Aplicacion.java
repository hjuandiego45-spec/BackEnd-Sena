import javax.swing.JOptionPane;

import Dao.EmpleadoDAO;
import Vo.EmpleadoVO;

public class Aplicacion {


	EmpleadoDAO miEmpleadoDao;
	
	public void iniciar() {
		miEmpleadoDao=new EmpleadoDAO();
		solicitarDatos();
		consultarEmpleado();
	}

	private void consultarEmpleado() {
		String documento=JOptionPane.showInputDialog("Ingrese el documento de la persona");
		
		EmpleadoVO miEmpleado=miEmpleadoDao.consultarUsuario(documento);
		System.out.println(miEmpleado.toString());
	}

	private void solicitarDatos() {
		
		EmpleadoVO miEmpleado=new EmpleadoVO();
	
		
		miEmpleado.setDocumento(JOptionPane.showInputDialog("Ingrese el documento"));
		miEmpleado.setNombre(JOptionPane.showInputDialog("Ingrese el nombre"));
		miEmpleado.setDireccion(JOptionPane.showInputDialog("Ingrese la direccion"));
		miEmpleado.setSalario(Double.parseDouble(JOptionPane.showInputDialog("Ingrese el salario")));
		miEmpleado.setSexo(JOptionPane.showInputDialog("Ingrese el sexo: M/F"));
		miEmpleado.setTelefono(JOptionPane.showInputDialog("Ingrese el Telefono"));
		miEmpleado.setTipo(Integer.parseInt(JOptionPane.showInputDialog("Ingrese el Tipo")));
		miEmpleado.setPassword(JOptionPane.showInputDialog("Ingrese el pass"));
		
		String resp=miEmpleadoDao.registrarEmpleado(miEmpleado);
		if (resp.equals("ok")) {
			System.out.println("Se registró el empleado "+miEmpleado.getNombre()+" satisfactoriamente");
		}else {
			System.out.println("No se pudo registrar");
		}
		
		
	}
	
	
}
