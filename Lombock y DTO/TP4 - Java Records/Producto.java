/**
 * Clase Producto (POJO clásico) que representa un producto completo
 * Esta es la clase de dominio/entidad con todos sus atributos
 */
public class Producto {
    private String codigo;
    private String nombre;
    private String proveedor;
    private double precio;

    /**
     * Constructor por defecto
     */
    public Producto() {
    }

    /**
     * Constructor con todos los parámetros
     * @param codigo El código del producto
     * @param nombre El nombre del producto
     * @param proveedor El proveedor del producto
     * @param precio El precio del producto
     */
    public Producto(String codigo, String nombre, String proveedor, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.proveedor = proveedor;
        this.precio = precio;
    }

    // Getters
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getProveedor() {
        return proveedor;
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

    public void setProveedor(String proveedor) {
        this.proveedor = proveedor;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    /**
     * Sobrescribe el método toString() para mostrar información legible del producto
     * @return String con la información del producto
     */
    @Override
    public String toString() {
        return "Producto{codigo='" + codigo + "', nombre='" + nombre + 
               "', proveedor='" + proveedor + "', precio=" + precio + "}";
    }

    /**
     * Sobrescribe el método equals() para comparar productos por código
     * @param obj El objeto a comparar
     * @return true si los productos tienen el mismo código, false en caso contrario
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Producto producto = (Producto) obj;
        return codigo != null ? codigo.equals(producto.codigo) : producto.codigo == null;
    }

    /**
     * Sobrescribe el método hashCode() para mantener consistencia con equals()
     * @return El código hash basado en el código del producto
     */
    @Override
    public int hashCode() {
        return codigo != null ? codigo.hashCode() : 0;
    }
}

