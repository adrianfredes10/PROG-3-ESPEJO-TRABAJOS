import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal que demuestra el uso de ArrayList con objetos Alumno
 * Muestra cómo recorrer la lista con for-each e imprimir cada elemento
 */
public class Main {
    public static void main(String[] args) {
        // Crear un ArrayList para almacenar alumnos
        List<Alumno> alumnos = new ArrayList<>();

        // Agregar varios alumnos a la lista
        alumnos.add(new Alumno("Juan", 8.5));
        alumnos.add(new Alumno("María", 9.0));
        alumnos.add(new Alumno("Pedro", 7.5));
        alumnos.add(new Alumno("Ana", 8.0));
        alumnos.add(new Alumno("Luis", 6.5));
        
        // Demostrar que ArrayList permite duplicados
        alumnos.add(new Alumno("Juan", 8.5)); // Duplicado permitido
        
        System.out.println("=== LISTA DE ALUMNOS (ArrayList) ===\n");
        System.out.println("Total de alumnos: " + alumnos.size());
        System.out.println();

        // Recorrer la lista con for-each e imprimir cada alumno
        System.out.println("=== RECORRIDO CON FOR-EACH ===");
        for (Alumno alumno : alumnos) {
            System.out.println(alumno);
        }
        System.out.println();

        // También se puede imprimir la lista directamente
        System.out.println("=== IMPRESIÓN DIRECTA DE LA LISTA ===");
        System.out.println(alumnos);
        System.out.println();

        // Demostrar que el orden de inserción se mantiene
        System.out.println("=== ORDEN DE INSERCIÓN ===");
        System.out.println("El ArrayList mantiene el orden de inserción:");
        for (int i = 0; i < alumnos.size(); i++) {
            System.out.println((i + 1) + ". " + alumnos.get(i));
        }
        System.out.println();

        // Demostrar que se permiten duplicados
        System.out.println("=== PERMISIÓN DE DUPLICADOS ===");
        Alumno alumnoDuplicado = new Alumno("María", 9.0);
        alumnos.add(alumnoDuplicado);
        System.out.println("Se agregó otro alumno con nombre 'María' y nota 9.0");
        System.out.println("Total de alumnos después de agregar duplicado: " + alumnos.size());
        System.out.println("Lista completa:");
        for (Alumno alumno : alumnos) {
            System.out.println(alumno);
        }
    }
}

