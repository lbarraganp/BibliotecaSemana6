import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Biblioteca {
    private String nombre;
    private List<Libro> libros;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.libros = new ArrayList<>();
    }

    public void agregarLibro(Libro libro) {
        if (libro != null) {
            libros.add(libro);
        } else {
            System.out.println("Error: No se puede agregar un libro null.");
        }
    }

    public List<Libro> getLibros() {
        return Collections.unmodifiableList(libros);
    }

    public int contarLibros() {
        return libros.size();
    }

    public void mostrarDisponibles() {
        System.out.println("--- Libros disponibles en " + nombre + " ---");
        boolean hayDisponibles = false;
        for (Libro libro : libros) {
            if (libro.isDisponible()) {
                System.out.println("- " + libro);
                hayDisponibles = true;
            }
        }
        if (!hayDisponibles) {
            System.out.println("No hay libros disponibles en este momento.");
        }
    }

    public String getNombre() {
        return nombre;
    }
}