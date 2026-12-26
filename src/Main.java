public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca("Biblioteca Central");

        Libro libro1 = new Libro("Cien anios de soledad", "Gabriel Garcia Marquez", 471);
        Libro libro2 = new Libro("El principito", "Antoine de Saint-Exupery", 96);
        Libro libro3 = new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", 863);

        // Prueba 1: Agregar 3 libros y contar
        biblioteca.agregarLibro(libro1);
        biblioteca.agregarLibro(libro2);
        biblioteca.agregarLibro(libro3);
        System.out.println("Prueba 1 - Total de libros tras agregar 3: " + biblioteca.contarLibros());

        // Prueba 2: Prestar uno y mostrar los disponibles
        libro2.prestar();
        System.out.println("\nPrueba 2 - Despues de prestar '" + libro2.getTitulo() + "':");
        biblioteca.mostrarDisponibles();

        // Prueba 3: Intentar agregar null
        System.out.println("\nPrueba 3 - Intentar agregar null:");
        biblioteca.agregarLibro(null);
        System.out.println("Total de libros tras intentar agregar null: " + biblioteca.contarLibros());

        // Prueba 4: Intentar modificar la lista desde fuera
        System.out.println("\nPrueba 4 - Intentar modificar getLibros() desde fuera:");
        try {
            biblioteca.getLibros().add(new Libro("Libro intruso", "Autor X", 100));
        } catch (UnsupportedOperationException e) {
            System.out.println("Excepcion capturada: " + e.getClass().getSimpleName()
                    + " (La lista esta protegida y no se puede modificar externamente).");
        }
    }
}