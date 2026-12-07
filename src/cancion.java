public class cancion {
        // Datos que tendrá cada canción
        private int id;
        private String titulo;
        private String artista;
        private int duracionSegundos;

        // Constructor para crear una canción
        public cancion(int id, String titulo, String artista, int duracionSegundos) {
            this.id = id;
            this.titulo = titulo;
            this.artista = artista;
            this.duracionSegundos = duracionSegundos;
        }

        // Métodos para obtener los datos
        public int getId() {
            return id;
        }

        public String getTitulo() {
            return titulo;
        }

        public String getArtista() {
            return artista;
        }

        public int getDuracionSegundos() {
            return duracionSegundos;
        }

        // Métodos para modificar los datos
        public void setTitulo(String titulo) {
            this.titulo = titulo;
        }

        public void setArtista(String artista) {
            this.artista = artista;
        }

        public void setDuracionSegundos(int duracionSegundos) {
            this.duracionSegundos = duracionSegundos;
        }

        // Mostrar la información de la canción
        @Override
        public String toString() {
            return "ID: " + id +
                    " | Título: " + titulo +
                    " | Artista: " + artista +
                    " | Duración: " + duracionSegundos + " segundos";
        }
    }
    
