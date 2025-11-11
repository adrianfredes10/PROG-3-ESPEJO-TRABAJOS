/**
 * Clase Usuario implementada manualmente (sin Lombok)
 * Esta clase muestra cómo sería el código generado por Lombok
 * Útil para entender qué hace @Data y @Builder
 */
public class UsuarioManual {
    private Long id;
    private String nombre;
    private String email;

    // Constructor privado para Builder
    private UsuarioManual(Long id, String nombre, String email) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // toString() generado por @Data
    @Override
    public String toString() {
        return "UsuarioManual(id=" + id + ", nombre=" + nombre + ", email=" + email + ")";
    }

    // equals() generado por @Data
    @Override
    public boolean equals(Object o) {
        if (o == this) return true;
        if (!(o instanceof UsuarioManual)) return false;
        UsuarioManual other = (UsuarioManual) o;
        if (this.id == null ? other.id != null : !this.id.equals(other.id)) return false;
        if (this.nombre == null ? other.nombre != null : !this.nombre.equals(other.nombre)) return false;
        if (this.email == null ? other.email != null : !this.email.equals(other.email)) return false;
        return true;
    }

    // hashCode() generado por @Data
    @Override
    public int hashCode() {
        int result = 1;
        result = result * 59 + (this.id == null ? 43 : this.id.hashCode());
        result = result * 59 + (this.nombre == null ? 43 : this.nombre.hashCode());
        result = result * 59 + (this.email == null ? 43 : this.email.hashCode());
        return result;
    }

    // Builder pattern generado por @Builder
    public static UsuarioManualBuilder builder() {
        return new UsuarioManualBuilder();
    }

    public static class UsuarioManualBuilder {
        private Long id;
        private String nombre;
        private String email;

        UsuarioManualBuilder() {
        }

        public UsuarioManualBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public UsuarioManualBuilder nombre(String nombre) {
            this.nombre = nombre;
            return this;
        }

        public UsuarioManualBuilder email(String email) {
            this.email = email;
            return this;
        }

        public UsuarioManual build() {
            return new UsuarioManual(id, nombre, email);
        }

        public String toString() {
            return "UsuarioManual.UsuarioManualBuilder(id=" + this.id + 
                   ", nombre=" + this.nombre + ", email=" + this.email + ")";
        }
    }
}

