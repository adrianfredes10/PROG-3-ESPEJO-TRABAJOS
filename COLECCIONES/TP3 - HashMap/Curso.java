/**
 * Clase Curso que representa un curso con nombre y docente
 * Demuestra el uso de HashMap para almacenar pares clave-valor
 */
public class Curso {
    private String nombre;
    private String docente;

    /**
     * Constructor de Curso
     * @param nombre El nombre del curso
     * @param docente El nombre del docente
     */
    public Curso(String nombre, String docente) {
        this.nombre = nombre;
        this.docente = docente;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDocente() {
        return docente;
    }

    public void setDocente(String docente) {
        this.docente = docente;
    }

    /**
     * Sobrescribe el método toString() para mostrar información legible del curso
     * @return String con la información del curso
     */
    @Override
    public String toString() {
        return "Curso{nombre='" + nombre + "', docente='" + docente + "'}";
    }
}

