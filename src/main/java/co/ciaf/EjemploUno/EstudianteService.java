package co.ciaf.EjemploUno;

import java.util.ArrayList;

public class EstudianteService {

    ArrayList<Estudiante> lista = new ArrayList<>();


    public void agregarEstudiante(Estudiante e) {
        lista.add(e);
    }


    public void listarEstudiantes() {
        System.out.println("=== Lista de Estudiantes ===");
        for (Estudiante e : lista) {
            System.out.println(e.nombre + " | Edad: " + e.edad + " | Promedio: " + e.promedio);
        }
    }


    public Estudiante buscarPorNombre(String nombre) {
        for (Estudiante e : lista) {
            if (e.nombre.equalsIgnoreCase(nombre)) {
                return e;
            }
        }
        return null;
    }


    public boolean eliminarPorNombre(String nombre) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).nombre.equalsIgnoreCase(nombre)) {
                lista.remove(i);
                return true;
            }
        }
        return false;
    }


    public Estudiante obtenerMejorPromedio() {
        if (lista.isEmpty()) return null;

        Estudiante mejor = lista.get(0);

        for (Estudiante e : lista) {
            if (e.promedio > mejor.promedio) {
                mejor = e;
            }
        }
        return mejor;
    }
}
