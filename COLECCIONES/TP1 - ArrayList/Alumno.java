/**
 * Clase Alumno que representa un alumno con nombre y nota
 * Demuestra el uso de ArrayList con objetos personalizados
 */
public class Alumno {
    private String nombre;
    private double nota;

    /**
     * Constructor de Alumno
     * @param nombre El nombre del alumno
     * @param nota La nota del alumno
     */
    public Alumno(String nombre, double nota) {
        this.nombre = nombre;
        this.nota = nota;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    /**
     * Sobrescribe el método toString() para mostrar información legible del alumno
     * @return String con la información del alumno formateada
     */
    @Override
    public String toString() {
        return "Alumno{nombre='" + nombre + "', nota=" + nota + "}";
    }
}

