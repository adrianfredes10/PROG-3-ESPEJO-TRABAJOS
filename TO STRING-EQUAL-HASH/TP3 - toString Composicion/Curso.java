import java.util.ArrayList;
import java.util.List;

/**
 * Clase Curso que representa un curso con lista de estudiantes
 * Demuestra composición y colecciones anidadas
 */
public class Curso {
    private String nombre;
    private String profesor;
    private List<Estudiante> listaDeEstudiantes;

    /**
     * Constructor de Curso
     * @param nombre El nombre del curso
     * @param profesor El nombre del profesor
     */
    public Curso(String nombre, String profesor) {
        this.nombre = nombre;
        this.profesor = profesor;
        this.listaDeEstudiantes = new ArrayList<>();
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getProfesor() {
        return profesor;
    }

    public void setProfesor(String profesor) {
        this.profesor = profesor;
    }

    public List<Estudiante> getListaDeEstudiantes() {
        return listaDeEstudiantes;
    }

    /**
     * Agrega un estudiante a la lista del curso
     * @param estudiante El estudiante a agregar
     */
    public void agregarEstudiante(Estudiante estudiante) {
        listaDeEstudiantes.add(estudiante);
    }

    /**
     * Obtiene la cantidad de estudiantes en el curso
     * @return La cantidad de estudiantes
     */
    public int getCantidadAlumnos() {
        return listaDeEstudiantes.size();
    }

    /**
     * Sobrescribe el método toString() para mostrar información formateada del curso
     * Incluye nombre, profesor, cantidad de alumnos y lista de estudiantes
     * @return String con la información del curso formateada
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Curso: ").append(nombre).append("\n");
        sb.append("Profesor: ").append(profesor).append("\n");
        sb.append("Cantidad de alumnos: ").append(getCantidadAlumnos()).append("\n");
        
        if (listaDeEstudiantes.isEmpty()) {
            sb.append("No hay estudiantes inscritos.");
        } else {
            sb.append("Estudiantes:\n");
            for (int i = 0; i < listaDeEstudiantes.size(); i++) {
                sb.append("  ").append(i + 1).append(". ").append(listaDeEstudiantes.get(i)).append("\n");
            }
        }
        
        return sb.toString();
    }
}

