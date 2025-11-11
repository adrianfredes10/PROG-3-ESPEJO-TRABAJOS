import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal que demuestra el uso de anotaciones básicas de Lombok
 * Muestra cómo instanciar objetos utilizando constructor lleno y constructor vacío
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== TRABAJO PRACTICO - LOMBOK ANOTACIONES BASICAS ===\n");

        // ========== USANDO @Getter, @Setter, @AllArgsConstructor, @NoArgsConstructor ==========
        System.out.println("=== USANDO @Getter, @Setter, @AllArgsConstructor, @NoArgsConstructor ===\n");

        // Instanciar objetos utilizando constructor lleno (AllArgsConstructor)
        System.out.println("1. INSTANCIANDO CON CONSTRUCTOR LLENO (AllArgsConstructor):\n");
        
        Persona persona1 = new Persona("Juan Perez", 25);
        Persona persona2 = new Persona("Maria Gonzalez", 30);
        Persona persona3 = new Persona("Pedro Rodriguez", 28);

        System.out.println("Persona 1 creada con constructor lleno:");
        System.out.println("  " + persona1);
        System.out.println();

        System.out.println("Persona 2 creada con constructor lleno:");
        System.out.println("  " + persona2);
        System.out.println();

        System.out.println("Persona 3 creada con constructor lleno:");
        System.out.println("  " + persona3);
        System.out.println();

        // Instanciar objetos utilizando constructor vacío (NoArgsConstructor) y setters
        System.out.println("2. INSTANCIANDO CON CONSTRUCTOR VACIO (NoArgsConstructor) Y SETTERS:\n");
        
        Persona persona4 = new Persona(); // Constructor vacío
        persona4.setNombre("Ana Martinez");
        persona4.setEdad(22);

        Persona persona5 = new Persona(); // Constructor vacío
        persona5.setNombre("Luis Fernandez");
        persona5.setEdad(35);

        Persona persona6 = new Persona(); // Constructor vacío
        persona6.setNombre("Sofia Lopez");
        persona6.setEdad(27);

        System.out.println("Persona 4 creada con constructor vacío y setters:");
        System.out.println("  " + persona4);
        System.out.println();

        System.out.println("Persona 5 creada con constructor vacío y setters:");
        System.out.println("  " + persona5);
        System.out.println();

        System.out.println("Persona 6 creada con constructor vacío y setters:");
        System.out.println("  " + persona6);
        System.out.println();

        // Mostrar atributos usando getters (generados por @Getter)
        System.out.println("=== MOSTRANDO ATRIBUTOS USANDO GETTERS (generados por @Getter) ===\n");
        
        System.out.println("Persona 1:");
        System.out.println("  Nombre: " + persona1.getNombre());
        System.out.println("  Edad: " + persona1.getEdad());
        System.out.println();

        System.out.println("Persona 4:");
        System.out.println("  Nombre: " + persona4.getNombre());
        System.out.println("  Edad: " + persona4.getEdad());
        System.out.println();

        // Modificar atributos usando setters (generados por @Setter)
        System.out.println("=== MODIFICANDO ATRIBUTOS USANDO SETTERS (generados por @Setter) ===\n");
        
        System.out.println("Persona 1 antes de modificar:");
        System.out.println("  " + persona1);
        
        persona1.setNombre("Juan Carlos Perez");
        persona1.setEdad(26);
        
        System.out.println("Persona 1 después de modificar con setters:");
        System.out.println("  " + persona1);
        System.out.println();

        // Crear lista de personas
        System.out.println("=== CREANDO LISTA DE PERSONAS ===\n");
        
        List<Persona> personas = new ArrayList<>();
        personas.add(persona1);
        personas.add(persona2);
        personas.add(persona3);
        personas.add(persona4);
        personas.add(persona5);
        personas.add(persona6);

        System.out.println("Total de personas en la lista: " + personas.size());
        System.out.println();

        // Mostrar todas las personas
        System.out.println("=== MOSTRANDO TODAS LAS PERSONAS ===\n");
        for (int i = 0; i < personas.size(); i++) {
            Persona p = personas.get(i);
            System.out.println((i + 1) + ". " + p.getNombre() + " - " + p.getEdad() + " años");
        }
        System.out.println();

        // ========== COMPARACIÓN CON @Data ==========
        System.out.println("=== COMPARACION: USANDO @Data (anotacion compuesta) ===\n");
        
        // @Data incluye @Getter, @Setter, @ToString, @EqualsAndHashCode
        PersonaConData personaData1 = new PersonaConData("Carlos Ruiz", 32);
        PersonaConData personaData2 = new PersonaConData(); // Constructor vacío
        personaData2.setNombre("Laura Sanchez");
        personaData2.setEdad(29);

        System.out.println("PersonaConData 1 (con @Data):");
        System.out.println("  " + personaData1);
        System.out.println("  Nombre: " + personaData1.getNombre());
        System.out.println("  Edad: " + personaData1.getEdad());
        System.out.println();

        System.out.println("PersonaConData 2 (con @Data):");
        System.out.println("  " + personaData2);
        System.out.println("  Nombre: " + personaData2.getNombre());
        System.out.println("  Edad: " + personaData2.getEdad());
        System.out.println();

        // Demostrar toString() generado por @Data
        System.out.println("=== DEMOSTRANDO toString() GENERADO POR @Data ===\n");
        System.out.println("PersonaConData 1.toString(): " + personaData1.toString());
        System.out.println("PersonaConData 2.toString(): " + personaData2.toString());
        System.out.println();

        // Resumen de anotaciones
        System.out.println("=== RESUMEN DE ANOTACIONES LOMBOK ===\n");
        System.out.println("@Getter: Genera metodos getter para todos los campos");
        System.out.println("@Setter: Genera metodos setter para todos los campos");
        System.out.println("@AllArgsConstructor: Genera constructor con todos los parametros");
        System.out.println("@NoArgsConstructor: Genera constructor sin parametros");
        System.out.println("@Data: Anotacion compuesta que incluye @Getter, @Setter, @ToString, @EqualsAndHashCode");
        System.out.println();
        System.out.println("Ventajas:");
        System.out.println("- Codigo mas limpio y facil de mantener");
        System.out.println("- Menos codigo boilerplate");
        System.out.println("- Generacion automatica de metodos comunes");
        System.out.println("- Reduccion de errores por codigo repetitivo");
    }
}

