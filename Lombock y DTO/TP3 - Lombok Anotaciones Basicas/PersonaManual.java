/**
 * Clase Persona implementada manualmente (sin Lombok)
 * Esta clase muestra cómo sería el código sin las anotaciones de Lombok
 * Útil para entender qué genera cada anotación
 */
public class PersonaManual {
    private String nombre;
    private int edad;

    // Constructor sin parámetros (generado por @NoArgsConstructor)
    public PersonaManual() {
    }

    // Constructor con todos los parámetros (generado por @AllArgsConstructor)
    public PersonaManual(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Getters (generados por @Getter)
    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    // Setters (generados por @Setter)
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    // toString() (generado por @Data o @ToString)
    @Override
    public String toString() {
        return "PersonaManual(nombre=" + nombre + ", edad=" + edad + ")";
    }

    // equals() (generado por @Data o @EqualsAndHashCode)
    @Override
    public boolean equals(Object o) {
        if (o == this) return true;
        if (!(o instanceof PersonaManual)) return false;
        PersonaManual other = (PersonaManual) o;
        if (this.nombre == null ? other.nombre != null : !this.nombre.equals(other.nombre)) return false;
        if (this.edad != other.edad) return false;
        return true;
    }

    // hashCode() (generado por @Data o @EqualsAndHashCode)
    @Override
    public int hashCode() {
        int result = 1;
        result = result * 59 + (this.nombre == null ? 43 : this.nombre.hashCode());
        result = result * 59 + this.edad;
        return result;
    }
}

