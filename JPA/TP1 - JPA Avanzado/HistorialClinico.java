import jakarta.persistence.*;

/**
 * Entidad HistorialClinico
 * Hereda de BaseEntity usando @MappedSuperclass
 */
@Entity
@Table(name = "historiales_clinicos")
public class HistorialClinico extends BaseEntity {
    
    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;
    
    @Column(name = "alergias", columnDefinition = "TEXT")
    private String alergias;
    
    @Column(name = "enfermedades_cronicas", columnDefinition = "TEXT")
    private String enfermedadesCronicas;
    
    @Column(name = "medicamentos_actuales", columnDefinition = "TEXT")
    private String medicamentosActuales;
    
    // Relación uno a uno con Paciente
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "paciente_id", unique = true, nullable = false)
    private Paciente paciente;
    
    /**
     * Constructor por defecto
     */
    public HistorialClinico() {
    }
    
    /**
     * Constructor con parámetros
     */
    public HistorialClinico(String descripcion, String alergias, String enfermedadesCronicas, 
                           String medicamentosActuales, Paciente paciente) {
        this.descripcion = descripcion;
        this.alergias = alergias;
        this.enfermedadesCronicas = enfermedadesCronicas;
        this.medicamentosActuales = medicamentosActuales;
        this.paciente = paciente;
    }
    
    // Getters y Setters
    public String getDescripcion() {
        return descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public String getAlergias() {
        return alergias;
    }
    
    public void setAlergias(String alergias) {
        this.alergias = alergias;
    }
    
    public String getEnfermedadesCronicas() {
        return enfermedadesCronicas;
    }
    
    public void setEnfermedadesCronicas(String enfermedadesCronicas) {
        this.enfermedadesCronicas = enfermedadesCronicas;
    }
    
    public String getMedicamentosActuales() {
        return medicamentosActuales;
    }
    
    public void setMedicamentosActuales(String medicamentosActuales) {
        this.medicamentosActuales = medicamentosActuales;
    }
    
    public Paciente getPaciente() {
        return paciente;
    }
    
    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }
    
    @Override
    public String toString() {
        return "HistorialClinico{id=" + getId() + ", descripcion='" + descripcion + 
               "', paciente=" + (paciente != null ? paciente.getNombre() + " " + paciente.getApellido() : "null") + "}";
    }
}

