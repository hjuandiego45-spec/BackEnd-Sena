import java.util.HashMap;

public class ModeloDatos {

	
	HashMap<String, Operario> mapaOperarios;
	
	public ModeloDatos() {
		mapaOperarios=new HashMap<String, Operario>();
	}
	
	public void registrarOperario(Operario op) {
		mapaOperarios.put(op.getDocumento(), op);
	}
	
	public void consultarOperario(String doc) {
		if (mapaOperarios.containsKey(doc)) {
			System.out.println(mapaOperarios.get(doc));
		}else {
			System.out.println("No encuentra el operario");
		}
		
	}
	
	public void consultarListaOperarios() {
		for (Operario op : mapaOperarios.values()) {
			System.out.println(op);
		}
	}
	
	public void actualizarOperario(Operario operarioNuevo,String doc) {
		if (mapaOperarios.containsKey(doc)) {
			mapaOperarios.put(doc, operarioNuevo);
		}else {
			System.out.println("No encuentra el operario");
		}
	}
	
	public void eliminarOperario(String documento) {
		mapaOperarios.remove(documento);
	}
	
}