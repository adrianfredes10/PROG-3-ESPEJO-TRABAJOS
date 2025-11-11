import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/**
 * Clase principal que demuestra el uso de Reflection en Java
 * Muestra cómo inspeccionar y manipular clases, atributos, métodos y constructores en tiempo de ejecución
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== TRABAJO PRACTICO - REFLECTION ===\n");

        try {
            // Obtener la clase Persona usando Reflection
            Class<?> clasePersona = Class.forName("Persona");
            System.out.println("Clase obtenida: " + clasePersona.getName());
            System.out.println();

            // ========== 1. OBTENER E IMPRIMIR CONSTRUCTORES ==========
            System.out.println("=== 1. OBTENER E IMPRIMIR CONSTRUCTORES ===\n");
            
            Constructor<?>[] constructores = clasePersona.getDeclaredConstructors();
            System.out.println("Constructores encontrados: " + constructores.length);
            
            for (int i = 0; i < constructores.length; i++) {
                Constructor<?> constructor = constructores[i];
                System.out.println("Constructor " + (i + 1) + ":");
                System.out.println("  Modificadores: " + Modifier.toString(constructor.getModifiers()));
                System.out.println("  Parametros: " + constructor.getParameterCount());
                
                Class<?>[] parametros = constructor.getParameterTypes();
                if (parametros.length > 0) {
                    System.out.print("  Tipos de parametros: ");
                    for (int j = 0; j < parametros.length; j++) {
                        System.out.print(parametros[j].getSimpleName());
                        if (j < parametros.length - 1) {
                            System.out.print(", ");
                        }
                    }
                    System.out.println();
                } else {
                    System.out.println("  Sin parametros (constructor por defecto)");
                }
                System.out.println();
            }

            // ========== 2. INSTANCIAR UN OBJETO USANDO REFLECTION ==========
            System.out.println("=== 2. INSTANCIAR UN OBJETO USANDO REFLECTION ===\n");
            
            // Instanciar usando el constructor por defecto
            Constructor<?> constructorPorDefecto = clasePersona.getDeclaredConstructor();
            Object persona1 = constructorPorDefecto.newInstance();
            System.out.println("Persona 1 creada con constructor por defecto: " + persona1);
            System.out.println();

            // Instanciar usando el constructor con parámetros
            Constructor<?> constructorConParametros = clasePersona.getDeclaredConstructor(String.class, int.class);
            Object persona2 = constructorConParametros.newInstance("Juan Perez", 25);
            System.out.println("Persona 2 creada con constructor con parametros: " + persona2);
            System.out.println();

            // ========== 3. MODIFICAR EL VALOR DE NOMBRE EN TIEMPO DE EJECUCIÓN ==========
            System.out.println("=== 3. MODIFICAR EL VALOR DE NOMBRE EN TIEMPO DE EJECUCION ===\n");
            
            // Obtener el campo 'nombre' (privado)
            Field campoNombre = clasePersona.getDeclaredField("nombre");
            campoNombre.setAccessible(true); // Hacer accesible el campo privado
            
            System.out.println("Valor original de nombre en persona1: " + campoNombre.get(persona1));
            
            // Modificar el valor del campo privado
            campoNombre.set(persona1, "Maria Gonzalez");
            
            System.out.println("Valor modificado de nombre en persona1: " + campoNombre.get(persona1));
            System.out.println("Persona1 después de modificar nombre: " + persona1);
            System.out.println();

            // También modificar la edad (campo privado)
            Field campoEdad = clasePersona.getDeclaredField("edad");
            campoEdad.setAccessible(true);
            campoEdad.set(persona1, 30);
            System.out.println("Persona1 después de modificar edad: " + persona1);
            System.out.println();

            // ========== 4. INVOCAR UN MÉTODO QUE MUESTRE LA INFORMACIÓN ==========
            System.out.println("=== 4. INVOCAR UN METODO QUE MUESTRE LA INFORMACION ===\n");
            
            // Obtener el método mostrarInformacion()
            Method metodoMostrarInfo = clasePersona.getMethod("mostrarInformacion");
            String informacion = (String) metodoMostrarInfo.invoke(persona1);
            System.out.println("Informacion de persona1 (invocado con Reflection): " + informacion);
            System.out.println();

            // Invocar el método en persona2
            String informacion2 = (String) metodoMostrarInfo.invoke(persona2);
            System.out.println("Informacion de persona2 (invocado con Reflection): " + informacion2);
            System.out.println();

            // ========== 5. MODIFICAR EL ENCAPSULAMIENTO DE Saludar() HACIA PRIVATE ==========
            System.out.println("=== 5. MODIFICAR EL ENCAPSULAMIENTO DE Saludar() HACIA PRIVATE ===\n");
            
            // Obtener el método Saludar()
            Method metodoSaludar = clasePersona.getMethod("Saludar");
            
            System.out.println("Estado inicial del metodo Saludar():");
            System.out.println("  Modificadores: " + Modifier.toString(metodoSaludar.getModifiers()));
            System.out.println("  Es publico: " + Modifier.isPublic(metodoSaludar.getModifiers()));
            System.out.println("  Es privado: " + Modifier.isPrivate(metodoSaludar.getModifiers()));
            System.out.println();

            // Invocar el método antes de modificarlo
            String saludo = (String) metodoSaludar.invoke(persona1);
            System.out.println("Saludo invocado antes de modificar: " + saludo);
            System.out.println();

            // Modificar los modificadores del método usando Reflection
            // Nota: En Java, los modificadores de métodos no se pueden cambiar directamente en tiempo de ejecución
            // Sin embargo, podemos obtener el Field del método y modificar su accesibilidad
            // Para métodos, usamos setAccessible() para permitir acceso incluso si es privado
            
            // Obtener el método Saludar() como accesible (incluso si fuera privado)
            metodoSaludar.setAccessible(true);
            
            System.out.println("Después de setAccessible(true):");
            System.out.println("  Modificadores: " + Modifier.toString(metodoSaludar.getModifiers()));
            System.out.println("  Accesible: true (podemos invocarlo incluso si fuera privado)");
            System.out.println();

            // Demostración: Intentar acceder a un método privado
            Method metodoPrivado = clasePersona.getDeclaredMethod("metodoPrivado");
            metodoPrivado.setAccessible(true);
            String resultadoPrivado = (String) metodoPrivado.invoke(persona1);
            System.out.println("Metodo privado invocado usando Reflection: " + resultadoPrivado);
            System.out.println();

            // ========== INFORMACIÓN ADICIONAL SOBRE LA CLASE ==========
            System.out.println("=== INFORMACION ADICIONAL SOBRE LA CLASE ===\n");
            
            System.out.println("Campos de la clase:");
            Field[] campos = clasePersona.getDeclaredFields();
            for (Field campo : campos) {
                System.out.println("  - " + Modifier.toString(campo.getModifiers()) + " " + 
                                 campo.getType().getSimpleName() + " " + campo.getName());
            }
            System.out.println();

            System.out.println("Metodos de la clase:");
            Method[] metodos = clasePersona.getDeclaredMethods();
            for (Method metodo : metodos) {
                System.out.println("  - " + Modifier.toString(metodo.getModifiers()) + " " + 
                                 metodo.getReturnType().getSimpleName() + " " + metodo.getName() + "()");
            }
            System.out.println();

            // ========== ADVERTENCIAS Y RIESGOS ==========
            System.out.println("=== ADVERTENCIAS Y RIESGOS DE REFLECTION ===\n");
            System.out.println("1. Perdida de seguridad de tipos: No hay verificacion en tiempo de compilacion");
            System.out.println("2. Menor rendimiento: Reflection es mas lento que acceso directo");
            System.out.println("3. Violacion de encapsulamiento: Permite acceder a miembros privados");
            System.out.println("4. Seguridad: Puede ser un riesgo de seguridad si se usa incorrectamente");
            System.out.println("5. Mantenibilidad: El codigo que usa Reflection es mas dificil de mantener");
            System.out.println();

            // ========== CASOS DE USO DE REFLECTION ==========
            System.out.println("=== CASOS DE USO DE REFLECTION ===\n");
            System.out.println("1. Frameworks: Spring, Hibernate, JPA usan Reflection");
            System.out.println("2. Serializacion: JSON, XML serializers usan Reflection");
            System.out.println("3. Testing: Frameworks de testing usan Reflection para acceder a miembros privados");
            System.out.println("4. Herramientas: IDEs usan Reflection para autocompletado e inspeccion");
            System.out.println("5. Plugins: Sistemas de plugins cargan clases dinamicamente");

        } catch (ClassNotFoundException e) {
            System.err.println("Error: Clase no encontrada - " + e.getMessage());
        } catch (NoSuchMethodException e) {
            System.err.println("Error: Metodo no encontrado - " + e.getMessage());
        } catch (NoSuchFieldException e) {
            System.err.println("Error: Campo no encontrado - " + e.getMessage());
        } catch (InstantiationException e) {
            System.err.println("Error: No se pudo instanciar la clase - " + e.getMessage());
        } catch (IllegalAccessException e) {
            System.err.println("Error: Acceso ilegal - " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error inesperado: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

