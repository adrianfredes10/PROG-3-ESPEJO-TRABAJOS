import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad Medico
 * Hereda de BaseEntity usando @MappedSuperclass
 */
@Entity
@Table(name = "medicos")
public class Medico extends BaseEntity {
    
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;
    
    @Column(name = "apellido", nullable = false, length = 100)
    private String apellido;
    
    @Column(name = "matricula", unique = true, nullable = false, length = 50)
    private String matricula;
    
    @Column(name = "especialidad", nullable = false, length = 100)
    private String especialidad;
    
    @Column(name = "telefono", length = 20)
    private String telefono;
    
    @Column(name = "email", length = 100)
    private String email;
    
    // Relación uno a muchos con Consulta
    @OneToMany(mappedBy = "medico", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Consulta> consultas = new ArrayList<>();
    
    /**
     * Constructor por defecto
     */
    public Medico() {
    }
    
    /**
     * Constructor con parámetros
     */
    public Medico(String nombre, String apellido, String matricula, String especialidad, 
                 String telefono, String email) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.matricula = matricula;
        this.especialidad = especialidad;
        this.telefono = telefono;
        this.email = email;
    }
    
    // Getters y Setters
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getApellido() {
        return apellido;
    }
    
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    
    public String getMatricula() {
        return matricula;
    }
    
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
    
    public String getEspecialidad() {
        return especialidad;
    }
    
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    
    public String getTelefono() {
        return telefono;
    }
    
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public List<Consulta> getConsultas() {
        return consultas;
    }
    
    public void setConsultas(List<Consulta> consultas) {
        this.consultas = consultas;
    }
    
    public void addConsulta(Consulta consulta) {
        consultas.add(consulta);
        consulta.setMedico(this);
    }
    
    @Override
    public String toString() {
        return "Medico{id=" + getId() + ", nombre='" + nombre + "', apellido='" + apellido + 
               "', matricula='" + matricula + "', especialidad='" + especialidad + "'}";
    }
}

