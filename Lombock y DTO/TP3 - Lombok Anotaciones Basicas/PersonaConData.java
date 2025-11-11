import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

/**
 * Clase PersonaConData que demuestra el uso de @Data
 * @Data: Anotación compuesta que incluye:
 *   - @Getter: Genera getters
 *   - @Setter: Genera setters
 *   - @ToString: Genera toString()
 *   - @EqualsAndHashCode: Genera equals() y hashCode()
 *   - @RequiredArgsConstructor: Genera constructor con campos finales y @NonNull
 * 
 * Nota: @Data NO incluye @NoArgsConstructor ni @AllArgsConstructor por defecto
 * Por eso los agregamos explícitamente si los necesitamos
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PersonaConData {
    private String nombre;
    private int edad;
}

