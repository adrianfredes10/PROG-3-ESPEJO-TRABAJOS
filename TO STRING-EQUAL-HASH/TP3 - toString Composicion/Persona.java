/**
 * Clase base Persona
 * Representa una persona con nombre y edad
 */
public class Persona {
    private String nombre;
    private int edad;

    /**
     * Constructor de Persona
     * @param nombre El nombre de la persona
     * @param edad La edad de la persona
     */
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    /**
     * Sobrescribe el método toString() para mostrar información legible
     * @return String con la información de la persona
     */
    @Override
    public String toString() {
        return "Persona{nombre='" + nombre + "', edad=" + edad + "}";
    }
}

