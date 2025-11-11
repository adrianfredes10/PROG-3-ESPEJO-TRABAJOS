import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal que demuestra el uso de métodos genéricos con colecciones
 * Muestra cómo usar métodos genéricos con List<Integer> y List<String>
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== TRABAJO PRACTICO - GENERICOS METODOS ===\n");

        // ========== CREAR LISTAS DE DIFERENTES TIPOS ==========
        System.out.println("=== 1. CREAR LISTAS DE DIFERENTES TIPOS ===\n");

        // Crear lista de enteros
        List<Integer> listaEnteros = new ArrayList<>();
        listaEnteros.add(10);
        listaEnteros.add(20);
        listaEnteros.add(30);
        listaEnteros.add(40);
        listaEnteros.add(50);

        System.out.println("Lista de enteros creada:");
        System.out.println("  " + listaEnteros);
        System.out.println();

        // Crear lista de cadenas
        List<String> listaCadenas = new ArrayList<>();
        listaCadenas.add("Java");
        listaCadenas.add("Python");
        listaCadenas.add("C++");
        listaCadenas.add("JavaScript");
        listaCadenas.add("Go");

        System.out.println("Lista de cadenas creada:");
        System.out.println("  " + listaCadenas);
        System.out.println();

        // ========== USAR MÉTODO GENÉRICO imprimirLista() ==========
        System.out.println("=== 2. USAR METODO GENERICO imprimirLista() ===\n");

        System.out.println("--- Imprimiendo lista de enteros ---");
        UtilidadesGenericas.imprimirLista(listaEnteros);
        System.out.println();

        System.out.println("--- Imprimiendo lista de cadenas ---");
        UtilidadesGenericas.imprimirLista(listaCadenas);
        System.out.println();

        // ========== USAR MÉTODO GENÉRICO imprimirListaForEach() ==========
        System.out.println("=== 3. USAR METODO GENERICO imprimirListaForEach() ===\n");

        System.out.println("--- Imprimiendo lista de enteros (for-each) ---");
        UtilidadesGenericas.imprimirListaForEach(listaEnteros);
        System.out.println();

        System.out.println("--- Imprimiendo lista de cadenas (for-each) ---");
        UtilidadesGenericas.imprimirListaForEach(listaCadenas);
        System.out.println();

        // ========== USAR OTROS MÉTODOS GENÉRICOS ==========
        System.out.println("=== 4. USAR OTROS METODOS GENERICOS ===\n");

        // Obtener primer elemento
        System.out.println("--- Obtener primer elemento ---");
        Integer primerEntero = UtilidadesGenericas.obtenerPrimero(listaEnteros);
        String primeraCadena = UtilidadesGenericas.obtenerPrimero(listaCadenas);
        System.out.println("Primer entero: " + primerEntero);
        System.out.println("Primera cadena: " + primeraCadena);
        System.out.println();

        // Obtener último elemento
        System.out.println("--- Obtener ultimo elemento ---");
        Integer ultimoEntero = UtilidadesGenericas.obtenerUltimo(listaEnteros);
        String ultimaCadena = UtilidadesGenericas.obtenerUltimo(listaCadenas);
        System.out.println("Ultimo entero: " + ultimoEntero);
        System.out.println("Ultima cadena: " + ultimaCadena);
        System.out.println();

        // Contar elementos
        System.out.println("--- Contar elementos ---");
        int cantidadEnteros = UtilidadesGenericas.contarElementos(listaEnteros);
        int cantidadCadenas = UtilidadesGenericas.contarElementos(listaCadenas);
        System.out.println("Cantidad de enteros: " + cantidadEnteros);
        System.out.println("Cantidad de cadenas: " + cantidadCadenas);
        System.out.println();

        // Buscar elemento
        System.out.println("--- Buscar elemento ---");
        boolean contiene30 = UtilidadesGenericas.contieneElemento(listaEnteros, 30);
        boolean contieneJava = UtilidadesGenericas.contieneElemento(listaCadenas, "Java");
        boolean contiene100 = UtilidadesGenericas.contieneElemento(listaEnteros, 100);
        System.out.println("Lista de enteros contiene 30: " + contiene30);
        System.out.println("Lista de cadenas contiene 'Java': " + contieneJava);
        System.out.println("Lista de enteros contiene 100: " + contiene100);
        System.out.println();

        // Invertir lista
        System.out.println("--- Invertir lista ---");
        List<Integer> listaEnterosInvertida = UtilidadesGenericas.invertirLista(listaEnteros);
        List<String> listaCadenasInvertida = UtilidadesGenericas.invertirLista(listaCadenas);
        System.out.println("Lista de enteros original: " + listaEnteros);
        System.out.println("Lista de enteros invertida: " + listaEnterosInvertida);
        System.out.println("Lista de cadenas original: " + listaCadenas);
        System.out.println("Lista de cadenas invertida: " + listaCadenasInvertida);
        System.out.println();

        // ========== DEMOSTRAR VENTAJAS DE MÉTODOS GENÉRICOS ==========
        System.out.println("=== 5. DEMOSTRAR VENTAJAS DE METODOS GENERICOS ===\n");

        System.out.println("Ventajas de usar métodos genéricos:");
        System.out.println("1. Reutilizacion: Un solo metodo para multiples tipos");
        System.out.println("2. Seguridad de tipos: El compilador verifica los tipos");
        System.out.println("3. Sin casting: No es necesario hacer casting explícito");
        System.out.println("4. Legibilidad: El codigo es mas claro y facil de entender");
        System.out.println("5. Mantenibilidad: Menos codigo duplicado");
        System.out.println();

        // Demostración: El mismo método funciona con diferentes tipos
        System.out.println("--- Demostracion: Mismo metodo, diferentes tipos ---");
        System.out.println("UtilidadesGenericas.imprimirLista(listaEnteros) - funciona con Integer");
        System.out.println("UtilidadesGenericas.imprimirLista(listaCadenas) - funciona con String");
        System.out.println("El compilador infiere el tipo automaticamente");
        System.out.println();

        // ========== CREAR MÁS LISTAS DE DIFERENTES TIPOS ==========
        System.out.println("=== 6. CREAR MAS LISTAS DE DIFERENTES TIPOS ===\n");

        // Lista de Double
        List<Double> listaDoubles = new ArrayList<>();
        listaDoubles.add(3.14);
        listaDoubles.add(2.71);
        listaDoubles.add(1.41);

        System.out.println("--- Lista de Double ---");
        UtilidadesGenericas.imprimirLista(listaDoubles);
        System.out.println();

        // Lista de Boolean
        List<Boolean> listaBooleans = new ArrayList<>();
        listaBooleans.add(true);
        listaBooleans.add(false);
        listaBooleans.add(true);

        System.out.println("--- Lista de Boolean ---");
        UtilidadesGenericas.imprimirLista(listaBooleans);
        System.out.println();

        // ========== COMPARACIÓN: CON GENÉRICOS vs SIN GENÉRICOS ==========
        System.out.println("=== 7. COMPARACION: CON GENERICOS vs SIN GENERICOS ===\n");

        System.out.println("--- CON METODOS GENERICOS (Recomendado) ---");
        System.out.println("public static <T> void imprimirLista(List<T> lista) {");
        System.out.println("    // Un solo metodo para todos los tipos");
        System.out.println("}");
        System.out.println();
        System.out.println("Ventajas:");
        System.out.println("  ✓ Un solo metodo para todos los tipos");
        System.out.println("  ✓ Seguridad de tipos en tiempo de compilacion");
        System.out.println("  ✓ Sin necesidad de casting");
        System.out.println("  ✓ Codigo mas limpio y mantenible");
        System.out.println();

        System.out.println("--- SIN METODOS GENERICOS (No recomendado) ---");
        System.out.println("public static void imprimirListaEnteros(List<Integer> lista) {");
        System.out.println("    // Metodo solo para Integer");
        System.out.println("}");
        System.out.println("public static void imprimirListaCadenas(List<String> lista) {");
        System.out.println("    // Metodo solo para String");
        System.out.println("}");
        System.out.println("// Necesitarias un metodo para cada tipo!");
        System.out.println();
        System.out.println("Desventajas:");
        System.out.println("  ✗ Necesitas un metodo para cada tipo");
        System.out.println("  ✗ Codigo duplicado");
        System.out.println("  ✗ Mas dificil de mantener");
        System.out.println("  ✗ Puede perder seguridad de tipos");
        System.out.println();

        // ========== RESUMEN ==========
        System.out.println("=== 8. RESUMEN ===\n");
        System.out.println("Los métodos genéricos permiten:");
        System.out.println("  ✓ Crear metodos que funcionan con diferentes tipos");
        System.out.println("  ✓ Mantener seguridad de tipos en tiempo de compilacion");
        System.out.println("  ✓ Reutilizar codigo sin duplicacion");
        System.out.println("  ✓ Trabajar con colecciones genericas como List<T>");
        System.out.println("  ✓ Mejorar la legibilidad y mantenibilidad del codigo");
        System.out.println();
        System.out.println("Uso recomendado:");
        System.out.println("  ✓ Usar metodos genericos cuando el metodo funciona con multiples tipos");
        System.out.println("  ✓ Usar colecciones genericas como List<T>, Set<T>, Map<K,V>");
        System.out.println("  ✓ Dejar que el compilador infiera el tipo cuando sea posible");
    }
}

