import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Clase principal que demuestra el uso de JPA Avanzado
 * Persiste datos y ejecuta las consultas requeridas
 */
public class Main {
    public static void main(String[] args) {
        ServicioJPA servicio = new ServicioJPA();
        
        try {
            System.out.println("=== TRABAJO PRACTICO - JPA AVANZADO ===\n");
            
            // ========== PERSISTIR DATOS ==========
            System.out.println("=== PERSISTIENDO DATOS ===\n");
            
            servicio.beginTransaction();
            
            // Crear y persistir 3 pacientes
            System.out.println("Creando pacientes...");
            Paciente paciente1 = new Paciente("Juan", "Perez", "12345678", 
                    LocalDate.of(1985, 5, 15), "OSDE", "1112345678", "juan.perez@email.com");
            Paciente paciente2 = new Paciente("Maria", "Garcia", "87654321", 
                    LocalDate.of(1990, 8, 20), "Swiss Medical", "1198765432", "maria.garcia@email.com");
            Paciente paciente3 = new Paciente("Pedro", "Rodriguez", "11223344", 
                    LocalDate.of(1978, 3, 10), "OSDE", "1155667788", "pedro.rodriguez@email.com");
            
            servicio.persistirPaciente(paciente1);
            servicio.persistirPaciente(paciente2);
            servicio.persistirPaciente(paciente3);
            System.out.println("✓ 3 pacientes creados");
            
            // Crear y persistir 2 médicos
            System.out.println("Creando medicos...");
            Medico medico1 = new Medico("Carlos", "Ruiz", "MED001", "Cardiologia", 
                    "1144556677", "carlos.ruiz@hospital.com");
            Medico medico2 = new Medico("Ana", "Martinez", "MED002", "Pediatria", 
                    "1188990011", "ana.martinez@hospital.com");
            
            servicio.persistirMedico(medico1);
            servicio.persistirMedico(medico2);
            System.out.println("✓ 2 medicos creados");
            
            // Crear y persistir 4 consultas
            System.out.println("Creando consultas...");
            Consulta consulta1 = new Consulta(
                    LocalDateTime.of(2024, 1, 15, 10, 0),
                    "Hipertension arterial",
                    "Paciente con presion elevada, se indica medicacion",
                    paciente1, medico1);
            Consulta consulta2 = new Consulta(
                    LocalDateTime.of(2024, 2, 20, 14, 30),
                    "Gripe comun",
                    "Sintomas leves, reposo y medicacion",
                    paciente2, medico2);
            Consulta consulta3 = new Consulta(
                    LocalDateTime.of(2024, 3, 10, 9, 15),
                    "Control rutinario",
                    "Paciente en buen estado general",
                    paciente1, medico1);
            Consulta consulta4 = new Consulta(
                    LocalDateTime.of(2024, 4, 5, 11, 0),
                    "Dolor de cabeza",
                    "Cefalea tensional, se indica analisis",
                    paciente3, medico1);
            
            servicio.persistirConsulta(consulta1);
            servicio.persistirConsulta(consulta2);
            servicio.persistirConsulta(consulta3);
            servicio.persistirConsulta(consulta4);
            System.out.println("✓ 4 consultas creadas");
            
            // Crear y persistir 2 historiales clínicos
            System.out.println("Creando historiales clinicos...");
            HistorialClinico historial1 = new HistorialClinico(
                    "Paciente con historial de hipertension",
                    "Ninguna",
                    "Hipertension arterial",
                    "Enalapril 10mg",
                    paciente1);
            HistorialClinico historial2 = new HistorialClinico(
                    "Paciente sano, sin antecedentes relevantes",
                    "Penicilina",
                    "Ninguna",
                    "Ninguno",
                    paciente2);
            
            servicio.persistirHistorialClinico(historial1);
            servicio.persistirHistorialClinico(historial2);
            System.out.println("✓ 2 historiales clinicos creados");
            
            // Crear y persistir 3 medicamentos
            System.out.println("Creando medicamentos...");
            Medicamento medicamento1 = new Medicamento("Enalapril", "Enalapril maleato", 
                    "Laboratorio A", "Comprimidos", "10mg");
            Medicamento medicamento2 = new Medicamento("Ibuprofeno", "Ibuprofeno", 
                    "Laboratorio B", "Comprimidos", "600mg");
            Medicamento medicamento3 = new Medicamento("Paracetamol", "Paracetamol", 
                    "Laboratorio C", "Comprimidos", "500mg");
            
            servicio.persistirMedicamento(medicamento1);
            servicio.persistirMedicamento(medicamento2);
            servicio.persistirMedicamento(medicamento3);
            System.out.println("✓ 3 medicamentos creados");
            
            // Asociar medicamentos a pacientes
            paciente1.addMedicamento(medicamento1);
            paciente2.addMedicamento(medicamento2);
            paciente2.addMedicamento(medicamento3);
            paciente3.addMedicamento(medicamento1);
            
            servicio.commitTransaction();
            System.out.println("\n✓ Todos los datos persistidos correctamente\n");
            
            // ========== EJECUTAR CONSULTAS ==========
            System.out.println("=== EJECUTANDO CONSULTAS ===\n");
            
            // 1. Listar todos los pacientes mayores de 30 años
            System.out.println("1. PACIENTES MAYORES DE 30 AÑOS:");
            System.out.println("-----------------------------------");
            List<Paciente> pacientesMayores30 = servicio.listarPacientesMayoresDe30();
            for (Paciente p : pacientesMayores30) {
                System.out.println("  - " + p.getNombre() + " " + p.getApellido() + 
                                 " (Edad: " + p.getEdad() + " años, DNI: " + p.getDni() + ")");
            }
            System.out.println();
            
            // 2. Obtener todas las consultas realizadas por un médico específico
            System.out.println("2. CONSULTAS REALIZADAS POR MEDICO (ID: 1):");
            System.out.println("-----------------------------------");
            List<Consulta> consultasMedico = servicio.obtenerConsultasPorMedico(1L);
            for (Consulta c : consultasMedico) {
                System.out.println("  - Fecha: " + c.getFechaConsulta() + 
                                 " | Diagnostico: " + c.getDiagnostico() + 
                                 " | Paciente: " + c.getPaciente().getNombre() + " " + 
                                 c.getPaciente().getApellido());
            }
            System.out.println();
            
            // 3. Mostrar todos los medicamentos asociados a un paciente
            System.out.println("3. MEDICAMENTOS ASOCIADOS A PACIENTE (ID: 1):");
            System.out.println("-----------------------------------");
            List<Medicamento> medicamentosPaciente = servicio.obtenerMedicamentosPorPaciente(1L);
            for (Medicamento m : medicamentosPaciente) {
                System.out.println("  - " + m.getNombre() + " (" + m.getPrincipioActivo() + 
                                 ") - Dosis: " + m.getDosis());
            }
            System.out.println();
            
            // 4. Listar las consultas con su diagnóstico y el nombre del paciente
            System.out.println("4. CONSULTAS CON DIAGNOSTICO Y NOMBRE DEL PACIENTE:");
            System.out.println("-----------------------------------");
            List<Object[]> consultasConPaciente = servicio.listarConsultasConDiagnosticoYPaciente();
            for (Object[] resultado : consultasConPaciente) {
                String diagnostico = (String) resultado[0];
                String nombre = (String) resultado[1];
                String apellido = (String) resultado[2];
                LocalDateTime fecha = (LocalDateTime) resultado[3];
                System.out.println("  - Fecha: " + fecha + " | Paciente: " + nombre + " " + 
                                 apellido + " | Diagnostico: " + diagnostico);
            }
            System.out.println();
            
            // 5. Calcular el promedio de edad de los pacientes
            System.out.println("5. PROMEDIO DE EDAD DE LOS PACIENTES:");
            System.out.println("-----------------------------------");
            Double promedioEdad = servicio.calcularPromedioEdadPacientes();
            System.out.println("  Promedio de edad: " + String.format("%.2f", promedioEdad) + " años");
            System.out.println();
            
            // 6. Listar todos los pacientes que tienen una obra social específica
            System.out.println("6. PACIENTES CON OBRA SOCIAL 'OSDE':");
            System.out.println("-----------------------------------");
            List<Paciente> pacientesOSDE = servicio.listarPacientesPorObraSocial("OSDE");
            for (Paciente p : pacientesOSDE) {
                System.out.println("  - " + p.getNombre() + " " + p.getApellido() + 
                                 " (DNI: " + p.getDni() + ", Obra Social: " + p.getObraSocial() + ")");
            }
            System.out.println();
            
            // 7. Mostrar los médicos y la cantidad de consultas que atendieron
            System.out.println("7. MEDICOS Y CANTIDAD DE CONSULTAS:");
            System.out.println("-----------------------------------");
            List<Object[]> medicosConsultas = servicio.mostrarMedicosYCantidadConsultas();
            for (Object[] resultado : medicosConsultas) {
                String nombre = (String) resultado[0];
                String apellido = (String) resultado[1];
                String especialidad = (String) resultado[2];
                Long cantidad = (Long) resultado[3];
                System.out.println("  - Dr. " + nombre + " " + apellido + 
                                 " (" + especialidad + ") - Consultas: " + cantidad);
            }
            System.out.println();
            
            // 8. Obtener todos los pacientes junto con la descripción de su historia clínica
            System.out.println("8. PACIENTES CON DESCRIPCION DE HISTORIAL CLINICO:");
            System.out.println("-----------------------------------");
            List<Object[]> pacientesHistorial = servicio.obtenerPacientesConHistorialClinico();
            for (Object[] resultado : pacientesHistorial) {
                String nombre = (String) resultado[0];
                String apellido = (String) resultado[1];
                String dni = (String) resultado[2];
                String descripcion = resultado[3] != null ? (String) resultado[3] : "Sin historial clinico";
                System.out.println("  - " + nombre + " " + apellido + " (DNI: " + dni + ")");
                System.out.println("    Historial: " + descripcion);
            }
            System.out.println();
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
            servicio.rollbackTransaction();
        } finally {
            servicio.close();
        }
    }
}

