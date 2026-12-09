public class Biblioteca {
    private String nombre;
    private Libro[] libros;
    private int contador;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.libros = new Libro[5]; // Capacidad máxima de 5 libros
        this.contador = 0;
    }

    public boolean agregarLibro(Libro libro) {
        if (contador < libros.length) {
            libros[contador] = libro;
            contador++;
            return true;
        }
        return false; // El array está lleno
    }

    public void mostrarLibros() {
        System.out.println("Libros en la biblioteca '" + nombre + "':");
        for (int i = 0; i < contador; i++) {
            System.out.println("- " + libros[i].getTitulo());
        }
    }
}
