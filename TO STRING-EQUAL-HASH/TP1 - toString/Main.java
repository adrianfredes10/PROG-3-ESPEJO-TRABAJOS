import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal que demuestra el uso de toString() con herencia y listas
 */
public class Main {
    public static void main(String[] args) {
        // Crear varios objetos Estudiante
        Estudiante estudiante1 = new Estudiante("Juan", 20, "Ingeniería en Sistemas");
        Estudiante estudiante2 = new Estudiante("María", 22, "Diseño Gráfico");
        Estudiante estudiante3 = new Estudiante("Pedro", 21, "Medicina");

        // Almacenar los estudiantes en una lista
        List<Estudiante> listaEstudiantes = new ArrayList<>();
        listaEstudiantes.add(estudiante1);
        listaEstudiantes.add(estudiante2);
        listaEstudiantes.add(estudiante3);

        // Mostrar el contenido de la lista usando System.out.println
        System.out.println("=== LISTA DE ESTUDIANTES ===");
        System.out.println(listaEstudiantes);
        System.out.println();

        // También se puede mostrar cada estudiante individualmente
        System.out.println("=== ESTUDIANTES INDIVIDUALES ===");
        for (Estudiante estudiante : listaEstudiantes) {
            System.out.println(estudiante);
        }
        System.out.println();

        // Demostración del uso de toString() en Persona
        System.out.println("=== DEMOSTRACIÓN CON PERSONA ===");
        Persona persona = new Persona("Ana", 25);
        System.out.println("Persona: " + persona);
    }
}

