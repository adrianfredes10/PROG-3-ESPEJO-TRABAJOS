import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal que demuestra el uso del patrón Builder de Lombok
 * Muestra cómo crear instancias de Usuario utilizando el Builder pattern
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== TRABAJO PRACTICO - LOMBOK BUILDER ===\n");

        // Crear instancias de Usuario utilizando el patrón Builder
        System.out.println("=== CREANDO USUARIOS CON BUILDER PATTERN ===\n");

        // Usuario 1: Creación completa con todos los atributos
        Usuario usuario1 = Usuario.builder()
                .id(1L)
                .nombre("Juan Perez")
                .email("juan.perez@example.com")
                .build();

        System.out.println("Usuario 1 (creado con Builder - todos los atributos):");
        System.out.println("  " + usuario1);
        System.out.println();

        // Usuario 2: Creación con algunos atributos (flexibilidad del Builder)
        Usuario usuario2 = Usuario.builder()
                .nombre("Maria Gonzalez")
                .email("maria.gonzalez@example.com")
                .build();

        System.out.println("Usuario 2 (creado con Builder - sin id):");
        System.out.println("  " + usuario2);
        System.out.println();

        // Usuario 3: Creación paso a paso
        Usuario.UsuarioBuilder builder = Usuario.builder();
        builder.id(3L);
        builder.nombre("Pedro Rodriguez");
        builder.email("pedro.rodriguez@example.com");
        Usuario usuario3 = builder.build();

        System.out.println("Usuario 3 (creado con Builder paso a paso):");
        System.out.println("  " + usuario3);
        System.out.println();

        // Usuario 4: Creación con método fluido (method chaining)
        Usuario usuario4 = Usuario.builder()
                .id(4L)
                .nombre("Ana Martinez")
                .email("ana.martinez@example.com")
                .build();

        System.out.println("Usuario 4 (creado con Builder - method chaining):");
        System.out.println("  " + usuario4);
        System.out.println();

        // Demostrar el uso de getters (generados por @Data)
        System.out.println("=== USANDO GETTERS GENERADOS POR @Data ===\n");
        System.out.println("Usuario 1 - ID: " + usuario1.getId());
        System.out.println("Usuario 1 - Nombre: " + usuario1.getNombre());
        System.out.println("Usuario 1 - Email: " + usuario1.getEmail());
        System.out.println();

        // Demostrar el uso de setters (generados por @Data)
        System.out.println("=== USANDO SETTERS GENERADOS POR @Data ===\n");
        usuario2.setId(2L);
        System.out.println("Usuario 2 después de setear ID:");
        System.out.println("  " + usuario2);
        System.out.println();

        // Crear una lista de usuarios
        System.out.println("=== CREANDO LISTA DE USUARIOS ===\n");
        List<Usuario> usuarios = new ArrayList<>();
        usuarios.add(usuario1);
        usuarios.add(usuario2);
        usuarios.add(usuario3);
        usuarios.add(usuario4);

        // Agregar más usuarios usando Builder directamente en la lista
        usuarios.add(Usuario.builder()
                .id(5L)
                .nombre("Luis Fernandez")
                .email("luis.fernandez@example.com")
                .build());

        usuarios.add(Usuario.builder()
                .id(6L)
                .nombre("Sofia Lopez")
                .email("sofia.lopez@example.com")
                .build());

        System.out.println("Total de usuarios: " + usuarios.size());
        System.out.println();

        // Imprimir todos los usuarios
        System.out.println("=== IMPRIMIENDO TODOS LOS USUARIOS ===\n");
        for (int i = 0; i < usuarios.size(); i++) {
            System.out.println((i + 1) + ". " + usuarios.get(i));
        }
        System.out.println();

        // Demostrar equals() y hashCode() generados por @Data
        System.out.println("=== DEMOSTRANDO equals() Y hashCode() GENERADOS ===\n");
        Usuario usuario5 = Usuario.builder()
                .id(1L)
                .nombre("Juan Perez")
                .email("juan.perez@example.com")
                .build();

        System.out.println("Usuario 1: " + usuario1);
        System.out.println("Usuario 5: " + usuario5);
        System.out.println("¿Son iguales? " + usuario1.equals(usuario5));
        System.out.println("HashCode Usuario 1: " + usuario1.hashCode());
        System.out.println("HashCode Usuario 5: " + usuario5.hashCode());
        System.out.println();

        // Demostrar la flexibilidad del Builder
        System.out.println("=== FLEXIBILIDAD DEL BUILDER PATTERN ===\n");
        System.out.println("Ventajas del Builder pattern:");
        System.out.println("1. Código más legible y fluido");
        System.out.println("2. Permite crear objetos con solo los atributos necesarios");
        System.out.println("3. Los parámetros son nombrados (más claro que constructor posicional)");
        System.out.println("4. Permite modificar el orden de los parámetros");
        System.out.println("5. Facilita la creación de objetos inmutables (opcional)");
    }
}

