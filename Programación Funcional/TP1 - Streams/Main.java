import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Clase principal que demuestra el uso de Streams en Java
 * Muestra operaciones intermedias y terminales para procesar colecciones
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== TRABAJO PRACTICO - PROGRAMACION FUNCIONAL (STREAMS) ===\n");

        // Crear lista de alumnos
        List<Alumno> alumnos = new ArrayList<>();
        alumnos.add(new Alumno("Juan Perez", 8.5, "Matematicas"));
        alumnos.add(new Alumno("Maria Garcia", 6.5, "Matematicas"));
        alumnos.add(new Alumno("Pedro Rodriguez", 9.0, "Historia"));
        alumnos.add(new Alumno("Ana Martinez", 7.5, "Historia"));
        alumnos.add(new Alumno("Luis Fernandez", 5.0, "Matematicas"));
        alumnos.add(new Alumno("Sofia Lopez", 8.0, "Historia"));
        alumnos.add(new Alumno("Carlos Ruiz", 9.5, "Matematicas"));
        alumnos.add(new Alumno("Laura Sanchez", 7.0, "Historia"));
        alumnos.add(new Alumno("Diego Torres", 6.0, "Matematicas"));
        alumnos.add(new Alumno("Elena Vargas", 8.8, "Historia"));

        System.out.println("=== LISTA DE ALUMNOS ===\n");
        alumnos.forEach(alumno -> System.out.println("  " + alumno));
        System.out.println();

        // ========== 1. OBTENER NOMBRES DE ALUMNOS APROBADOS EN MAYÚSCULAS Y ORDENADOS ==========
        System.out.println("=== 1. NOMBRES DE ALUMNOS APROBADOS (NOTA >= 7) EN MAYUSCULAS Y ORDENADOS ===\n");

        List<String> nombresAprobados = alumnos.stream()
                .filter(alumno -> alumno.getNota() >= 7)  // Operación intermedia: filtrado
                .map(alumno -> alumno.getNombre().toUpperCase())  // Operación intermedia: mapeo
                .sorted()  // Operación intermedia: ordenamiento
                .collect(Collectors.toList());  // Operación terminal: recolección

        System.out.println("Nombres de alumnos aprobados (nota >= 7) en mayúsculas y ordenados:");
        nombresAprobados.forEach(nombre -> System.out.println("  - " + nombre));
        System.out.println("Total de alumnos aprobados: " + nombresAprobados.size());
        System.out.println();

        // Explicación del pipeline
        System.out.println("Pipeline de Streams:");
        System.out.println("  alumnos.stream()                                    // Crear stream");
        System.out.println("  .filter(alumno -> alumno.getNota() >= 7)            // Filtrar aprobados");
        System.out.println("  .map(alumno -> alumno.getNombre().toUpperCase())    // Mapear a nombres en mayúsculas");
        System.out.println("  .sorted()                                           // Ordenar alfabéticamente");
        System.out.println("  .collect(Collectors.toList())                       // Recolectar en lista");
        System.out.println();

        // ========== 2. CALCULAR EL PROMEDIO GENERAL DE NOTAS ==========
        System.out.println("=== 2. CALCULAR EL PROMEDIO GENERAL DE NOTAS ===\n");

        double promedioGeneral = alumnos.stream()
                .mapToDouble(Alumno::getNota)  // Operación intermedia: mapeo a double
                .average()  // Operación terminal: calcular promedio
                .orElse(0.0);  // Valor por defecto si no hay elementos

        System.out.println("Promedio general de notas: " + String.format("%.2f", promedioGeneral));
        System.out.println();

        // Alternativa usando reduce
        double promedioConReduce = alumnos.stream()
                .mapToDouble(Alumno::getNota)
                .reduce(0.0, Double::sum) / alumnos.size();

        System.out.println("Promedio general (usando reduce): " + String.format("%.2f", promedioConReduce));
        System.out.println();

        // Explicación
        System.out.println("Pipeline para calcular promedio:");
        System.out.println("  alumnos.stream()                                    // Crear stream");
        System.out.println("  .mapToDouble(Alumno::getNota)                       // Mapear a valores double");
        System.out.println("  .average()                                          // Calcular promedio");
        System.out.println("  .orElse(0.0)                                        // Valor por defecto");
        System.out.println();

        // ========== 3. AGRUPAR ALUMNOS POR CURSO USANDO Collectors.groupingBy() ==========
        System.out.println("=== 3. AGRUPAR ALUMNOS POR CURSO USANDO Collectors.groupingBy() ===\n");

        Map<String, List<Alumno>> alumnosPorCurso = alumnos.stream()
                .collect(Collectors.groupingBy(Alumno::getCurso));  // Operación terminal: agrupar

        System.out.println("Alumnos agrupados por curso:");
        alumnosPorCurso.forEach((curso, listaAlumnos) -> {
            System.out.println("  Curso: " + curso);
            System.out.println("    Cantidad de alumnos: " + listaAlumnos.size());
            listaAlumnos.forEach(alumno -> System.out.println("      - " + alumno.getNombre() + " (nota: " + alumno.getNota() + ")"));
            System.out.println();
        });
        System.out.println();

        // Calcular promedio por curso
        System.out.println("--- Promedio de notas por curso ---");
        Map<String, Double> promedioPorCurso = alumnos.stream()
                .collect(Collectors.groupingBy(
                        Alumno::getCurso,
                        Collectors.averagingDouble(Alumno::getNota)
                ));

        promedioPorCurso.forEach((curso, promedio) -> {
            System.out.println("  Curso: " + curso + " - Promedio: " + String.format("%.2f", promedio));
        });
        System.out.println();

        // Contar alumnos por curso
        System.out.println("--- Cantidad de alumnos por curso ---");
        Map<String, Long> cantidadPorCurso = alumnos.stream()
                .collect(Collectors.groupingBy(
                        Alumno::getCurso,
                        Collectors.counting()
                ));

        cantidadPorCurso.forEach((curso, cantidad) -> {
            System.out.println("  Curso: " + curso + " - Cantidad: " + cantidad);
        });
        System.out.println();

        // Explicación
        System.out.println("Pipeline para agrupar:");
        System.out.println("  alumnos.stream()                                    // Crear stream");
        System.out.println("  .collect(Collectors.groupingBy(Alumno::getCurso))   // Agrupar por curso");
        System.out.println();

        // ========== 4. OBTENER LOS 3 MEJORES PROMEDIOS ==========
        System.out.println("=== 4. OBTENER LOS 3 MEJORES PROMEDIOS ===\n");

        List<Alumno> top3Mejores = alumnos.stream()
                .sorted(Comparator.comparing(Alumno::getNota).reversed())  // Operación intermedia: ordenar descendente
                .limit(3)  // Operación intermedia: limitar a 3
                .collect(Collectors.toList());  // Operación terminal: recolectar

        System.out.println("Los 3 alumnos con mejores notas:");
        for (int i = 0; i < top3Mejores.size(); i++) {
            Alumno alumno = top3Mejores.get(i);
            System.out.println("  " + (i + 1) + ". " + alumno.getNombre() + 
                             " - Nota: " + alumno.getNota() + " - Curso: " + alumno.getCurso());
        }
        System.out.println();

        // Alternativa: solo nombres y notas
        System.out.println("--- Solo nombres y notas de los top 3 ---");
        List<String> top3Nombres = alumnos.stream()
                .sorted(Comparator.comparing(Alumno::getNota).reversed())
                .limit(3)
                .map(alumno -> alumno.getNombre() + " (" + alumno.getNota() + ")")
                .collect(Collectors.toList());

        top3Nombres.forEach(nombre -> System.out.println("  - " + nombre));
        System.out.println();

        // Explicación
        System.out.println("Pipeline para obtener top 3:");
        System.out.println("  alumnos.stream()                                    // Crear stream");
        System.out.println("  .sorted(Comparator.comparing(Alumno::getNota).reversed())  // Ordenar por nota descendente");
        System.out.println("  .limit(3)                                           // Limitar a 3 elementos");
        System.out.println("  .collect(Collectors.toList())                       // Recolectar en lista");
        System.out.println();

        // ========== OPERACIONES ADICIONALES ==========
        System.out.println("=== 5. OPERACIONES ADICIONALES ===\n");

        // Alumnos aprobados por curso
        System.out.println("--- Alumnos aprobados por curso ---");
        Map<String, List<Alumno>> aprobadosPorCurso = alumnos.stream()
                .filter(Alumno::estaAprobado)
                .collect(Collectors.groupingBy(Alumno::getCurso));

        aprobadosPorCurso.forEach((curso, listaAlumnos) -> {
            System.out.println("  Curso: " + curso + " - Aprobados: " + listaAlumnos.size());
            listaAlumnos.forEach(alumno -> System.out.println("      - " + alumno.getNombre() + " (nota: " + alumno.getNota() + ")"));
        });
        System.out.println();

        // Nota máxima y mínima
        System.out.println("--- Nota máxima y mínima ---");
        double notaMaxima = alumnos.stream()
                .mapToDouble(Alumno::getNota)
                .max()
                .orElse(0.0);

        double notaMinima = alumnos.stream()
                .mapToDouble(Alumno::getNota)
                .min()
                .orElse(0.0);

        System.out.println("  Nota máxima: " + notaMaxima);
        System.out.println("  Nota mínima: " + notaMinima);
        System.out.println();

        // Suma total de notas
        System.out.println("--- Suma total de notas ---");
        double sumaTotal = alumnos.stream()
                .mapToDouble(Alumno::getNota)
                .sum();

        System.out.println("  Suma total: " + sumaTotal);
        System.out.println();

        // ========== RESUMEN ==========
        System.out.println("=== 6. RESUMEN ===\n");
        System.out.println("Operaciones intermedias (lazy):");
        System.out.println("  - filter(): Filtrar elementos");
        System.out.println("  - map(): Transformar elementos");
        System.out.println("  - sorted(): Ordenar elementos");
        System.out.println("  - limit(): Limitar cantidad de elementos");
        System.out.println("  - distinct(): Eliminar duplicados");
        System.out.println();
        System.out.println("Operaciones terminales (eager):");
        System.out.println("  - collect(): Recolectar en colección");
        System.out.println("  - forEach(): Ejecutar acción para cada elemento");
        System.out.println("  - reduce(): Reducir a un valor");
        System.out.println("  - average(): Calcular promedio");
        System.out.println("  - sum(): Calcular suma");
        System.out.println("  - max()/min(): Obtener máximo/mínimo");
        System.out.println();
        System.out.println("Collectors:");
        System.out.println("  - Collectors.toList(): Recolectar en lista");
        System.out.println("  - Collectors.groupingBy(): Agrupar por criterio");
        System.out.println("  - Collectors.averagingDouble(): Calcular promedio");
        System.out.println("  - Collectors.counting(): Contar elementos");
        System.out.println();
        System.out.println("Ventajas de Streams:");
        System.out.println("  ✓ Codigo declarativo y legible");
        System.out.println("  ✓ Pipeline de operaciones");
        System.out.println("  ✓ Operaciones lazy (eficientes)");
        System.out.println("  ✓ Paralelizacion facil");
        System.out.println("  ✓ Reemplaza codigo imperativo");
    }
}

