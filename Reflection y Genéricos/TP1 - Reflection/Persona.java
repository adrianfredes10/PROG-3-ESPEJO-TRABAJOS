/**
 * Clase Persona con atributos privados
 * Demuestra el uso de Reflection para acceder a miembros privados
 */
public class Persona {
    private String nombre;
    private int edad;

    /**
     * Constructor por defecto
     */
    public Persona() {
        this.nombre = "Sin nombre";
        this.edad = 0;
    }

    /**
     * Constructor con parámetros
     * @param nombre El nombre de la persona
     * @param edad La edad de la persona
     */
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    /**
     * Método público que muestra la información de la persona
     * @return String con la información de la persona
     */
    public String mostrarInformacion() {
        return "Persona{nombre='" + nombre + "', edad=" + edad + "}";
    }

    /**
     * Método público que devuelve un saludo
     * Inicialmente es público, pero se modificará a privado usando Reflection
     * @return String con el saludo
     */
    public String Saludar() {
        return "Hola";
    }

    /**
     * Método privado de ejemplo
     * @return String con mensaje privado
     */
    private String metodoPrivado() {
        return "Este es un metodo privado";
    }

    // Getters y Setters públicos (para comparación)
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String toString() {
        return "Persona{nombre='" + nombre + "', edad=" + edad + "}";
    }
}

