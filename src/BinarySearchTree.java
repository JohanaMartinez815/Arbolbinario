public class BinarySearchTree<T extends Comparable<T>> {
    private NodoArbolBinario<T> raiz;

    public BinarySearchTree() {
        raiz = null;
    }

    // Insertar
    public void insert(T data) {
        raiz = insertRec(raiz, data);
    }

    private NodoArbolBinario<T> insertRec(NodoArbolBinario<T> actual, T data) {
        if (actual == null)
            return new NodoArbolBinario<>(data, null, null);

        if (data.compareTo(actual.getData()) < 0)
            actual.setIzquierdo(insertRec(actual.getIzquierdo(), data));
        else if (data.compareTo(actual.getData()) > 0)
            actual.setDerecho(insertRec(actual.getDerecho(), data));

        return actual;
    }

    // Buscar
    public NodoArbolBinario<T> search(T data) {
        return searchRec(raiz, data);
    }

    private NodoArbolBinario<T> searchRec(NodoArbolBinario<T> actual, T data) {
        if (actual == null || actual.getData().equals(data))
            return actual;

        if (data.compareTo(actual.getData()) < 0)
            return searchRec(actual.getIzquierdo(), data);
        else
            return searchRec(actual.getDerecho(), data);
    }

    // Eliminar
    public void remove(T data) {
        raiz = removeRec(raiz, data);
    }

    private NodoArbolBinario<T> removeRec(NodoArbolBinario<T> actual, T data) {
        if (actual == null)
            return null;

        if (data.compareTo(actual.getData()) < 0) {
            actual.setIzquierdo(removeRec(actual.getIzquierdo(), data));
        } else if (data.compareTo(actual.getData()) > 0) {
            actual.setDerecho(removeRec(actual.getDerecho(), data));
        } else {
            // Nodo encontrado
            if (actual.getIzquierdo() == null)
                return actual.getDerecho();
            else if (actual.getDerecho() == null)
                return actual.getIzquierdo();

            actual.setData(minValue(actual.getDerecho()));
            actual.setDerecho(removeRec(actual.getDerecho(), actual.getData()));
        }

        return actual;
    }

    private T minValue(NodoArbolBinario<T> nodo) {
        T min = nodo.getData();
        while (nodo.getIzquierdo() != null) {
            min = nodo.getIzquierdo().getData();
            nodo = nodo.getIzquierdo();
        }
        return min;
    }

    // Recorridos
    public void transversal(String format) {
        switch (format.toLowerCase()) {
            case "inorden":
                inorden(raiz);
                break;
            case "preorden":
                preorden(raiz);
                break;
            case "postorden":
                postorden(raiz);
                break;
            default:
                System.out.println("Formato no válido");
        }
        System.out.println();
    }

    private void inorden(NodoArbolBinario<T> nodo) {
        if (nodo != null) {
            inorden(nodo.getIzquierdo());
            System.out.print(nodo.getData() + " ");
            inorden(nodo.getDerecho());
        }
    }

    private void preorden(NodoArbolBinario<T> nodo) {
        if (nodo != null) {
            System.out.print(nodo.getData() + " ");
            preorden(nodo.getIzquierdo());
            preorden(nodo.getDerecho());
        }
    }

    private void postorden(NodoArbolBinario<T> nodo) {
        if (nodo != null) {
            postorden(nodo.getIzquierdo());
            postorden(nodo.getDerecho());
            System.out.print(nodo.getData() + " ");
        }
    }
}

