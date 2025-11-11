/**
 * Clase Alumno que representa un alumno con nombre, nota y curso
 * Utilizada para demostrar el uso de Streams y operaciones funcionales
 */
public class Alumno {
    private String nombre;
    private double nota;
    private String curso;

    /**
     * Constructor de Alumno
     * @param nombre El nombre del alumno
     * @param nota La nota del alumno
     * @param curso El curso del alumno
     */
    public Alumno(String nombre, double nota, String curso) {
        this.nombre = nombre;
        this.nota = nota;
        this.curso = curso;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public double getNota() {
        return nota;
    }

    public String getCurso() {
        return curso;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    /**
     * Verifica si el alumno está aprobado (nota >= 7)
     * @return true si está aprobado, false en caso contrario
     */
    public boolean estaAprobado() {
        return nota >= 7;
    }

    /**
     * Sobrescribe el método toString() para mostrar información del alumno
     * @return String con la información del alumno
     */
    @Override
    public String toString() {
        return "Alumno{nombre='" + nombre + "', nota=" + nota + ", curso='" + curso + "'}";
    }
}

