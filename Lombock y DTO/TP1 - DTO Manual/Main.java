import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal que demuestra el uso de DTOs (Data Transfer Objects)
 * Muestra como crear objetos Producto y ProductoDTO, cargarlos y guardarlos en una lista
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== TRABAJO PRACTICO - DTO MANUAL ===\n");

        // Crear varios objetos Producto (con todos los atributos incluyendo autor)
        System.out.println("=== CREANDO OBJETOS PRODUCTO ===\n");
        
        Producto producto1 = new Producto("P001", "Java Programming", 45.99, "John Doe");
        Producto producto2 = new Producto("P002", "Spring Framework", 55.50, "Jane Smith");
        Producto producto3 = new Producto("P003", "Hibernate Guide", 42.75, "Bob Johnson");
        Producto producto4 = new Producto("P004", "Design Patterns", 38.00, "Alice Brown");

        System.out.println("Productos creados:");
        System.out.println("1. " + producto1);
        System.out.println("2. " + producto2);
        System.out.println("3. " + producto3);
        System.out.println("4. " + producto4);
        System.out.println();

        // Crear objetos ProductoDTO y cargarlos usando getters y setters
        System.out.println("=== CREANDO Y CARGANDO OBJETOS PRODUCTODTO ===\n");
        
        // Crear DTOs usando constructor por defecto y setters
        ProductoDTO dto1 = new ProductoDTO();
        dto1.setCodigo(producto1.getCodigo());
        dto1.setNombre(producto1.getNombre());
        dto1.setPrecio(producto1.getPrecio());

        ProductoDTO dto2 = new ProductoDTO();
        dto2.setCodigo(producto2.getCodigo());
        dto2.setNombre(producto2.getNombre());
        dto2.setPrecio(producto2.getPrecio());

        ProductoDTO dto3 = new ProductoDTO();
        dto3.setCodigo(producto3.getCodigo());
        dto3.setNombre(producto3.getNombre());
        dto3.setPrecio(producto3.getPrecio());

        ProductoDTO dto4 = new ProductoDTO();
        dto4.setCodigo(producto4.getCodigo());
        dto4.setNombre(producto4.getNombre());
        dto4.setPrecio(producto4.getPrecio());

        // También se pueden crear usando el constructor con parámetros
        ProductoDTO dto5 = new ProductoDTO("P005", "Microservices", 65.00);

        System.out.println("DTOs creados y cargados:");
        System.out.println("1. " + dto1);
        System.out.println("2. " + dto2);
        System.out.println("3. " + dto3);
        System.out.println("4. " + dto4);
        System.out.println("5. " + dto5);
        System.out.println();

        // Guardar los objetos ProductoDTO en una lista
        System.out.println("=== GUARDANDO DTOs EN UNA LISTA ===\n");
        
        List<ProductoDTO> listaDTOs = new ArrayList<>();
        listaDTOs.add(dto1);
        listaDTOs.add(dto2);
        listaDTOs.add(dto3);
        listaDTOs.add(dto4);
        listaDTOs.add(dto5);

        System.out.println("Total de DTOs en la lista: " + listaDTOs.size());
        System.out.println();

        // Mostrar la lista en consola
        System.out.println("=== MOSTRANDO LA LISTA EN CONSOLA ===\n");
        System.out.println("Lista de ProductoDTO:");
        for (ProductoDTO dto : listaDTOs) {
            System.out.println("  - " + dto);
        }
        System.out.println();

        // Demostrar la diferencia entre Producto y ProductoDTO
        System.out.println("=== DIFERENCIA ENTRE PRODUCTO Y PRODUCTODTO ===\n");
        System.out.println("Producto (con autor):");
        System.out.println("  " + producto1);
        System.out.println();
        System.out.println("ProductoDTO (sin autor):");
        System.out.println("  " + dto1);
        System.out.println();
        System.out.println("Observacion: El DTO solo contiene los datos necesarios");
        System.out.println("para la transferencia entre capas (sin informacion sensible o innecesaria).");
        System.out.println();

        // Demostrar conversion de Producto a ProductoDTO
        System.out.println("=== CONVERSION DE PRODUCTO A PRODUCTODTO ===\n");
        System.out.println("Metodo de conversion usando getters y setters:");
        System.out.println("  Producto -> ProductoDTO (solo codigo, nombre, precio)");
        System.out.println("  Se omite el campo 'autor' en el DTO");
        System.out.println();

        // Ejemplo de uso practico: transferir datos entre capas
        System.out.println("=== CASO DE USO PRACTICO ===\n");
        System.out.println("Escenario: Transferir datos desde la capa de dominio a la capa de presentacion");
        System.out.println("1. La capa de dominio tiene objetos Producto completos (con autor)");
        System.out.println("2. Se crean objetos ProductoDTO solo con los datos necesarios");
        System.out.println("3. Los DTOs se envian a la capa de presentacion (sin informacion sensible)");
        System.out.println("4. La lista de DTOs se puede serializar y enviar por red si es necesario");
    }
}

