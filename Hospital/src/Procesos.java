import javax.swing.JOptionPane;

public class Procesos {
	
	Paciente miPaciente;
	final double COSTO_DIAS=100000;
	
	public Procesos() {

		
		int x=0;
		
		do {
			
			registrarPaciente();
			calcularTotalTratamiento();
			imprimirPaciente();
			
			x=Integer.parseInt(JOptionPane.showInputDialog("Ingrese 0 para salir,"
					+ "de lo contrario registra otro paciente"));
		} while (x!=0);
		
		
		
	}
	
	private void imprimirPaciente() {
		System.out.println("_____________________");
		System.out.println(miPaciente);
		System.out.println("_____________________");
	}

	public void registrarPaciente() {
		miPaciente =new Paciente();
		miPaciente.setDocumento(JOptionPane.showInputDialog("Ingrese Medico Asignado"));
		miPaciente.setNombre(JOptionPane.showInputDialog("Ingrese el nombre del Pasiente"));
		miPaciente.setEdad(Integer.parseInt(JOptionPane.showInputDialog("Ingrese la edad del Pasiente")));
		imprimirPaciente();

		
	}
	
	public void calcularTotalTratamiento() {
		double costoTratamiento=Double.parseDouble(JOptionPane.showInputDialog("Ingrese el costo del tratamiento"));
		int diasHospital=Integer.parseInt(JOptionPane.showInputDialog("Ingrese los dias de hospitalizacion"));
		double costoMedicamentos=Double.parseDouble(JOptionPane.showInputDialog("Ingrese el costo de los medicamentos"));
		double costoDias=diasHospital*COSTO_DIAS;
		
		double costoTotalTratamiento=costoTratamiento+costoMedicamentos+costoDias;
		
		miPaciente.setValorPagar(costoTotalTratamiento);
	}
	
	public void validarDatos() {
		
	}

}