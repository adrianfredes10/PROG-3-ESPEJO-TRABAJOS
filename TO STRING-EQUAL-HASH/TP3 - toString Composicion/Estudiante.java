/**
 * Clase Estudiante que hereda de Persona
 * Agrega el atributo carrera a la clase base
 */
public class Estudiante extends Persona {
    private String carrera;

    /**
     * Constructor de Estudiante
     * @param nombre El nombre del estudiante
     * @param edad La edad del estudiante
     * @param carrera La carrera que estudia
     */
    public Estudiante(String nombre, int edad, String carrera) {
        super(nombre, edad);
        this.carrera = carrera;
    }

    // Getter y Setter
    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    /**
     * Sobrescribe el método toString() para mostrar información del estudiante
     * Incluye los atributos heredados y el atributo propio
     * @return String con la información del estudiante
     */
    @Override
    public String toString() {
        return "Estudiante{nombre='" + getNombre() + "', edad=" + getEdad() + 
               ", carrera='" + carrera + "'}";
    }
}

