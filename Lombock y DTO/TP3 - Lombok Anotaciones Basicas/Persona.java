import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

/**
 * Clase Persona que demuestra el uso de anotaciones básicas de Lombok
 * @Getter: Genera automáticamente los métodos getter para todos los campos
 * @Setter: Genera automáticamente los métodos setter para todos los campos
 * @AllArgsConstructor: Genera un constructor con todos los parámetros
 * @NoArgsConstructor: Genera un constructor sin parámetros (por defecto)
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Persona {
    private String nombre;
    private int edad;
}

