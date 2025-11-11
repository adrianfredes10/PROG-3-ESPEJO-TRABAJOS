import java.util.Objects;

/**
 * Clase ProductoDTO (Data Transfer Object)
 * Objeto para transferir datos entre capas de la aplicación
 * Solo contiene los datos necesarios para la transferencia (sin autor)
 */
public class ProductoDTO {
    private String codigo;
    private String nombre;
    private double precio;

    /**
     * Constructor por defecto
     */
    public ProductoDTO() {
    }

    /**
     * Constructor con parámetros
     * @param codigo El código del producto
     * @param nombre El nombre del producto
     * @param precio El precio del producto
     */
    public ProductoDTO(String codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    // Getters
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    // Setters
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    /**
     * Sobrescribe el método toString() para mostrar información legible del DTO
     * @return String con la información del DTO
     */
    @Override
    public String toString() {
        return "ProductoDTO{codigo='" + codigo + "', nombre='" + nombre + 
               "', precio=" + precio + "}";
    }

    /**
     * Sobrescribe el método equals() para comparar DTOs por código
     * @param obj El objeto a comparar
     * @return true si los DTOs tienen el mismo código, false en caso contrario
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ProductoDTO that = (ProductoDTO) obj;
        return Objects.equals(codigo, that.codigo);
    }

    /**
     * Sobrescribe el método hashCode() para mantener consistencia con equals()
     * @return El código hash basado en el código del producto
     */
    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }
}

