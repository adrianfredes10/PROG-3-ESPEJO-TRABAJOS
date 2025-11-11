/**
 * Clase Producto que representa un producto con código y descripción
 * Demuestra el uso de HashSet con equals() y hashCode() para garantizar unicidad
 */
public class Producto {
    private String codigo;
    private String descripcion;

    /**
     * Constructor de Producto
     * @param codigo El código único del producto
     * @param descripcion La descripción del producto
     */
    public Producto(String codigo, String descripcion) {
        this.codigo = codigo;
        this.descripcion = descripcion;
    }

    // Getters y Setters
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Sobrescribe equals() para comparar productos por su código
     * Dos productos son iguales si tienen el mismo código
     * 
     * @param obj El objeto a comparar
     * @return true si los productos tienen el mismo código, false en caso contrario
     */
    @Override
    public boolean equals(Object obj) {
        // Reflexividad: un objeto es igual a sí mismo
        if (this == obj) {
            return true;
        }
        
        // No nulo: ningún objeto es igual a null
        if (obj == null) {
            return false;
        }
        
        // Verificar que sea de la misma clase
        if (this.getClass() != obj.getClass()) {
            return false;
        }
        
        // Cast a Producto y comparar por código
        Producto otro = (Producto) obj;
        return this.codigo != null && this.codigo.equals(otro.codigo);
    }

    /**
     * Sobrescribe hashCode() para mantener la consistencia con equals()
     * Si dos productos son iguales según equals(), deben tener el mismo hashCode()
     * El hashCode está basado en el código del producto
     * 
     * @return El código hash basado en el código del producto
     */
    @Override
    public int hashCode() {
        if (codigo == null) {
            return 0;
        }
        return codigo.hashCode();
    }

    /**
     * Sobrescribe toString() para mostrar información legible del producto
     * @return String con la información del producto
     */
    @Override
    public String toString() {
        return "Producto{codigo='" + codigo + "', descripcion='" + descripcion + "'}";
    }
}

