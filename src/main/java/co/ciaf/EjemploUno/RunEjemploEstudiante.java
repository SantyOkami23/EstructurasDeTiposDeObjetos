package co.ciaf.EjemploUno;

public class RunEjemploEstudiante {
    public static void main(String[] args) {

        EstudianteService service = new EstudianteService();


        service.agregarEstudiante(new Estudiante("Sofía", 20, 4.5));
        service.agregarEstudiante(new Estudiante("Mateo", 22, 3.8));
        service.agregarEstudiante(new Estudiante("Valentina", 19, 4.9));


        service.listarEstudiantes();

        // Buscar
        Estudiante buscado = service.buscarPorNombre("Sofía");
        if (buscado != null) {
            System.out.println("Encontrado: " + buscado.nombre + " tiene promedio " + buscado.promedio);
        }


        boolean eliminado = service.eliminarPorNombre("Mateo");
        System.out.println(eliminado ? "Eliminado correctamente" : "No se encontró");

        Estudiante mejor = service.obtenerMejorPromedio();
        if (mejor != null) {
            System.out.println("Mejor estudiante: " + mejor.nombre + " con promedio " + mejor.promedio);
        }
    }
}
