/**
 * Clase Producto que demuestra el uso de equals()
 * Dos productos se consideran iguales si tienen el mismo código
 */
public class Producto {
    private String codigo;
    private String nombre;
    private double precio;

    /**
     * Constructor de Producto
     * @param codigo El código único del producto
     * @param nombre El nombre del producto
     * @param precio El precio del producto
     */
    public Producto(String codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    // Getters y Setters
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    /**
     * Sobrescribe equals() para comparar productos por su código
     * Respeta el contrato de igualdad:
     * - Reflexividad: un objeto es igual a sí mismo
     * - Simetría: si A equals B, entonces B equals A
     * - Transitividad: si A equals B y B equals C, entonces A equals C
     * - Consistencia: múltiples invocaciones deben retornar el mismo resultado
     * - No nulo: ningún objeto es igual a null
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
     * Si dos objetos son iguales según equals(), deben tener el mismo hashCode()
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
     * Sobrescribe toString() para mostrar información del producto
     * @return String con la información del producto
     */
    @Override
    public String toString() {
        return "Producto{codigo='" + codigo + "', nombre='" + nombre + "', precio=" + precio + "}";
    }
}

