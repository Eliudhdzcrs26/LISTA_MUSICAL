
public class lista {

    // Referencias al primer y ultimo nodo
    private nodo cabeza;
    private nodo cola;

    // Referencia para controlar la reproduccion
    private nodo actual;

    // Constructor de la lista
    public lista() {
        cabeza = null;
        cola = null;
        actual = null;
    }

    // Agregar una cancion al inicio
    public void agregarInicio(cancion nuevaCancion) {

        nodo nuevo = new nodo(nuevaCancion);

        if (cabeza == null) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            nuevo.siguiente = cabeza;
            cabeza = nuevo;
        }

        System.out.println("Cancion agregada al inicio correctamente.");
    }

    // Agregar una cancion al final
    public void agregarFinal(cancion nuevaCancion) {

        nodo nuevo = new nodo(nuevaCancion);

        if (cabeza == null) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            cola.siguiente = nuevo;
            cola = nuevo;
        }

        System.out.println("Cancion agregada al final correctamente.");
    }

    // Insertar una cancion en una posicion especifica
    public void insertarPosicion(cancion nuevaCancion, int posicion) {

        if (posicion < 1) {
            System.out.println("Posicion no valida.");
            return;
        }

        if (posicion == 1) {
            agregarInicio(nuevaCancion);
            return;
        }

        nodo nuevo = new nodo(nuevaCancion);
        nodo auxiliar = cabeza;
        int contador = 1;

        while (auxiliar != null && contador < posicion - 1) {
            auxiliar = auxiliar.siguiente;
            contador++;
        }

        if (auxiliar == null) {
            System.out.println("La posicion no existe.");
            return;
        }

        nuevo.siguiente = auxiliar.siguiente;
        auxiliar.siguiente = nuevo;

        if (nuevo.siguiente == null) {
            cola = nuevo;
        }

        System.out.println("Cancion insertada en la posicion " + posicion);
    }

    // Insertar una cancion despues de otra usando su ID
    public void insertarDespuesDeId(cancion nuevaCancion, int id) {

        nodo auxiliar = cabeza;

        while (auxiliar != null && auxiliar.dato.getId() != id) {
            auxiliar = auxiliar.siguiente;
        }

        if (auxiliar == null) {
            System.out.println("No se encontro la cancion con ese ID.");
            return;
        }

        nodo nuevo = new nodo(nuevaCancion);

        nuevo.siguiente = auxiliar.siguiente;
        auxiliar.siguiente = nuevo;

        if (auxiliar == cola) {
            cola = nuevo;
        }

        System.out.println("Cancion insertada correctamente.");
    }

    // Mostrar todas las canciones
    public void mostrarLista() {

        if (cabeza == null) {
            System.out.println("La playlist esta vacia.");
            return;
        }

        nodo auxiliar = cabeza;
        int posicion = 1;

        System.out.println("\n===== MI PLAYLIST =====");

        while (auxiliar != null) {
            System.out.println("Posicion " + posicion + ": " + auxiliar.dato);
            auxiliar = auxiliar.siguiente;
            posicion++;
        }
    }

    // Buscar canciones por titulo
    public void buscarTitulo(String titulo) {

        nodo auxiliar = cabeza;
        int posicion = 1;
        boolean encontrado = false;

        while (auxiliar != null) {

            if (auxiliar.dato.getTitulo().equalsIgnoreCase(titulo)) {
                System.out.println("Cancion encontrada en posicion " + posicion);
                System.out.println(auxiliar.dato);
                encontrado = true;
            }

            auxiliar = auxiliar.siguiente;
            posicion++;
        }

        if (!encontrado) {
            System.out.println("No se encontro la cancion.");
        }
    }

    // Buscar canciones por artista
    public void buscarArtista(String artista) {

        nodo auxiliar = cabeza;
        int posicion = 1;
        boolean encontrado = false;

        while (auxiliar != null) {

            if (auxiliar.dato.getArtista().equalsIgnoreCase(artista)) {
                System.out.println("Cancion encontrada en posicion " + posicion);
                System.out.println(auxiliar.dato);
                encontrado = true;
            }

            auxiliar = auxiliar.siguiente;
            posicion++;
        }

        if (!encontrado) {
            System.out.println("No se encontraron canciones de ese artista.");
        }
    }

    // Eliminar una cancion por ID
    public void eliminarId(int id) {

        if (cabeza == null) {
            System.out.println("La playlist esta vacia.");
            return;
        }

        nodo anterior = null;
        nodo auxiliar = cabeza;

        while (auxiliar != null && auxiliar.dato.getId() != id) {
            anterior = auxiliar;
            auxiliar = auxiliar.siguiente;
        }

        if (auxiliar == null) {
            System.out.println("No se encontro la cancion.");
            return;
        }

        if (anterior == null) {
            cabeza = auxiliar.siguiente;
        } else {
            anterior.siguiente = auxiliar.siguiente;
        }

        if (auxiliar == cola) {
            cola = anterior;
        }

        if (actual == auxiliar) {
            actual = auxiliar.siguiente;
        }

        if (cabeza == null) {
            cola = null;
            actual = null;
        }

        System.out.println("Cancion eliminada correctamente.");
    }

    // Eliminar una cancion por titulo
    public void eliminarTitulo(String titulo) {

        if (cabeza == null) {
            System.out.println("La playlist esta vacia.");
            return;
        }

        nodo anterior = null;
        nodo auxiliar = cabeza;

        while (auxiliar != null &&
                !auxiliar.dato.getTitulo().equalsIgnoreCase(titulo)) {

            anterior = auxiliar;
            auxiliar = auxiliar.siguiente;
        }

        if (auxiliar == null) {
            System.out.println("No se encontro la cancion.");
            return;
        }

        if (anterior == null) {
            cabeza = auxiliar.siguiente;
        } else {
            anterior.siguiente = auxiliar.siguiente;
        }

        if (auxiliar == cola) {
            cola = anterior;
        }

        if (actual == auxiliar) {
            actual = auxiliar.siguiente;
        }

        if (cabeza == null) {
            cola = null;
            actual = null;
        }

        System.out.println("Cancion eliminada correctamente.");
    }

    // Avanzar a la siguiente cancion
    public void reproducirSiguiente() {

        if (cabeza == null) {
            System.out.println("La playlist esta vacia.");
            return;
        }

        if (actual == null) {
            actual = cabeza;
        } else {
            actual = actual.siguiente;
        }

        if (actual == null) {
            System.out.println("No hay mas canciones en la playlist.");
            return;
        }

        System.out.println("\n===== REPRODUCIENDO =====");
        System.out.println(actual.dato);
    }

    // Calcular la duracion total de la playlist
    public void mostrarDuracionTotal() {

        nodo auxiliar = cabeza;
        int total = 0;

        while (auxiliar != null) {
            total += auxiliar.dato.getDuracionSegundos();
            auxiliar = auxiliar.siguiente;
        }

        int minutos = total / 60;
        int segundos = total % 60;

        System.out.println("Duracion total: " + minutos +
                " minutos y " + segundos + " segundos.");
    }
}
