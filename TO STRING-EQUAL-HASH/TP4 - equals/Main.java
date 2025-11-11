import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal que demuestra el uso de equals() con colecciones
 * Muestra cómo evitar duplicados usando contains()
 */
public class Main {
    public static void main(String[] args) {
        // Crear lista de productos
        List<Producto> productos = new ArrayList<>();

        // Crear algunos productos
        Producto producto1 = new Producto("P001", "Laptop", 1500.00);
        Producto producto2 = new Producto("P002", "Mouse", 25.50);
        Producto producto3 = new Producto("P001", "Laptop Gaming", 2000.00); // Mismo código que producto1
        Producto producto4 = new Producto("P003", "Teclado", 75.00);
        Producto producto5 = new Producto("P002", "Mouse Inalámbrico", 35.00); // Mismo código que producto2

        System.out.println("=== DEMOSTRACIÓN DE EQUALS() ===\n");

        // Comparar productos usando equals()
        System.out.println("Comparación de productos:");
        System.out.println("producto1.equals(producto3): " + producto1.equals(producto3) + 
                         " (mismo código: P001)");
        System.out.println("producto2.equals(producto5): " + producto2.equals(producto5) + 
                         " (mismo código: P002)");
        System.out.println("producto1.equals(producto2): " + producto1.equals(producto2) + 
                         " (códigos diferentes)");
        System.out.println("producto1.equals(producto1): " + producto1.equals(producto1) + 
                         " (reflexividad)");
        System.out.println();

        // Comparación por referencia (==)
        System.out.println("Comparación por referencia (==):");
        System.out.println("producto1 == producto3: " + (producto1 == producto3) + 
                         " (diferentes objetos en memoria)");
        System.out.println();

        // Agregar productos a la lista evitando duplicados
        System.out.println("=== AGREGANDO PRODUCTOS A LA LISTA ===\n");

        System.out.println("Agregando producto1 (P001, Laptop):");
        if (!productos.contains(producto1)) {
            productos.add(producto1);
            System.out.println("✓ Producto agregado");
        } else {
            System.out.println("✗ Producto duplicado, no agregado");
        }
        System.out.println("Lista actual: " + productos);
        System.out.println();

        System.out.println("Agregando producto2 (P002, Mouse):");
        if (!productos.contains(producto2)) {
            productos.add(producto2);
            System.out.println("✓ Producto agregado");
        } else {
            System.out.println("✗ Producto duplicado, no agregado");
        }
        System.out.println("Lista actual: " + productos);
        System.out.println();

        System.out.println("Agregando producto3 (P001, Laptop Gaming):");
        System.out.println("   (tiene el mismo código que producto1)");
        if (!productos.contains(producto3)) {
            productos.add(producto3);
            System.out.println("✓ Producto agregado");
        } else {
            System.out.println("✗ Producto duplicado, no agregado (detectado por contains() usando equals())");
        }
        System.out.println("Lista actual: " + productos);
        System.out.println();

        System.out.println("Agregando producto4 (P003, Teclado):");
        if (!productos.contains(producto4)) {
            productos.add(producto4);
            System.out.println("✓ Producto agregado");
        } else {
            System.out.println("✗ Producto duplicado, no agregado");
        }
        System.out.println("Lista actual: " + productos);
        System.out.println();

        System.out.println("Agregando producto5 (P002, Mouse Inalámbrico):");
        System.out.println("   (tiene el mismo código que producto2)");
        if (!productos.contains(producto5)) {
            productos.add(producto5);
            System.out.println("✓ Producto agregado");
        } else {
            System.out.println("✗ Producto duplicado, no agregado (detectado por contains() usando equals())");
        }
        System.out.println("Lista actual: " + productos);
        System.out.println();

        // Demostración del contrato de igualdad
        System.out.println("=== DEMOSTRACIÓN DEL CONTRATO DE IGUALDAD ===\n");

        Producto p1 = new Producto("P100", "Producto A", 100.0);
        Producto p2 = new Producto("P100", "Producto B", 200.0);
        Producto p3 = new Producto("P100", "Producto C", 300.0);

        // Reflexividad: un objeto es igual a sí mismo
        System.out.println("1. Reflexividad:");
        System.out.println("   p1.equals(p1): " + p1.equals(p1) + " (debe ser true)");

        // Simetría: si p1.equals(p2), entonces p2.equals(p1)
        System.out.println("\n2. Simetría:");
        System.out.println("   p1.equals(p2): " + p1.equals(p2));
        System.out.println("   p2.equals(p1): " + p2.equals(p1));
        System.out.println("   Son iguales: " + (p1.equals(p2) == p2.equals(p1)) + " (debe ser true)");

        // Transitividad: si p1.equals(p2) y p2.equals(p3), entonces p1.equals(p3)
        System.out.println("\n3. Transitividad:");
        System.out.println("   p1.equals(p2): " + p1.equals(p2));
        System.out.println("   p2.equals(p3): " + p2.equals(p3));
        System.out.println("   p1.equals(p3): " + p1.equals(p3));
        System.out.println("   Transitivo: " + (p1.equals(p2) && p2.equals(p3) && p1.equals(p3)) + " (debe ser true)");

        // No nulo: ningún objeto es igual a null
        System.out.println("\n4. No nulo:");
        System.out.println("   p1.equals(null): " + p1.equals(null) + " (debe ser false)");

        System.out.println("\n=== DEMOSTRACIÓN DE HASHCODE() ===\n");
        System.out.println("Productos con el mismo código deben tener el mismo hashCode:");
        System.out.println("producto1.hashCode(): " + producto1.hashCode());
        System.out.println("producto3.hashCode(): " + producto3.hashCode());
        System.out.println("¿Mismo hashCode?: " + (producto1.hashCode() == producto3.hashCode()) + " (debe ser true)");
    }
}

