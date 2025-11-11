/**
 * Clase Producto que representa un producto completo con todos sus atributos
 * Esta es la clase de dominio/entidad con todos los datos
 */
public class Producto {
    private String codigo;
    private String nombre;
    private double precio;
    private String autor;

    /**
     * Constructor por defecto
     */
    public Producto() {
    }

    /**
     * Constructor con todos los parámetros
     * @param codigo El código del producto
     * @param nombre El nombre del producto
     * @param precio El precio del producto
     * @param autor El autor del producto
     */
    public Producto(String codigo, String nombre, double precio, String autor) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.autor = autor;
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

    public String getAutor() {
        return autor;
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

    public void setAutor(String autor) {
        this.autor = autor;
    }

    /**
     * Sobrescribe el método toString() para mostrar información legible del producto
     * @return String con la información del producto
     */
    @Override
    public String toString() {
        return "Producto{codigo='" + codigo + "', nombre='" + nombre + 
               "', precio=" + precio + ", autor='" + autor + "'}";
    }
}

