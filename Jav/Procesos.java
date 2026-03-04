import javax.swing.JOptionPane;

public class Procesos {
	
	Operario miOperario;
	ModeloDatos miModeloDatos;
	
	public Procesos() {
		
		miModeloDatos=new ModeloDatos();
		
		int preg=0;
		
		do {
			
			crearOperario();
			calcularSueldoFinal();
			
			
			preg=Integer.parseInt(JOptionPane.showInputDialog("PARA FINALIZAR OPRIMA EL # 0 "
					+ " O CUALQUIER OTRO # PARA CONTINAR"));
			
		} while (preg!=0);
		
		
		miModeloDatos.consultarListaOperarios();
		System.out.println();
		
		for (int i = 0; i < 3; i++) {
			String doc=JOptionPane.showInputDialog("Ingrese el documento del operario a consultar");
			miModeloDatos.consultarOperario(doc);
		}
		
		
		System.out.println("CHAO CHAO ADIÓS");
	
	}
	
	public void crearOperario() {
		miOperario=new Operario();
		miOperario.setDocumento(JOptionPane.
				showInputDialog("Ingrese el documento"));
		miOperario.setNombre(JOptionPane.
				showInputDialog("Ingrese el nombre"));
	    miOperario.setSueldo(Double.
	    		parseDouble(JOptionPane.
	    				showInputDialog("Ingrese el sueldo actual")));
	    miOperario.setAniosAntiguedad(Integer.parseInt(JOptionPane.
	    		showInputDialog("Ingrese los años de antiguedad")));
	    
	    //imprimirInformacion();
	}
	
	public void calcularSueldoFinal() {
		double sueldo=miOperario.getSueldo();
		int antiguedad=miOperario.getAniosAntiguedad();
		
		double aumento=0;
		
		if (sueldo<500 && antiguedad>=10) {
			System.out.println("Aumento del 20");
			
			aumento=sueldo+(sueldo*0.1);
			
		}else if(sueldo<500 && antiguedad<10) {
			System.out.println("Aumento del 5");
			aumento=sueldo+(sueldo*0.05);
			
		}else if(sueldo>=500) {
			System.out.println("No hay aumento, imprime el mismo sueldo");
			aumento=sueldo;
		}
		
		System.out.println("El salario final de "+miOperario.getNombre()+" es: "+aumento);
		JOptionPane.showMessageDialog(null, "El salario final de "+miOperario.getNombre()+" es: "+aumento);
		miOperario.setSueldoFinal(aumento);
		
		miModeloDatos.registrarOperario(miOperario);
		
		imprimirInformacion();
		
	}
	
	
	public void imprimirInformacion() {
		System.out.println();
		System.out.println("___________ DATOS DEL OPERARIO ________________");
		
		System.out.println(miOperario);
		System.out.println("________________________________________________");
		System.out.println();
	
	}


}