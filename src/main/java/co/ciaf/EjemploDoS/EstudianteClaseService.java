package co.ciaf.EjemploDoS;

import java.util.ArrayList;
import java.util.HashMap;

public class EstudianteClaseService {

    HashMap<String, ArrayList<Estudiante>> mapa = new HashMap<>();


    public void agregarEstudiante(String clase, Estudiante e) {

        if (!mapa.containsKey(clase)) {
            mapa.put(clase, new ArrayList<>());
        }

        mapa.get(clase).add(e);
    }


    public void listarPorClase(String clase) {
        if (!mapa.containsKey(clase)) {
            System.out.println("No existe la clase: " + clase);
            return;
        }

        System.out.println("=== Estudiantes de la clase " + clase + " ===");
        for (Estudiante e : mapa.get(clase)) {
            System.out.println(e.nombre + " | Edad: " + e.edad + " | Promedio: " + e.promedio);
        }
    }


    public void listarTodo() {
        System.out.println("=== Listado de todas las clases ===");
        for (String clase : mapa.keySet()) {
            listarPorClase(clase);
            System.out.println("--------------------------");
        }
    }


    public Estudiante buscarEnClase(String clase, String nombre) {

        if (!mapa.containsKey(clase)) return null;

        for (Estudiante e : mapa.get(clase)) {
            if (e.nombre.equalsIgnoreCase(nombre)) {
                return e;
            }
        }

        return null;
    }


    public boolean eliminarDeClase(String clase, String nombre) {

        if (!mapa.containsKey(clase)) return false;

        ArrayList<Estudiante> lista = mapa.get(clase);

        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).nombre.equalsIgnoreCase(nombre)) {
                lista.remove(i);
                return true;
            }
        }

        return false;
    }


    public Estudiante mejorPromedio(String clase) {

        if (!mapa.containsKey(clase)) return null;

        ArrayList<Estudiante> lista = mapa.get(clase);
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
