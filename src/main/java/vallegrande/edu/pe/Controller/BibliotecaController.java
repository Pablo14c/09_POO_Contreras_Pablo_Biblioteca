package vallegrande.edu.pe.Controller;

import vallegrande.edu.pe.Model.Libro;
import vallegrande.edu.pe.Model.Autor;

import java.util.ArrayList;

public class BibliotecaController {

    private ArrayList<Libro> libros;
    private ArrayList<Autor> autores;

    public BibliotecaController() {
        libros = new ArrayList<>();
        autores = new ArrayList<>();
    }

    // --- MÉTODOS DE LIBROS ---
    public void agregarLibro(Libro libro) {
        libros.add(libro);
        System.out.println("Libro registrado correctamente");
    }

    public void listarLibros() {
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados");
            return;
        }
        System.out.println("LISTA DE LIBROS");
        for (Libro libro : libros) {
            libro.mostrarLibro();
        }
    }

    public void buscarLibro(String criterio) {
        boolean encontrado = false;
        String texto = criterio.toLowerCase();
        for (Libro libro : libros) {
            if (libro.getTitulo().toLowerCase().contains(texto) ||
                    libro.getAutor().toLowerCase().contains(texto)) {
                libro.mostrarLibro();
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontro ningun libro");
        }
    }

    // --- MÉTODOS DE AUTORES ---
    public void agregarAutor(Autor autor) {
        autores.add(autor);
        System.out.println("Autor registrado correctamente");
    }

    public void listarAutores() {
        if (autores.isEmpty()) {
            System.out.println("No hay autores registrados");
            return;
        }
        System.out.println("LISTA DE AUTORES");
        for (Autor autor : autores) {
            autor.mostrarAutor();
        }
    }
}