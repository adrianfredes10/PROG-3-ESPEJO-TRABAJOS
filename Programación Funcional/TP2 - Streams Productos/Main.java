import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Clase principal que demuestra el uso de Streams con Productos
 * Muestra operaciones complejas: filtrado, ordenamiento, agrupación, unión de strings
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== TRABAJO PRACTICO - PROGRAMACION FUNCIONAL (STREAMS PRODUCTOS) ===\n");

        // Crear lista de productos
        List<Producto> productos = new ArrayList<>();
        productos.add(new Producto("Laptop", "Electronica", 1200.00, 15));
        productos.add(new Producto("Mouse", "Electronica", 25.50, 50));
        productos.add(new Producto("Teclado", "Electronica", 85.00, 30));
        productos.add(new Producto("Monitor", "Electronica", 350.00, 20));
        productos.add(new Producto("Camisa", "Ropa", 45.00, 100));
        productos.add(new Producto("Pantalon", "Ropa", 80.00, 75));
        productos.add(new Producto("Zapatos", "Ropa", 120.00, 40));
        productos.add(new Producto("Libro", "Libros", 30.00, 200));
        productos.add(new Producto("Novela", "Libros", 25.00, 150));
        productos.add(new Producto("Tablet", "Electronica", 450.00, 25));
        productos.add(new Producto("Auriculares", "Electronica", 150.00, 60));
        productos.add(new Producto("Chaqueta", "Ropa", 180.00, 35));

        System.out.println("=== LISTA DE PRODUCTOS ===\n");
        productos.forEach(producto -> System.out.println("  " + producto));
        System.out.println();

        // ========== 1. LISTAR PRODUCTOS CON PRECIO MAYOR A 100, ORDENADOS POR PRECIO DESCENDENTE ==========
        System.out.println("=== 1. PRODUCTOS CON PRECIO MAYOR A 100, ORDENADOS POR PRECIO DESCENDENTE ===\n");

        List<Producto> productosCaros = productos.stream()
                .filter(producto -> producto.getPrecio() > 100)  // Operación intermedia: filtrar por precio
                .sorted(Comparator.comparing(Producto::getPrecio).reversed())  // Operación intermedia: ordenar descendente
                .collect(Collectors.toList());  // Operación terminal: recolectar

        System.out.println("Productos con precio mayor a 100, ordenados por precio descendente:");
        productosCaros.forEach(producto -> {
            System.out.println("  - " + producto.getNombre() + " - Precio: $" + 
                             String.format("%.2f", producto.getPrecio()) + 
                             " - Categoria: " + producto.getCategoria());
        });
        System.out.println("Total de productos: " + productosCaros.size());
        System.out.println();

        // Explicación del pipeline
        System.out.println("Pipeline de Streams:");
        System.out.println("  productos.stream()                                    // Crear stream");
        System.out.println("  .filter(producto -> producto.getPrecio() > 100)       // Filtrar por precio > 100");
        System.out.println("  .sorted(Comparator.comparing(Producto::getPrecio).reversed())  // Ordenar descendente");
        System.out.println("  .collect(Collectors.toList())                         // Recolectar en lista");
        System.out.println();

        // ========== 2. AGRUPAR PRODUCTOS POR CATEGORÍA Y CALCULAR EL STOCK TOTAL ==========
        System.out.println("=== 2. AGRUPAR PRODUCTOS POR CATEGORIA Y CALCULAR STOCK TOTAL ===\n");

        // Agrupar productos por categoría
        Map<String, List<Producto>> productosPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(Producto::getCategoria));  // Operación terminal: agrupar

        System.out.println("Productos agrupados por categoria:");
        productosPorCategoria.forEach((categoria, listaProductos) -> {
            System.out.println("  Categoria: " + categoria);
            System.out.println("    Productos: " + listaProductos.size());
            listaProductos.forEach(producto -> {
                System.out.println("      - " + producto.getNombre() + " (stock: " + producto.getStock() + ")");
            });
        });
        System.out.println();

        // Calcular stock total por categoría
        Map<String, Integer> stockPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,  // Agrupar por categoría
                        Collectors.summingInt(Producto::getStock)  // Sumar el stock
                ));

        System.out.println("Stock total por categoria:");
        stockPorCategoria.forEach((categoria, stockTotal) -> {
            System.out.println("  " + categoria + ": " + stockTotal + " unidades");
        });
        System.out.println();

        // Explicación
        System.out.println("Pipeline para agrupar y calcular stock:");
        System.out.println("  productos.stream()                                    // Crear stream");
        System.out.println("  .collect(Collectors.groupingBy(");
        System.out.println("      Producto::getCategoria,                          // Agrupar por categoría");
        System.out.println("      Collectors.summingInt(Producto::getStock)         // Sumar stock");
        System.out.println("  ))");
        System.out.println();

        // ========== 3. GENERAR STRING SEPARANDO CON ";" CADA PRODUCTO (NOMBRE Y PRECIO) ==========
        System.out.println("=== 3. GENERAR STRING CON NOMBRE Y PRECIO SEPARADOS POR \";\" ===\n");

        String productosString = productos.stream()
                .map(producto -> producto.getNombre() + " - $" + String.format("%.2f", producto.getPrecio()))  // Operación intermedia: mapear a string
                .collect(Collectors.joining("; "));  // Operación terminal: unir con separador

        System.out.println("String generado con productos (nombre y precio):");
        System.out.println("  " + productosString);
        System.out.println();

        // Alternativa: Solo productos caros
        String productosCarosString = productos.stream()
                .filter(producto -> producto.getPrecio() > 100)
                .map(producto -> producto.getNombre() + " ($" + String.format("%.2f", producto.getPrecio()) + ")")
                .collect(Collectors.joining("; "));

        System.out.println("String con solo productos caros (precio > 100):");
        System.out.println("  " + productosCarosString);
        System.out.println();

        // Explicación
        System.out.println("Pipeline para generar string:");
        System.out.println("  productos.stream()                                    // Crear stream");
        System.out.println("  .map(producto -> producto.getNombre() + \" - $\" + precio)  // Mapear a string");
        System.out.println("  .collect(Collectors.joining(\"; \"))                   // Unir con separador");
        System.out.println();

        // ========== 4. CALCULAR EL PRECIO PROMEDIO GENERAL Y POR CATEGORÍA ==========
        System.out.println("=== 4. CALCULAR PRECIO PROMEDIO GENERAL Y POR CATEGORIA ===\n");

        // Precio promedio general
        double precioPromedioGeneral = productos.stream()
                .mapToDouble(Producto::getPrecio)  // Operación intermedia: mapear a double
                .average()  // Operación terminal: calcular promedio
                .orElse(0.0);  // Valor por defecto

        System.out.println("Precio promedio general: $" + String.format("%.2f", precioPromedioGeneral));
        System.out.println();

        // Precio promedio por categoría
        Map<String, Double> precioPromedioPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,  // Agrupar por categoría
                        Collectors.averagingDouble(Producto::getPrecio)  // Calcular promedio
                ));

        System.out.println("Precio promedio por categoria:");
        precioPromedioPorCategoria.forEach((categoria, promedio) -> {
            System.out.println("  " + categoria + ": $" + String.format("%.2f", promedio));
        });
        System.out.println();

        // Explicación
        System.out.println("Pipeline para calcular promedio por categoria:");
        System.out.println("  productos.stream()                                    // Crear stream");
        System.out.println("  .collect(Collectors.groupingBy(");
        System.out.println("      Producto::getCategoria,                          // Agrupar por categoría");
        System.out.println("      Collectors.averagingDouble(Producto::getPrecio)   // Calcular promedio");
        System.out.println("  ))");
        System.out.println();

        // ========== OPERACIONES ADICIONALES ==========
        System.out.println("=== 5. OPERACIONES ADICIONALES ===\n");

        // Producto más caro
        System.out.println("--- Producto mas caro ---");
        Producto productoMasCaro = productos.stream()
                .max(Comparator.comparing(Producto::getPrecio))
                .orElse(null);

        if (productoMasCaro != null) {
            System.out.println("  " + productoMasCaro.getNombre() + " - $" + 
                             String.format("%.2f", productoMasCaro.getPrecio()));
        }
        System.out.println();

        // Producto más barato
        System.out.println("--- Producto mas barato ---");
        Producto productoMasBarato = productos.stream()
                .min(Comparator.comparing(Producto::getPrecio))
                .orElse(null);

        if (productoMasBarato != null) {
            System.out.println("  " + productoMasBarato.getNombre() + " - $" + 
                             String.format("%.2f", productoMasBarato.getPrecio()));
        }
        System.out.println();

        // Valor total del inventario por categoría
        System.out.println("--- Valor total del inventario por categoria ---");
        Map<String, Double> valorInventarioPorCategoria = productos.stream()
                .collect(Collectors.groupingBy(
                        Producto::getCategoria,
                        Collectors.summingDouble(p -> p.getPrecio() * p.getStock())
                ));

        valorInventarioPorCategoria.forEach((categoria, valorTotal) -> {
            System.out.println("  " + categoria + ": $" + String.format("%.2f", valorTotal));
        });
        System.out.println();

        // Productos con stock bajo (menos de 50 unidades)
        System.out.println("--- Productos con stock bajo (< 50 unidades) ---");
        List<Producto> productosStockBajo = productos.stream()
                .filter(producto -> producto.getStock() < 50)
                .sorted(Comparator.comparing(Producto::getStock))
                .collect(Collectors.toList());

        productosStockBajo.forEach(producto -> {
            System.out.println("  - " + producto.getNombre() + " - Stock: " + producto.getStock() + 
                             " - Categoria: " + producto.getCategoria());
        });
        System.out.println();

        // ========== RESUMEN ==========
        System.out.println("=== 6. RESUMEN ===\n");
        System.out.println("Operaciones realizadas con Streams:");
        System.out.println("  ✓ Filtrado: Filtrar productos por precio");
        System.out.println("  ✓ Ordenamiento: Ordenar productos por precio descendente");
        System.out.println("  ✓ Agrupacion: Agrupar productos por categoria");
        System.out.println("  ✓ Agregacion: Calcular stock total, promedios, sumas");
        System.out.println("  ✓ Transformacion: Mapear productos a strings");
        System.out.println("  ✓ Union: Unir strings con separador usando Collectors.joining()");
        System.out.println();
        System.out.println("Ventajas de la programacion funcional:");
        System.out.println("  ✓ Codigo declarativo y legible");
        System.out.println("  ✓ Pipeline claro de operaciones");
        System.out.println("  ✓ Inmutabilidad: No modifica la coleccion original");
        System.out.println("  ✓ Reutilizable: Facil de modificar y extender");
        System.out.println("  ✓ Eficiente: Operaciones lazy y optimizadas");
    }
}

