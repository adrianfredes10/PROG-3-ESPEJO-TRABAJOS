/**
 * Record ProductoRecord que representa un DTO inmutable
 * Los records son una forma concisa de declarar clases inmutables en Java
 * 
 * Características de los records:
 * - Inmutables por defecto (todos los campos son final)
 * - Constructor, getters, equals(), hashCode() y toString() generados automáticamente
 * - Ideal para representar datos de transferencia (DTOs)
 * 
 * Este record solo contiene codigo, nombre y precio (sin proveedor)
 * para demostrar cómo se pueden crear DTOs simplificados
 */
public record ProductoRecord(String codigo, String nombre, double precio) {
    
    /**
     * Constructor compacto (opcional)
     * Permite agregar validación o lógica adicional al constructor
     */
    public ProductoRecord {
        // Validación: el código no puede ser null o vacío
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El codigo no puede ser null o vacio");
        }
        // Validación: el nombre no puede ser null o vacío
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede ser null o vacio");
        }
        // Validación: el precio debe ser positivo
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
    }

    /**
     * Método de instancia personalizado (opcional)
     * Los records pueden tener métodos adicionales
     */
    public String getInformacionCompleta() {
        return String.format("Producto: %s - %s - Precio: $%.2f", codigo, nombre, precio);
    }

    /**
     * Método estático para crear un ProductoRecord a partir de un Producto
     * @param producto El objeto Producto del cual se extraerán los datos
     * @return Un nuevo ProductoRecord con los datos del Producto
     */
    public static ProductoRecord fromProducto(Producto producto) {
        return new ProductoRecord(
            producto.getCodigo(),
            producto.getNombre(),
            producto.getPrecio()
        );
    }
}

