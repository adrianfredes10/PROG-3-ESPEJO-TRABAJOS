/**
 * Clase principal que demuestra el uso de toString() con composición y colecciones anidadas
 */
public class Main {
    public static void main(String[] args) {
        // Crear el primer curso
        Curso curso1 = new Curso("Estructuras de Datos", "Prof. Carlos Ruiz");
        
        // Agregar estudiantes al primer curso
        curso1.agregarEstudiante(new Estudiante("Juan", 20, "Ingeniería en Sistemas"));
        curso1.agregarEstudiante(new Estudiante("María", 22, "Ingeniería en Sistemas"));
        curso1.agregarEstudiante(new Estudiante("Pedro", 21, "Ingeniería en Sistemas"));
        curso1.agregarEstudiante(new Estudiante("Ana", 19, "Ingeniería en Sistemas"));
        curso1.agregarEstudiante(new Estudiante("Luis", 23, "Ingeniería en Sistemas"));
        
        // Crear el segundo curso
        Curso curso2 = new Curso("Programación Orientada a Objetos", "Prof. Laura Martínez");
        
        // Agregar estudiantes al segundo curso
        curso2.agregarEstudiante(new Estudiante("Carlos", 20, "Ingeniería en Sistemas"));
        curso2.agregarEstudiante(new Estudiante("Sofía", 21, "Ingeniería en Sistemas"));
        curso2.agregarEstudiante(new Estudiante("Diego", 22, "Ingeniería en Sistemas"));
        
        // Mostrar los cursos usando toString()
        System.out.println("=== CURSO 1 ===");
        System.out.println(curso1);
        System.out.println();
        
        System.out.println("=== CURSO 2 ===");
        System.out.println(curso2);
        System.out.println();
        
        // También se puede usar directamente en System.out.println
        System.out.println("=== IMPRESIÓN DIRECTA ===");
        System.out.println(curso1);
    }
}

