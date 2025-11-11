import java.util.HashSet;
import java.util.Set;

/**
 * Clase principal que demuestra el uso de HashSet con equals() y hashCode()
 * Muestra cómo HashSet garantiza la unicidad de elementos basándose en equals() y hashCode()
 */
public class Main {
    public static void main(String[] args) {
        // Crear un HashSet para almacenar productos
        Set<Producto> productos = new HashSet<>();

        System.out.println("=== AGREGANDO PRODUCTOS AL HASHSET ===\n");

        // Crear y agregar productos
        Producto producto1 = new Producto("P001", "Laptop");
        Producto producto2 = new Producto("P002", "Mouse");
        Producto producto3 = new Producto("P003", "Teclado");
        Producto producto4 = new Producto("P001", "Laptop Gaming"); // Mismo código que producto1
        Producto producto5 = new Producto("P004", "Monitor");
        Producto producto6 = new Producto("P002", "Mouse Inalámbrico"); // Mismo código que producto2

        System.out.println("Agregando producto1 (P001, Laptop):");
        productos.add(producto1);
        System.out.println("✓ Agregado. Tamaño del set: " + productos.size());
        System.out.println();

        System.out.println("Agregando producto2 (P002, Mouse):");
        productos.add(producto2);
        System.out.println("✓ Agregado. Tamaño del set: " + productos.size());
        System.out.println();

        System.out.println("Agregando producto3 (P003, Teclado):");
        productos.add(producto3);
        System.out.println("✓ Agregado. Tamaño del set: " + productos.size());
        System.out.println();

        System.out.println("Agregando producto4 (P001, Laptop Gaming):");
        System.out.println("   (tiene el mismo código que producto1)");
        boolean agregado4 = productos.add(producto4);
        if (agregado4) {
            System.out.println("✓ Agregado. Tamaño del set: " + productos.size());
        } else {
            System.out.println("✗ NO agregado (duplicado detectado por equals() y hashCode()). Tamaño del set: " + productos.size());
        }
        System.out.println();

        System.out.println("Agregando producto5 (P004, Monitor):");
        productos.add(producto5);
        System.out.println("✓ Agregado. Tamaño del set: " + productos.size());
        System.out.println();

        System.out.println("Agregando producto6 (P002, Mouse Inalámbrico):");
        System.out.println("   (tiene el mismo código que producto2)");
        boolean agregado6 = productos.add(producto6);
        if (agregado6) {
            System.out.println("✓ Agregado. Tamaño del set: " + productos.size());
        } else {
            System.out.println("✗ NO agregado (duplicado detectado por equals() y hashCode()). Tamaño del set: " + productos.size());
        }
        System.out.println();

        // Recorrer el set e imprimir los productos
        System.out.println("=== RECORRIENDO EL HASHSET ===\n");
        System.out.println("Total de productos únicos en el set: " + productos.size());
        System.out.println();
        System.out.println("Productos en el HashSet:");
        for (Producto producto : productos) {
            System.out.println(producto);
        }
        System.out.println();

        // Demostrar que equals() y hashCode() funcionan correctamente
        System.out.println("=== DEMOSTRACIÓN DE EQUALS() Y HASHCODE() ===\n");
        
        System.out.println("Comparación de productos:");
        System.out.println("producto1.equals(producto4): " + producto1.equals(producto4) + 
                         " (mismo código: P001)");
        System.out.println("producto2.equals(producto6): " + producto2.equals(producto6) + 
                         " (mismo código: P002)");
        System.out.println("producto1.equals(producto2): " + producto1.equals(producto2) + 
                         " (códigos diferentes)");
        System.out.println();

        System.out.println("HashCode de productos:");
        System.out.println("producto1.hashCode(): " + producto1.hashCode());
        System.out.println("producto4.hashCode(): " + producto4.hashCode());
        System.out.println("¿Mismo hashCode?: " + (producto1.hashCode() == producto4.hashCode()) + 
                         " (debe ser true para productos iguales)");
        System.out.println();

        // Verificar si un producto está en el set
        System.out.println("=== VERIFICACIÓN CON CONTAINS() ===\n");
        Producto productoBuscar = new Producto("P001", "Cualquier descripción");
        System.out.println("Buscando producto con código P001:");
        System.out.println("productos.contains(productoBuscar): " + productos.contains(productoBuscar));
        System.out.println("   (aunque la descripción sea diferente, se encuentra por el código)");
    }
}

