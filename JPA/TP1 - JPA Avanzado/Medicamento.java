import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad Medicamento
 * Hereda de BaseEntity usando @MappedSuperclass
 */
@Entity
@Table(name = "medicamentos")
public class Medicamento extends BaseEntity {
    
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;
    
    @Column(name = "principio_activo", length = 100)
    private String principioActivo;
    
    @Column(name = "laboratorio", length = 100)
    private String laboratorio;
    
    @Column(name = "presentacion", length = 50)
    private String presentacion;
    
    @Column(name = "dosis", length = 50)
    private String dosis;
    
    // Relación muchos a muchos con Paciente
    @ManyToMany(mappedBy = "medicamentos", fetch = FetchType.LAZY)
    private List<Paciente> pacientes = new ArrayList<>();
    
    /**
     * Constructor por defecto
     */
    public Medicamento() {
    }
    
    /**
     * Constructor con parámetros
     */
    public Medicamento(String nombre, String principioActivo, String laboratorio, 
                      String presentacion, String dosis) {
        this.nombre = nombre;
        this.principioActivo = principioActivo;
        this.laboratorio = laboratorio;
        this.presentacion = presentacion;
        this.dosis = dosis;
    }
    
    // Getters y Setters
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getPrincipioActivo() {
        return principioActivo;
    }
    
    public void setPrincipioActivo(String principioActivo) {
        this.principioActivo = principioActivo;
    }
    
    public String getLaboratorio() {
        return laboratorio;
    }
    
    public void setLaboratorio(String laboratorio) {
        this.laboratorio = laboratorio;
    }
    
    public String getPresentacion() {
        return presentacion;
    }
    
    public void setPresentacion(String presentacion) {
        this.presentacion = presentacion;
    }
    
    public String getDosis() {
        return dosis;
    }
    
    public void setDosis(String dosis) {
        this.dosis = dosis;
    }
    
    public List<Paciente> getPacientes() {
        return pacientes;
    }
    
    public void setPacientes(List<Paciente> pacientes) {
        this.pacientes = pacientes;
    }
    
    @Override
    public String toString() {
        return "Medicamento{id=" + getId() + ", nombre='" + nombre + "', principioActivo='" + 
               principioActivo + "', laboratorio='" + laboratorio + "'}";
    }
}

