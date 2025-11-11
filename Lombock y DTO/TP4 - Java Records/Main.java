import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal que demuestra el uso de Records de Java
 * Muestra como crear DTOs inmutables y compararlos con POJOs clasicos
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== TRABAJO PRACTICO - JAVA RECORDS ===\n");

        // ========== CREAR OBJETOS PRODUCTO (POJO CLASICO) ==========
        System.out.println("=== CREANDO OBJETOS PRODUCTO (POJO CLASICO) ===\n");

        Producto producto1 = new Producto("P001", "Laptop", "TechCorp", 1500.00);
        Producto producto2 = new Producto("P002", "Mouse", "TechCorp", 25.50);
        Producto producto3 = new Producto("P003", "Teclado", "KeyboardsInc", 75.00);
        Producto producto4 = new Producto("P004", "Monitor", "DisplayTech", 300.00);

        System.out.println("Productos creados (POJO clasico):");
        System.out.println("1. " + producto1);
        System.out.println("2. " + producto2);
        System.out.println("3. " + producto3);
        System.out.println("4. " + producto4);
        System.out.println();

        // ========== CREAR PRODUCTORECORD DIRECTAMENTE ==========
        System.out.println("=== CREANDO PRODUCTORECORD DIRECTAMENTE ===\n");

        ProductoRecord record1 = new ProductoRecord("R001", "Tablet", 450.00);
        ProductoRecord record2 = new ProductoRecord("R002", "Auriculares", 80.00);
        ProductoRecord record3 = new ProductoRecord("R003", "Webcam", 120.00);

        System.out.println("ProductoRecord creados directamente:");
        System.out.println("1. " + record1);
        System.out.println("2. " + record2);
        System.out.println("3. " + record3);
        System.out.println();

        // ========== INSTANCIAR PRODUCTORECORD A PARTIR DE PRODUCTO ==========
        System.out.println("=== INSTANCIANDO PRODUCTORECORD A PARTIR DE PRODUCTO ===\n");

        // Usando el metodo estatico fromProducto()
        ProductoRecord recordFromProduct1 = ProductoRecord.fromProducto(producto1);
        ProductoRecord recordFromProduct2 = ProductoRecord.fromProducto(producto2);
        ProductoRecord recordFromProduct3 = ProductoRecord.fromProducto(producto3);
        ProductoRecord recordFromProduct4 = ProductoRecord.fromProducto(producto4);

        System.out.println("ProductoRecord creados a partir de Producto:");
        System.out.println("Producto 1 -> " + recordFromProduct1);
        System.out.println("Producto 2 -> " + recordFromProduct2);
        System.out.println("Producto 3 -> " + recordFromProduct3);
        System.out.println("Producto 4 -> " + recordFromProduct4);
        System.out.println();

        // Tambien se puede crear directamente usando los getters del Producto
        ProductoRecord recordFromProduct5 = new ProductoRecord(
            producto1.getCodigo(),
            producto1.getNombre(),
            producto1.getPrecio()
        );

        System.out.println("ProductoRecord creado manualmente desde Producto:");
        System.out.println("  " + recordFromProduct5);
        System.out.println();

        // ========== GUARDAR EN LISTAS ==========
        System.out.println("=== GUARDANDO PRODUCTOS EN LISTAS ===\n");

        // Lista de Producto (POJO clasico)
        List<Producto> listaProductos = new ArrayList<>();
        listaProductos.add(producto1);
        listaProductos.add(producto2);
        listaProductos.add(producto3);
        listaProductos.add(producto4);

        // Lista de ProductoRecord (DTO inmutable)
        List<ProductoRecord> listaRecords = new ArrayList<>();
        listaRecords.add(record1);
        listaRecords.add(record2);
        listaRecords.add(record3);
        listaRecords.add(recordFromProduct1);
        listaRecords.add(recordFromProduct2);
        listaRecords.add(recordFromProduct3);
        listaRecords.add(recordFromProduct4);

        System.out.println("Total de Productos (POJO): " + listaProductos.size());
        System.out.println("Total de ProductoRecord (DTO): " + listaRecords.size());
        System.out.println();

        // ========== MOSTRAR PRODUCTOS EN CONSOLA ==========
        System.out.println("=== MOSTRANDO PRODUCTOS EN CONSOLA ===\n");

        System.out.println("--- LISTA DE PRODUCTOS (POJO CLASICO) ---");
        for (int i = 0; i < listaProductos.size(); i++) {
            Producto p = listaProductos.get(i);
            System.out.println((i + 1) + ". " + p);
        }
        System.out.println();

        System.out.println("--- LISTA DE PRODUCTORECORD (DTO INMUTABLE) ---");
        for (int i = 0; i < listaRecords.size(); i++) {
            ProductoRecord r = listaRecords.get(i);
            System.out.println((i + 1) + ". " + r);
        }
        System.out.println();

        // ========== DEMOSTRAR CARACTERISTICAS DE LOS RECORDS ==========
        System.out.println("=== DEMOSTRANDO CARACTERISTICAS DE LOS RECORDS ===\n");

        // 1. Acceso a campos (getters automaticos)
        System.out.println("1. Acceso a campos (getters automaticos):");
        System.out.println("   record1.codigo(): " + record1.codigo());
        System.out.println("   record1.nombre(): " + record1.nombre());
        System.out.println("   record1.precio(): " + record1.precio());
        System.out.println();

        // 2. toString() automatico
        System.out.println("2. toString() automatico:");
        System.out.println("   record1.toString(): " + record1.toString());
        System.out.println();

        // 3. equals() y hashCode() automaticos
        System.out.println("3. equals() y hashCode() automaticos:");
        ProductoRecord record1Copy = new ProductoRecord("R001", "Tablet", 450.00);
        System.out.println("   record1.equals(record1Copy): " + record1.equals(record1Copy));
        System.out.println("   record1.hashCode(): " + record1.hashCode());
        System.out.println("   record1Copy.hashCode(): " + record1Copy.hashCode());
        System.out.println();

        // 4. Inmutabilidad
        System.out.println("4. Inmutabilidad:");
        System.out.println("   Los records son inmutables por defecto");
        System.out.println("   No tienen setters, los campos son final");
        System.out.println("   Para 'modificar', se debe crear un nuevo record:");
        // No se puede hacer: record1.setCodigo("NUEVO"); // Error de compilación
        ProductoRecord recordModificado = new ProductoRecord("R001-MOD", record1.nombre(), record1.precio());
        System.out.println("   Record original: " + record1);
        System.out.println("   Record modificado (nuevo): " + recordModificado);
        System.out.println();

        // 5. Metodos personalizados
        System.out.println("5. Metodos personalizados:");
        System.out.println("   record1.getInformacionCompleta(): " + record1.getInformacionCompleta());
        System.out.println();

        // ========== COMPARACION: POJO vs RECORD ==========
        System.out.println("=== COMPARACION: POJO vs RECORD ===\n");

        System.out.println("POJO (Producto):");
        System.out.println("  - Mutable (tiene setters)");
        System.out.println("  - Mas codigo boilerplate");
        System.out.println("  - Constructor, getters, setters, toString, equals, hashCode manuales");
        System.out.println("  - Ejemplo: " + producto1);
        System.out.println();

        System.out.println("RECORD (ProductoRecord):");
        System.out.println("  - Inmutable (sin setters)");
        System.out.println("  - Menos codigo (solo una linea para declarar)");
        System.out.println("  - Constructor, getters, toString, equals, hashCode automaticos");
        System.out.println("  - Ideal para DTOs y datos de transferencia");
        System.out.println("  - Ejemplo: " + record1);
        System.out.println();

        // ========== VENTAJAS DE LOS RECORDS ==========
        System.out.println("=== VENTAJAS DE LOS RECORDS ===\n");
        System.out.println("1. Codigo mas conciso: Menos lineas de codigo");
        System.out.println("2. Inmutabilidad: Previene errores por mutacion accidental");
        System.out.println("3. Seguridad: Thread-safe por defecto (inmutable)");
        System.out.println("4. Legibilidad: Intencion clara (representar datos)");
        System.out.println("5. Mantenibilidad: Menos codigo significa menos errores");
        System.out.println("6. Performance: Optimizado para datos inmutables");
    }
}

