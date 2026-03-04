package logica;

import entidades.Estudiante;
import java.util.HashMap;
import java.util.Map;

public class Procesos {

    private HashMap<String, Estudiante> mapaEstudiantes;

    public Procesos() {
        mapaEstudiantes = new HashMap<>();
    }

    public double calcularPromedio(double n1, double n2, double n3) {
        return (n1 + n2 + n3) / 3;
    }

    public void calcularResultado(Estudiante miEstudiante) {

        String resultado;

        if (miEstudiante.getPromedio() >= 3.5) {
            resultado = miEstudiante.getNombre() + " Gana la materia";
        } else {
            resultado = miEstudiante.getNombre() + " Pierde la materia";

            if (miEstudiante.getPromedio() > 2.5) {
                resultado += " - Puede recuperar";
            } else {
                resultado += " - No puede recuperar la materia";
            }
        }

        miEstudiante.setResultado(resultado);
    }

    public void guardarEstudiante(String documento, Estudiante est) {
        mapaEstudiantes.put(documento, est);
    }

    public Estudiante consultarEstudiante(String documento) {
        return mapaEstudiantes.get(documento);
    }

    public String listarEstudiantes() {

        if (mapaEstudiantes.isEmpty()) {
            return "No hay estudiantes registrados";
        }

        String mensaje = "";

        for (Map.Entry<String, Estudiante> entry : mapaEstudiantes.entrySet()) {

            Estudiante est = entry.getValue();

            mensaje += "Doc: " + est.getDocumento()
                    + " | Nombre: " + est.getNombre()
                    + " | Promedio: " + est.getPromedio()
                    + " | Resultado: " + est.getResultado()
                    + "\n";
        }

        return mensaje;
    }
}