import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Clase de servicio para realizar consultas JPA
 * Contiene todos los métodos para las consultas requeridas
 */
public class ServicioJPA {
    
    private EntityManagerFactory emf;
    private EntityManager em;
    private EntityTransaction tx;
    
    /**
     * Constructor que inicializa el EntityManager
     */
    public ServicioJPA() {
        emf = Persistence.createEntityManagerFactory("HospitalPU");
        em = emf.createEntityManager();
    }
    
    /**
     * Inicia una transacción
     */
    public void beginTransaction() {
        tx = em.getTransaction();
        tx.begin();
    }
    
    /**
     * Confirma una transacción
     */
    public void commitTransaction() {
        if (tx != null && tx.isActive()) {
            tx.commit();
        }
    }
    
    /**
     * Revierte una transacción
     */
    public void rollbackTransaction() {
        if (tx != null && tx.isActive()) {
            tx.rollback();
        }
    }
    
    /**
     * Cierra los recursos
     */
    public void close() {
        if (em != null && em.isOpen()) {
            em.close();
        }
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
    
    // ========== MÉTODOS DE PERSISTENCIA ==========
    
    /**
     * Persiste un paciente
     */
    public void persistirPaciente(Paciente paciente) {
        em.persist(paciente);
    }
    
    /**
     * Persiste un médico
     */
    public void persistirMedico(Medico medico) {
        em.persist(medico);
    }
    
    /**
     * Persiste una consulta
     */
    public void persistirConsulta(Consulta consulta) {
        em.persist(consulta);
    }
    
    /**
     * Persiste un historial clínico
     */
    public void persistirHistorialClinico(HistorialClinico historial) {
        em.persist(historial);
    }
    
    /**
     * Persiste un medicamento
     */
    public void persistirMedicamento(Medicamento medicamento) {
        em.persist(medicamento);
    }
    
    // ========== CONSULTAS REQUERIDAS ==========
    
    /**
     * 1. Listar todos los pacientes mayores de 30 años
     */
    public List<Paciente> listarPacientesMayoresDe30() {
        // Calcular la fecha límite (30 años atrás)
        LocalDate fechaLimite = LocalDate.now().minusYears(30);
        String jpql = "SELECT p FROM Paciente p WHERE p.fechaNacimiento < :fechaLimite";
        TypedQuery<Paciente> query = em.createQuery(jpql, Paciente.class);
        query.setParameter("fechaLimite", fechaLimite);
        return query.getResultList();
    }
    
    /**
     * 2. Obtener todas las consultas realizadas por un médico específico
     */
    public List<Consulta> obtenerConsultasPorMedico(Long medicoId) {
        String jpql = "SELECT c FROM Consulta c WHERE c.medico.id = :medicoId ORDER BY c.fechaConsulta";
        TypedQuery<Consulta> query = em.createQuery(jpql, Consulta.class);
        query.setParameter("medicoId", medicoId);
        return query.getResultList();
    }
    
    /**
     * 3. Mostrar todos los medicamentos asociados a un paciente
     */
    public List<Medicamento> obtenerMedicamentosPorPaciente(Long pacienteId) {
        String jpql = "SELECT m FROM Medicamento m JOIN m.pacientes p WHERE p.id = :pacienteId";
        TypedQuery<Medicamento> query = em.createQuery(jpql, Medicamento.class);
        query.setParameter("pacienteId", pacienteId);
        return query.getResultList();
    }
    
    /**
     * 4. Listar las consultas con su diagnóstico y el nombre del paciente
     */
    public List<Object[]> listarConsultasConDiagnosticoYPaciente() {
        String jpql = "SELECT c.diagnostico, p.nombre, p.apellido, c.fechaConsulta " +
                     "FROM Consulta c JOIN c.paciente p ORDER BY c.fechaConsulta";
        TypedQuery<Object[]> query = em.createQuery(jpql, Object[].class);
        return query.getResultList();
    }
    
    /**
     * 5. Calcular el promedio de edad de los pacientes
     */
    public Double calcularPromedioEdadPacientes() {
        // Obtener todos los pacientes y calcular el promedio en Java
        String jpql = "SELECT p FROM Paciente p";
        TypedQuery<Paciente> query = em.createQuery(jpql, Paciente.class);
        List<Paciente> pacientes = query.getResultList();
        
        if (pacientes.isEmpty()) {
            return 0.0;
        }
        
        double sumaEdades = 0;
        for (Paciente p : pacientes) {
            sumaEdades += p.getEdad();
        }
        
        return sumaEdades / pacientes.size();
    }
    
    /**
     * 6. Listar todos los pacientes que tienen una obra social específica
     */
    public List<Paciente> listarPacientesPorObraSocial(String obraSocial) {
        String jpql = "SELECT p FROM Paciente p WHERE p.obraSocial = :obraSocial";
        TypedQuery<Paciente> query = em.createQuery(jpql, Paciente.class);
        query.setParameter("obraSocial", obraSocial);
        return query.getResultList();
    }
    
    /**
     * 7. Mostrar los médicos y la cantidad de consultas que atendieron
     */
    public List<Object[]> mostrarMedicosYCantidadConsultas() {
        String jpql = "SELECT m.nombre, m.apellido, m.especialidad, COUNT(c.id) " +
                     "FROM Medico m LEFT JOIN m.consultas c GROUP BY m.id, m.nombre, m.apellido, m.especialidad";
        TypedQuery<Object[]> query = em.createQuery(jpql, Object[].class);
        return query.getResultList();
    }
    
    /**
     * 8. Obtener todos los pacientes junto con la descripción de su historia clínica
     */
    public List<Object[]> obtenerPacientesConHistorialClinico() {
        String jpql = "SELECT p.nombre, p.apellido, p.dni, h.descripcion " +
                     "FROM Paciente p LEFT JOIN p.historialClinico h";
        TypedQuery<Object[]> query = em.createQuery(jpql, Object[].class);
        return query.getResultList();
    }
    
    // ========== MÉTODOS AUXILIARES ==========
    
    /**
     * Obtiene un paciente por ID
     */
    public Paciente obtenerPacientePorId(Long id) {
        return em.find(Paciente.class, id);
    }
    
    /**
     * Obtiene un médico por ID
     */
    public Medico obtenerMedicoPorId(Long id) {
        return em.find(Medico.class, id);
    }
    
    /**
     * Obtiene todos los pacientes
     */
    public List<Paciente> obtenerTodosLosPacientes() {
        String jpql = "SELECT p FROM Paciente p";
        TypedQuery<Paciente> query = em.createQuery(jpql, Paciente.class);
        return query.getResultList();
    }
    
    /**
     * Obtiene todos los médicos
     */
    public List<Medico> obtenerTodosLosMedicos() {
        String jpql = "SELECT m FROM Medico m";
        TypedQuery<Medico> query = em.createQuery(jpql, Medico.class);
        return query.getResultList();
    }
}

