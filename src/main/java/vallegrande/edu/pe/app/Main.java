package vallegrande.edu.pe.app;

import vallegrande.edu.pe.Controller.BibliotecaController;
import vallegrande.edu.pe.Model.Libro;
import vallegrande.edu.pe.Model.Autor;
import vallegrande.edu.pe.view.BibliuotecaView;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BibliuotecaView view = new BibliuotecaView();
        BibliotecaController controller = new BibliotecaController();
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;

        view.mostrarTitulo();

        do {
            view.mostrarMenu();
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer

            // AQUÍ INICIA EL SWITCH
            switch (opcion) {
                case 1:
                    System.out.println("ID:");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Titulo:");
                    String titulo = scanner.nextLine();
                    System.out.println("Autor:");
                    String autor = scanner.nextLine();
                    System.out.println("Año:");
                    int anio = scanner.nextInt();
                    scanner.nextLine();

                    if (titulo.isEmpty() || autor.isEmpty() || anio <= 0) {
                        System.out.println("Datos no validos");
                    } else {
                        Libro libro = new Libro(id, titulo, autor, anio);
                        controller.agregarLibro(libro);
                    }
                    break;

                case 2:
                    controller.listarLibros();
                    break;

                case 3:
                    System.out.println("Ingrese Titulo o Autor:");
                    String criterio = scanner.nextLine();
                    controller.buscarLibro(criterio);
                    break;

                case 4: // REGISTRAR AUTOR
                    System.out.println("ID:");
                    int idAutor = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Nombre del Autor:");
                    String nombreAutor = scanner.nextLine();

                    if (nombreAutor.trim().isEmpty()) {
                        System.out.println("No puede estar vacio.");
                    } else {
                        Autor nuevoAutor = new Autor(idAutor, nombreAutor);
                        controller.agregarAutor(nuevoAutor);
                    }
                    break;

                case 5: // LISTAR AUTORES
                    controller.listarAutores();
                    break;

                case 6: // SALIR
                    System.out.println("Hasta luego.");
                    break;

                default:
                    System.out.println("Opcion no valida");
            } // AQUÍ TERMINA EL SWITCH

        } while (opcion != 6); // Se repite hasta presionar 6

        scanner.close();
    }
}