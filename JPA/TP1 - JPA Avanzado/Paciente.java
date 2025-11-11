import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad Paciente
 * Hereda de BaseEntity usando @MappedSuperclass
 */
@Entity
@Table(name = "pacientes")
public class Paciente extends BaseEntity {
    
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;
    
    @Column(name = "apellido", nullable = false, length = 100)
    private String apellido;
    
    @Column(name = "dni", unique = true, nullable = false, length = 20)
    private String dni;
    
    @Column(name = "fecha_nacimiento", nullable = false)
    private LocalDate fechaNacimiento;
    
    @Column(name = "obra_social", length = 100)
    private String obraSocial;
    
    @Column(name = "telefono", length = 20)
    private String telefono;
    
    @Column(name = "email", length = 100)
    private String email;
    
    // Relación uno a muchos con Consulta
    @OneToMany(mappedBy = "paciente", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Consulta> consultas = new ArrayList<>();
    
    // Relación uno a uno con HistorialClinico
    @OneToOne(mappedBy = "paciente", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private HistorialClinico historialClinico;
    
    // Relación muchos a muchos con Medicamento
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.LAZY)
    @JoinTable(
        name = "paciente_medicamento",
        joinColumns = @JoinColumn(name = "paciente_id"),
        inverseJoinColumns = @JoinColumn(name = "medicamento_id")
    )
    private List<Medicamento> medicamentos = new ArrayList<>();
    
    /**
     * Constructor por defecto
     */
    public Paciente() {
    }
    
    /**
     * Constructor con parámetros
     */
    public Paciente(String nombre, String apellido, String dni, LocalDate fechaNacimiento, 
                   String obraSocial, String telefono, String email) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.fechaNacimiento = fechaNacimiento;
        this.obraSocial = obraSocial;
        this.telefono = telefono;
        this.email = email;
    }
    
    /**
     * Calcula la edad del paciente
     * @return La edad en años
     */
    public int getEdad() {
        if (fechaNacimiento == null) {
            return 0;
        }
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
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
    
    public String getDni() {
        return dni;
    }
    
    public void setDni(String dni) {
        this.dni = dni;
    }
    
    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }
    
    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
    
    public String getObraSocial() {
        return obraSocial;
    }
    
    public void setObraSocial(String obraSocial) {
        this.obraSocial = obraSocial;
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
        consulta.setPaciente(this);
    }
    
    public HistorialClinico getHistorialClinico() {
        return historialClinico;
    }
    
    public void setHistorialClinico(HistorialClinico historialClinico) {
        this.historialClinico = historialClinico;
        if (historialClinico != null) {
            historialClinico.setPaciente(this);
        }
    }
    
    public List<Medicamento> getMedicamentos() {
        return medicamentos;
    }
    
    public void setMedicamentos(List<Medicamento> medicamentos) {
        this.medicamentos = medicamentos;
    }
    
    public void addMedicamento(Medicamento medicamento) {
        medicamentos.add(medicamento);
        medicamento.getPacientes().add(this);
    }
    
    @Override
    public String toString() {
        return "Paciente{id=" + getId() + ", nombre='" + nombre + "', apellido='" + apellido + 
               "', dni='" + dni + "', edad=" + getEdad() + ", obraSocial='" + obraSocial + "'}";
    }
}

