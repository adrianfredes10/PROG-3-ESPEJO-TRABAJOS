import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entidad Consulta
 * Hereda de BaseEntity usando @MappedSuperclass
 */
@Entity
@Table(name = "consultas")
public class Consulta extends BaseEntity {
    
    @Column(name = "fecha_consulta", nullable = false)
    private LocalDateTime fechaConsulta;
    
    @Column(name = "diagnostico", columnDefinition = "TEXT")
    private String diagnostico;
    
    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;
    
    // Relación muchos a uno con Paciente
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "paciente_id", nullable = false)
    private Paciente paciente;
    
    // Relación muchos a uno con Medico
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medico_id", nullable = false)
    private Medico medico;
    
    /**
     * Constructor por defecto
     */
    public Consulta() {
    }
    
    /**
     * Constructor con parámetros
     */
    public Consulta(LocalDateTime fechaConsulta, String diagnostico, String observaciones, 
                   Paciente paciente, Medico medico) {
        this.fechaConsulta = fechaConsulta;
        this.diagnostico = diagnostico;
        this.observaciones = observaciones;
        this.paciente = paciente;
        this.medico = medico;
    }
    
    // Getters y Setters
    public LocalDateTime getFechaConsulta() {
        return fechaConsulta;
    }
    
    public void setFechaConsulta(LocalDateTime fechaConsulta) {
        this.fechaConsulta = fechaConsulta;
    }
    
    public String getDiagnostico() {
        return diagnostico;
    }
    
    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }
    
    public String getObservaciones() {
        return observaciones;
    }
    
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
    
    public Paciente getPaciente() {
        return paciente;
    }
    
    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }
    
    public Medico getMedico() {
        return medico;
    }
    
    public void setMedico(Medico medico) {
        this.medico = medico;
    }
    
    @Override
    public String toString() {
        return "Consulta{id=" + getId() + ", fechaConsulta=" + fechaConsulta + 
               ", diagnostico='" + diagnostico + "', paciente=" + 
               (paciente != null ? paciente.getNombre() + " " + paciente.getApellido() : "null") + 
               ", medico=" + (medico != null ? medico.getNombre() + " " + medico.getApellido() : "null") + "}";
    }
}

