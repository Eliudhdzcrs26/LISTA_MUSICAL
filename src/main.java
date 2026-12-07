
import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Creamos nuestra lista de reproduccion
        lista playlist = new lista();

        int opcion;

        do {

            System.out.println("\n================================");
            System.out.println("     LISTA DE REPRODUCCIÓN MUSICAL");
            System.out.println("================================");
            System.out.println("1. Agregar cancion al inicio");
            System.out.println("2. Agregar cancion al final");
            System.out.println("3. Insertar cancion en una posicion");
            System.out.println("4. Insertar despues de otra cancion");
            System.out.println("5. Mostrar playlist");
            System.out.println("6. Buscar cancion por titulo");
            System.out.println("7. Buscar canciones por artista");
            System.out.println("8. Eliminar cancion por ID");
            System.out.println("9. Eliminar cancion por titulo");
            System.out.println("10. Reproducir siguiente cancion");
            System.out.println("11. Mostrar duracion total");
            System.out.println("12. Salir");
            System.out.println("================================");
            System.out.print("Seleccione una opcion: ");

            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {

                case 1:
                case 2:
                case 3:
                case 4:

                    System.out.print("Ingrese el ID: ");
                    int id = entrada.nextInt();
                    entrada.nextLine();

                    System.out.print("Ingrese el titulo: ");
                    String titulo = entrada.nextLine();

                    System.out.print("Ingrese el artista: ");
                    String artista = entrada.nextLine();

                    System.out.print("Duracion en segundos: ");
                    int duracion = entrada.nextInt();
                    entrada.nextLine();

                    cancion nueva = new cancion(
                            id, titulo, artista, duracion
                    );

                    if (opcion == 1) {
                        playlist.agregarInicio(nueva);

                    } else if (opcion == 2) {
                        playlist.agregarFinal(nueva);

                    } else if (opcion == 3) {
                        System.out.print("Ingrese la posicion: ");
                        int posicion = entrada.nextInt();
                        entrada.nextLine();

                        playlist.insertarPosicion(nueva, posicion);

                    } else {
                        System.out.print("Ingrese el ID de la cancion despues de la cual desea insertar: ");
                        int idAnterior = entrada.nextInt();
                        entrada.nextLine();

                        playlist.insertarDespuesDeId(nueva, idAnterior);
                    }

                    break;

                case 5:

                    playlist.mostrarLista();
                    break;

                case 6:

                    System.out.print("Ingrese el titulo a buscar: ");
                    String tituloBuscar = entrada.nextLine();

                    playlist.buscarTitulo(tituloBuscar);
                    break;

                case 7:

                    System.out.print("Ingrese el nombre del artista: ");
                    String artistaBuscar = entrada.nextLine();

                    playlist.buscarArtista(artistaBuscar);
                    break;

                case 8:

                    System.out.print("Ingrese el ID de la cancion a eliminar: ");
                    int idEliminar = entrada.nextInt();
                    entrada.nextLine();

                    playlist.eliminarId(idEliminar);
                    break;

                case 9:

                    System.out.print("Ingrese el titulo de la cancion a eliminar: ");
                    String tituloEliminar = entrada.nextLine();

                    playlist.eliminarTitulo(tituloEliminar);
                    break;

                case 10:

                    playlist.reproducirSiguiente();
                    break;

                case 11:

                    playlist.mostrarDuracionTotal();
                    break;

                case 12:

                    System.out.println("Gracias por utilizar el gestor de playlist.");
                    break;

                default:

                    System.out.println("Opcion no valida. Intente nuevamente.");
            }

        } while (opcion != 12);

        entrada.close();
    }
}
