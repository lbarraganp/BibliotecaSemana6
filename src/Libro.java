public class Libro {
    private String titulo;
    private String autor;
    private int numPaginas;
    private boolean disponible;

    public Libro(String titulo, String autor, int numPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.numPaginas = numPaginas;
        this.disponible = true;
    }

    public boolean prestar() {
        if (disponible) {
            disponible = false;
            return true;
        }
        return false;
    }

    public void devolver() {
        disponible = true;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getNumPaginas() {
        return numPaginas;
    }

    public boolean isDisponible() {
        return disponible;
    }

    @Override
    public String toString() {
        return titulo + " - " + autor + " (" + numPaginas + " pags.) [" 
               + (disponible ? "Disponible" : "Prestado") + "]";
    }
}