import java.util.HashMap;
import java.util.Map;

/**
 * Clase principal que demuestra el uso de HashMap para almacenar pares clave-valor
 * Muestra cómo acceder a cursos de manera eficiente usando la clave (código del curso)
 */
public class Main {
    public static void main(String[] args) {
        // Crear un HashMap donde la clave es el código del curso (String) y el valor es el Curso
        Map<String, Curso> cursos = new HashMap<>();

        System.out.println("=== AGREGANDO CURSOS AL HASHMAP ===\n");

        // Agregar varios cursos al HashMap
        cursos.put("PROG3", new Curso("Programación III", "Prof. Carlos Ruiz"));
        cursos.put("BD1", new Curso("Bases de Datos I", "Prof. Laura Martínez"));
        cursos.put("SO1", new Curso("Sistemas Operativos I", "Prof. Juan Pérez"));
        cursos.put("ED2", new Curso("Estructuras de Datos II", "Prof. Ana García"));
        cursos.put("WEB1", new Curso("Desarrollo Web I", "Prof. Luis Fernández"));

        System.out.println("Se agregaron " + cursos.size() + " cursos al HashMap");
        System.out.println();

        // Recuperar cursos por clave
        System.out.println("=== RECUPERANDO CURSOS POR CLAVE ===\n");

        String codigoBuscado = "PROG3";
        Curso cursoEncontrado = cursos.get(codigoBuscado);
        if (cursoEncontrado != null) {
            System.out.println("Curso encontrado con código '" + codigoBuscado + "':");
            System.out.println("  " + cursoEncontrado);
        } else {
            System.out.println("No se encontró un curso con código '" + codigoBuscado + "'");
        }
        System.out.println();

        codigoBuscado = "BD1";
        cursoEncontrado = cursos.get(codigoBuscado);
        if (cursoEncontrado != null) {
            System.out.println("Curso encontrado con código '" + codigoBuscado + "':");
            System.out.println("  " + cursoEncontrado);
        } else {
            System.out.println("No se encontró un curso con código '" + codigoBuscado + "'");
        }
        System.out.println();

        // Intentar recuperar un curso que no existe
        codigoBuscado = "INE001";
        cursoEncontrado = cursos.get(codigoBuscado);
        if (cursoEncontrado != null) {
            System.out.println("Curso encontrado con código '" + codigoBuscado + "':");
            System.out.println("  " + cursoEncontrado);
        } else {
            System.out.println("No se encontró un curso con código '" + codigoBuscado + "'");
        }
        System.out.println();

        // Recorrer el map con entrySet() e imprimir las entradas
        System.out.println("=== RECORRIENDO EL MAP CON ENTRYSET() ===\n");
        System.out.println("Total de cursos en el HashMap: " + cursos.size());
        System.out.println();
        System.out.println("Cursos almacenados:");
        for (Map.Entry<String, Curso> entrada : cursos.entrySet()) {
            String codigo = entrada.getKey();
            Curso curso = entrada.getValue();
            System.out.println("Código: " + codigo + " -> " + curso);
        }
        System.out.println();

        // Demostrar otras formas de recorrer el HashMap
        System.out.println("=== OTRAS FORMAS DE RECORRER EL HASHMAP ===\n");

        // Recorrer solo las claves
        System.out.println("Recorriendo solo las claves (keySet()):");
        for (String codigo : cursos.keySet()) {
            System.out.println("  Código: " + codigo);
        }
        System.out.println();

        // Recorrer solo los valores
        System.out.println("Recorriendo solo los valores (values()):");
        for (Curso curso : cursos.values()) {
            System.out.println("  " + curso);
        }
        System.out.println();

        // Verificar si existe una clave
        System.out.println("=== VERIFICACIÓN DE EXISTENCIA ===\n");
        String codigoVerificar = "SO1";
        if (cursos.containsKey(codigoVerificar)) {
            System.out.println("El código '" + codigoVerificar + "' existe en el HashMap");
            System.out.println("Curso asociado: " + cursos.get(codigoVerificar));
        } else {
            System.out.println("El código '" + codigoVerificar + "' NO existe en el HashMap");
        }
        System.out.println();

        // Actualizar un curso existente
        System.out.println("=== ACTUALIZANDO UN CURSO ===\n");
        String codigoActualizar = "PROG3";
        System.out.println("Actualizando curso con código '" + codigoActualizar + "'");
        cursos.put(codigoActualizar, new Curso("Programación III - Avanzada", "Prof. Carlos Ruiz"));
        System.out.println("Curso actualizado: " + cursos.get(codigoActualizar));
        System.out.println();

        // Mostrar todos los cursos después de la actualización
        System.out.println("=== CURSOS DESPUÉS DE LA ACTUALIZACIÓN ===\n");
        for (Map.Entry<String, Curso> entrada : cursos.entrySet()) {
            System.out.println("Código: " + entrada.getKey() + " -> " + entrada.getValue());
        }
    }
}

