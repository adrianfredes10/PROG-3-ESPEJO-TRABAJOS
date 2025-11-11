import lombok.Data;
import lombok.Builder;

/**
 * Clase Usuario que demuestra el uso de anotaciones avanzadas de Lombok
 * @Data: Genera automáticamente getters, setters, toString(), equals(), hashCode()
 * @Builder: Genera automáticamente el patrón Builder para crear instancias
 */
@Data
@Builder
public class Usuario {
    private Long id;
    private String nombre;
    private String email;
}

