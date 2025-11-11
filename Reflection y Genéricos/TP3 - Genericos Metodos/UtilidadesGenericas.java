import java.util.List;

/**
 * Clase de utilidades con métodos genéricos
 * Demuestra el uso de métodos genéricos con colecciones como List<T>
 */
public class UtilidadesGenericas {

    /**
     * Método genérico para imprimir una lista de cualquier tipo
     * @param <T> El tipo de elementos en la lista
     * @param lista La lista a imprimir
     */
    public static <T> void imprimirLista(List<T> lista) {
        if (lista == null || lista.isEmpty()) {
            System.out.println("Lista vacia");
            return;
        }
        
        System.out.println("Lista con " + lista.size() + " elementos:");
        for (int i = 0; i < lista.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + lista.get(i) + 
                             " (tipo: " + lista.get(i).getClass().getSimpleName() + ")");
        }
    }

    /**
     * Método genérico para imprimir una lista usando for-each
     * @param <T> El tipo de elementos en la lista
     * @param lista La lista a imprimir
     */
    public static <T> void imprimirListaForEach(List<T> lista) {
        if (lista == null || lista.isEmpty()) {
            System.out.println("Lista vacia");
            return;
        }
        
        System.out.println("Lista con " + lista.size() + " elementos (for-each):");
        int contador = 1;
        for (T elemento : lista) {
            System.out.println("  " + contador + ". " + elemento);
            contador++;
        }
    }

    /**
     * Método genérico para obtener el primer elemento de una lista
     * @param <T> El tipo de elementos en la lista
     * @param lista La lista de la cual obtener el primer elemento
     * @return El primer elemento de la lista, o null si está vacía
     */
    public static <T> T obtenerPrimero(List<T> lista) {
        if (lista == null || lista.isEmpty()) {
            return null;
        }
        return lista.get(0);
    }

    /**
     * Método genérico para obtener el último elemento de una lista
     * @param <T> El tipo de elementos en la lista
     * @param lista La lista de la cual obtener el último elemento
     * @return El último elemento de la lista, o null si está vacía
     */
    public static <T> T obtenerUltimo(List<T> lista) {
        if (lista == null || lista.isEmpty()) {
            return null;
        }
        return lista.get(lista.size() - 1);
    }

    /**
     * Método genérico para contar elementos en una lista
     * @param <T> El tipo de elementos en la lista
     * @param lista La lista a contar
     * @return El número de elementos en la lista
     */
    public static <T> int contarElementos(List<T> lista) {
        if (lista == null) {
            return 0;
        }
        return lista.size();
    }

    /**
     * Método genérico para buscar un elemento en una lista
     * @param <T> El tipo de elementos en la lista
     * @param lista La lista en la cual buscar
     * @param elemento El elemento a buscar
     * @return true si el elemento está en la lista, false en caso contrario
     */
    public static <T> boolean contieneElemento(List<T> lista, T elemento) {
        if (lista == null) {
            return false;
        }
        return lista.contains(elemento);
    }

    /**
     * Método genérico para invertir una lista (crea una nueva lista)
     * @param <T> El tipo de elementos en la lista
     * @param lista La lista a invertir
     * @return Una nueva lista con los elementos en orden inverso
     */
    public static <T> List<T> invertirLista(List<T> lista) {
        if (lista == null || lista.isEmpty()) {
            return lista;
        }
        
        java.util.List<T> listaInvertida = new java.util.ArrayList<>();
        for (int i = lista.size() - 1; i >= 0; i--) {
            listaInvertida.add(lista.get(i));
        }
        return listaInvertida;
    }
}

