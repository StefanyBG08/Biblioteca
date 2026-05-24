import java.time.LocalDate;
import java.util.ArrayList;

public class Biblioteca {

    ArrayList<Libro> libros = new ArrayList<>();

    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    public void consultarLibro(String isbn) {

        for (Libro libro : libros) {

            if (libro.isbn.equals(isbn)) {

                System.out.println("Título: " + libro.titulo);

                if (libro.disponible) {
                    System.out.println("Disponible");
                } else {
                    System.out.println("Prestado");
                }

                return;
            }
        }

        System.out.println("Libro no encontrado");
    }

    public void prestarLibro(String isbn) {

        for (Libro libro : libros) {

            if (libro.isbn.equals(isbn)) {

                if (libro.disponible) {
                    libro.prestar();
                    System.out.println("Libro prestado");
                } else {
                    System.out.println("El libro ya está prestado");
                }

                return;
            }
        }

        System.out.println("Libro no encontrado");
    }

    public void devolverLibro(String isbn, LocalDate fechaLimite) {

        for (Libro libro : libros) {

            if (libro.isbn.equals(isbn)) {

                libro.devolver();

                System.out.println("Libro devuelto");

                if (fechaLimite.isBefore(LocalDate.now())) {
                    System.out.println("MULTA POR RETRASO");
                }

                return;
            }
        }

        System.out.println("Libro no encontrado");
    }

    public void verificarInventario() {

        System.out.println("=== INVENTARIO ===");

        for (Libro libro : libros) {

            System.out.println(
                    libro.isbn + " - " +
                            libro.titulo + " - " +
                            (libro.disponible ? "Disponible" : "Prestado")
            );
        }
    }
}