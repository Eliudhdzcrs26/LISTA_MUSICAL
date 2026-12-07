
public class nodo {

    // Cada nodo guarda una canción
    cancion dato;

    // Referencia al siguiente nodo
    nodo siguiente;

    // Constructor del nodo
    public nodo(cancion dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}
