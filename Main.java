import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Biblioteca biblioteca = new Biblioteca();

        biblioteca.agregarLibro(new Libro("001", "Ghothic Doll"));
        biblioteca.agregarLibro(new Libro("002", "Alicia en el Pais de las Maravillas"));
        biblioteca.agregarLibro(new Libro("003", "Los juegos del Hambre  "));

        int opcion = 0;

        while (opcion != 5) {

            System.out.println("\n***** BIBLIOTECA ***** ");
            System.out.println("1. Consultar libro");
            System.out.println("2. Prestar libro");
            System.out.println("3. Devolver libro");
            System.out.println("4. Verificar inventario");
            System.out.println("5. Salir");
            System.out.print("Opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    System.out.print("ISBN: ");
                    String isbnConsulta = sc.nextLine();

                    biblioteca.consultarLibro(isbnConsulta);

                    break;

                case 2:

                    System.out.print("ISBN: ");
                    String isbnPrestamo = sc.nextLine();

                    biblioteca.prestarLibro(isbnPrestamo);

                    break;

                case 3:

                    System.out.print("ISBN: ");
                    String isbnDevolucion = sc.nextLine();

                    System.out.print("Fecha límite (AAAA-MM-DD): ");
                    String fechaTexto = sc.nextLine();

                    LocalDate fechaLimite = LocalDate.parse(fechaTexto);

                    biblioteca.devolverLibro(isbnDevolucion, fechaLimite);

                    break;

                case 4:

                    biblioteca.verificarInventario();

                    break;

                case 5:

                    System.out.println("Programa terminado");

                    break;

                default:

                    System.out.println("Opción inválida");
            }
        }
    }
}