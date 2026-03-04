public class Operario {
	
	private String documento;
	private String nombre;
	private double sueldo;
	private int aniosAntiguedad;
	private double sueldoFinal;
	
	public Operario() {
		
	}
	
	public Operario(String documento, String nombre, double sueldo, int aniosAntiguedad) {
		super();
		this.documento = documento;
		this.nombre = nombre;
		this.sueldo = sueldo;
		this.aniosAntiguedad = aniosAntiguedad;
	}

	public String getDocumento() {
		return documento;
	}
	public void setDocumento(String documento) {
		this.documento = documento;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public double getSueldo() {
		return sueldo;
	}
	public void setSueldo(double sueldo) {
		this.sueldo = sueldo;
	}
	public int getAniosAntiguedad() {
		return aniosAntiguedad;
	}
	public void setAniosAntiguedad(int aniosAntiguedad) {
		this.aniosAntiguedad = aniosAntiguedad;
	}

	public double getSueldoFinal() {
		return sueldoFinal;
	}

	public void setSueldoFinal(double sueldoFinal) {
		this.sueldoFinal = sueldoFinal;
	}

	@Override
	public String toString() {
		
		String datos="____________________________\n";
		datos="Documento: "+documento+"\n";
		datos+="Nombre: "+nombre+"\n";
		datos+="Sueldo: "+sueldo+"\n";
		datos+="AÃ±os de antiguedad: "+aniosAntiguedad+"\n";
		datos+="Sueldo Final: "+sueldoFinal+"\n";
		datos+="\n";
		
		return datos;
	}
	
	
	

}