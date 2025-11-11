/**
 * Clase genérica Caja<T> que puede almacenar cualquier tipo de objeto
 * Los genéricos permiten crear clases parametrizadas que funcionan con diferentes tipos
 * sin perder seguridad de tipos en tiempo de compilación
 * 
 * @param <T> El tipo de objeto que se almacenará en la caja
 */
public class Caja<T> {
    private T contenido;

    /**
     * Constructor por defecto
     */
    public Caja() {
        this.contenido = null;
    }

    /**
     * Constructor con contenido inicial
     * @param contenido El contenido inicial de la caja
     */
    public Caja(T contenido) {
        this.contenido = contenido;
    }

    /**
     * Obtiene el contenido de la caja
     * @return El contenido de la caja
     */
    public T getContenido() {
        return contenido;
    }

    /**
     * Establece el contenido de la caja
     * @param contenido El nuevo contenido de la caja
     */
    public void setContenido(T contenido) {
        this.contenido = contenido;
    }

    /**
     * Verifica si la caja está vacía
     * @return true si la caja está vacía, false en caso contrario
     */
    public boolean estaVacia() {
        return contenido == null;
    }

    /**
     * Vacía la caja
     */
    public void vaciar() {
        this.contenido = null;
    }

    /**
     * Sobrescribe el método toString() para mostrar el contenido de la caja
     * @return String con la información de la caja
     */
    @Override
    public String toString() {
        if (contenido == null) {
            return "Caja{vacia}";
        }
        return "Caja{contenido=" + contenido + ", tipo=" + contenido.getClass().getSimpleName() + "}";
    }
}

