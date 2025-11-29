package co.ciaf.EjemploDoS;

public class RunEjemploEstudianteClase {
    public static void main(String[] args) {

        EstudianteClaseService service = new EstudianteClaseService();


        service.agregarEstudiante("Programación I", new Estudiante("Sofía", 20, 4.5));
        service.agregarEstudiante("Programación I", new Estudiante("Mateo", 22, 3.9));
        service.agregarEstudiante("Estructuras", new Estudiante("Valentina", 19, 4.8));


        service.listarPorClase("Programación I");


        Estudiante buscado = service.buscarEnClase("Programación I", "Sofía");
        if (buscado != null) {
            System.out.println("Encontrada: " + buscado.nombre);
        }


        Estudiante mejor = service.mejorPromedio("Programación I");
        if (mejor != null) {
            System.out.println("Mejor estudiante: " + mejor.nombre + " con promedio " + mejor.promedio);
        }


        boolean eliminado = service.eliminarDeClase("Programación I", "Mateo");
        System.out.println(eliminado ? "Eliminado correctamente" : "No se encontró");


        service.listarTodo();
    }
}
