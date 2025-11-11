/**
 * Clase Producto que representa un producto con nombre, categoria, precio y stock
 * Utilizada para demostrar el uso de Streams en operaciones complejas
 */
public class Producto {
    private String nombre;
    private String categoria;
    private double precio;
    private int stock;

    /**
     * Constructor de Producto
     * @param nombre El nombre del producto
     * @param categoria La categoría del producto
     * @param precio El precio del producto
     * @param stock El stock del producto
     */
    public Producto(String nombre, String categoria, double precio, int stock) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    /**
     * Sobrescribe el método toString() para mostrar información del producto
     * @return String con la información del producto
     */
    @Override
    public String toString() {
        return "Producto{nombre='" + nombre + "', categoria='" + categoria + 
               "', precio=" + precio + ", stock=" + stock + "}";
    }
}

