package vallegrande.edu.pe.Model;

public class Autor {
    private int id;
    private String nombre;

    public Autor(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void mostrarAutor() {
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("-----------------------------------");
    }
}