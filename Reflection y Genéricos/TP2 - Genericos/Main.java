import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal que demuestra el uso de Genéricos en Java
 * Muestra cómo crear y usar una clase genérica Caja<T>
 * Compara el uso de genéricos con colecciones sin genéricos
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== TRABAJO PRACTICO - GENERICOS ===\n");

        // ========== USO DE CLASE GENERICA CAJA<T> ==========
        System.out.println("=== 1. USO DE CLASE GENERICA CAJA<T> ===\n");

        // Crear una Caja<String>
        System.out.println("--- Creando Caja<String> ---");
        Caja<String> cajaString = new Caja<>("Hola Mundo");
        System.out.println("Caja<String> creada: " + cajaString);
        System.out.println("Contenido: " + cajaString.getContenido());
        System.out.println("Tipo del contenido: " + cajaString.getContenido().getClass().getSimpleName());
        System.out.println();

        // Modificar el contenido de la caja String
        cajaString.setContenido("Java Genericos");
        System.out.println("Contenido modificado: " + cajaString.getContenido());
        System.out.println();

        // Crear una Caja<Integer>
        System.out.println("--- Creando Caja<Integer> ---");
        Caja<Integer> cajaInteger = new Caja<>(42);
        System.out.println("Caja<Integer> creada: " + cajaInteger);
        System.out.println("Contenido: " + cajaInteger.getContenido());
        System.out.println("Tipo del contenido: " + cajaInteger.getContenido().getClass().getSimpleName());
        System.out.println();

        // Operaciones matemáticas con Integer (seguro en tiempo de compilación)
        int valor = cajaInteger.getContenido();
        int resultado = valor * 2;
        System.out.println("Operacion matematica: " + valor + " * 2 = " + resultado);
        System.out.println();

        // Crear más cajas de diferentes tipos
        System.out.println("--- Creando mas cajas de diferentes tipos ---");
        Caja<Double> cajaDouble = new Caja<>(3.14);
        Caja<Boolean> cajaBoolean = new Caja<>(true);
        Caja<Character> cajaChar = new Caja<>('A');

        System.out.println("Caja<Double>: " + cajaDouble);
        System.out.println("Caja<Boolean>: " + cajaBoolean);
        System.out.println("Caja<Character>: " + cajaChar);
        System.out.println();

        // ========== VENTAJAS DE LOS GENERICOS ==========
        System.out.println("=== 2. VENTAJAS DE LOS GENERICOS ===\n");

        System.out.println("Ventajas de usar genéricos:");
        System.out.println("1. Seguridad de tipos: El compilador verifica los tipos en tiempo de compilacion");
        System.out.println("2. Reutilizacion de codigo: Una sola clase para multiples tipos");
        System.out.println("3. Legibilidad: El codigo es mas claro sobre que tipo se esta usando");
        System.out.println("4. Eliminacion de casts: No es necesario hacer casting explícito");
        System.out.println("5. Deteccion de errores: Los errores se detectan en tiempo de compilacion");
        System.out.println();

        // Demostración de seguridad de tipos
        System.out.println("--- Demostracion de seguridad de tipos ---");
        System.out.println("Caja<String> permite solo Strings:");
        // cajaString.setContenido(123); // Esto daría error de compilación
        cajaString.setContenido("Nuevo texto"); // Correcto
        System.out.println("  ✓ Correcto: cajaString.setContenido(\"Nuevo texto\")");
        System.out.println("  ✗ Error de compilacion: cajaString.setContenido(123)");
        System.out.println();

        System.out.println("Caja<Integer> permite solo Integers:");
        // cajaInteger.setContenido("Texto"); // Esto daría error de compilación
        cajaInteger.setContenido(100); // Correcto
        System.out.println("  ✓ Correcto: cajaInteger.setContenido(100)");
        System.out.println("  ✗ Error de compilacion: cajaInteger.setContenido(\"Texto\")");
        System.out.println();

        // ========== COMPARACION: CON GENERICOS vs SIN GENERICOS ==========
        System.out.println("=== 3. COMPARACION: CON GENERICOS vs SIN GENERICOS ===\n");

        System.out.println("--- CON GENERICOS (Recomendado) ---");
        List<String> listaConGenericos = new ArrayList<>();
        listaConGenericos.add("Primero");
        listaConGenericos.add("Segundo");
        listaConGenericos.add("Tercero");
        // listaConGenericos.add(123); // Error de compilación

        System.out.println("List<String> listaConGenericos = new ArrayList<>();");
        System.out.println("Lista con genéricos:");
        for (String elemento : listaConGenericos) {
            System.out.println("  - " + elemento);
            // No necesita casting, el compilador sabe que es String
            int longitud = elemento.length(); // Seguro en tiempo de compilación
            System.out.println("    Longitud: " + longitud);
        }
        System.out.println();

        System.out.println("--- SIN GENERICOS (No recomendado, solo para demostracion) ---");
        @SuppressWarnings("rawtypes")
        List listaSinGenericos = new ArrayList();
        listaSinGenericos.add("Primero");
        listaSinGenericos.add("Segundo");
        listaSinGenericos.add(123); // Permite cualquier tipo (peligroso)
        listaSinGenericos.add(true);

        System.out.println("List listaSinGenericos = new ArrayList();");
        System.out.println("Lista sin genéricos:");
        for (Object elemento : listaSinGenericos) {
            System.out.println("  - " + elemento + " (tipo: " + elemento.getClass().getSimpleName() + ")");
            // Necesita casting y puede fallar en tiempo de ejecución
            if (elemento instanceof String) {
                String str = (String) elemento; // Cast necesario
                int longitud = str.length();
                System.out.println("    Longitud: " + longitud);
            } else {
                System.out.println("    No es String, no se puede obtener longitud");
            }
        }
        System.out.println();

        // ========== PROBLEMAS CON COLECCIONES SIN GENERICOS ==========
        System.out.println("=== 4. PROBLEMAS CON COLECCIONES SIN GENERICOS ===\n");

        System.out.println("Problemas al no usar genéricos:");
        System.out.println("1. Perdida de seguridad de tipos: Se pueden agregar tipos incorrectos");
        System.out.println("2. Necesidad de casting: Se debe hacer casting explícito");
        System.out.println("3. Errores en tiempo de ejecucion: ClassCastException puede ocurrir");
        System.out.println("4. Codigo menos legible: No está claro qué tipo se espera");
        System.out.println("5. Sin ayuda del IDE: El IDE no puede ayudar con autocompletado");
        System.out.println();

        // Ejemplo de error en tiempo de ejecución (sin genéricos)
        System.out.println("--- Ejemplo de error en tiempo de ejecucion ---");
        try {
            @SuppressWarnings("rawtypes")
            List listaPeligrosa = new ArrayList();
            listaPeligrosa.add("Texto");
            listaPeligrosa.add(123); // Agregando un Integer a una lista que debería ser de Strings
            
            // Intentar usar como String (fallará en tiempo de ejecución)
            String primerElemento = (String) listaPeligrosa.get(0); // OK
            System.out.println("Primer elemento (String): " + primerElemento);
            
            String segundoElemento = (String) listaPeligrosa.get(1); // ClassCastException!
            System.out.println("Segundo elemento (String): " + segundoElemento);
        } catch (ClassCastException e) {
            System.out.println("  ✗ Error: ClassCastException - " + e.getMessage());
            System.out.println("  Este error NO ocurriria con genéricos (se detectaria en compilacion)");
        }
        System.out.println();

        // ========== USO DE CAJA CON DIFERENTES TIPOS ==========
        System.out.println("=== 5. USO DE CAJA CON DIFERENTES TIPOS ===\n");

        // Crear una lista de cajas de diferentes tipos
        List<Caja<?>> cajas = new ArrayList<>();
        cajas.add(new Caja<>("Texto"));
        cajas.add(new Caja<>(100));
        cajas.add(new Caja<>(3.14));
        cajas.add(new Caja<>(true));

        System.out.println("Lista de cajas de diferentes tipos:");
        for (Caja<?> caja : cajas) {
            System.out.println("  - " + caja);
        }
        System.out.println();

        // ========== METODOS GENERICOS ==========
        System.out.println("=== 6. METODOS GENERICOS ===\n");

        // Método genérico para intercambiar el contenido de dos cajas
        System.out.println("Intercambiando contenido de cajas:");
        Caja<String> caja1 = new Caja<>("Primero");
        Caja<String> caja2 = new Caja<>("Segundo");
        
        System.out.println("Antes del intercambio:");
        System.out.println("  Caja1: " + caja1.getContenido());
        System.out.println("  Caja2: " + caja2.getContenido());
        
        intercambiar(caja1, caja2);
        
        System.out.println("Después del intercambio:");
        System.out.println("  Caja1: " + caja1.getContenido());
        System.out.println("  Caja2: " + caja2.getContenido());
        System.out.println();

        // ========== RESUMEN ==========
        System.out.println("=== 7. RESUMEN ===\n");
        System.out.println("Los genéricos en Java permiten:");
        System.out.println("  ✓ Crear clases y métodos parametrizados");
        System.out.println("  ✓ Mantener seguridad de tipos en tiempo de compilacion");
        System.out.println("  ✓ Reutilizar codigo para diferentes tipos");
        System.out.println("  ✓ Mejorar la legibilidad del codigo");
        System.out.println("  ✓ Eliminar la necesidad de casting");
        System.out.println("  ✓ Detectar errores en tiempo de compilacion");
        System.out.println();
        System.out.println("Uso recomendado:");
        System.out.println("  ✓ Siempre usar genéricos en colecciones");
        System.out.println("  ✓ Crear clases genéricas cuando sea apropiado");
        System.out.println("  ✓ Evitar colecciones sin genéricos (raw types)");
    }

    /**
     * Método genérico para intercambiar el contenido de dos cajas del mismo tipo
     * @param <T> El tipo de contenido de las cajas
     * @param caja1 Primera caja
     * @param caja2 Segunda caja
     */
    public static <T> void intercambiar(Caja<T> caja1, Caja<T> caja2) {
        T temp = caja1.getContenido();
        caja1.setContenido(caja2.getContenido());
        caja2.setContenido(temp);
    }
}

