public class Main {
    public static void main(String[] args) {
        // 1. Prueba de Bicicleta y Rueda
        Rueda rDelantera = new Rueda(29.0);
        Rueda rTrasera = new Rueda(29.0);
        Bicicleta miBici = new Bicicleta("Orbea", rDelantera, rTrasera);
        miBici.mostrarInfo();

        System.out.println("--------------------------------------------------");

        // 2. Prueba de Biblioteca y Libro
        Biblioteca miBiblioteca = new Biblioteca("Biblioteca Central");

        // Añadimos 6 libros para probar el límite del array de 5
        for (int i = 1; i <= 6; i++) {
            Libro libro = new Libro("Libro Número " + i);
            boolean agregado = miBiblioteca.agregarLibro(libro);

            if (agregado) {
                System.out.println("Agregado: " + libro.getTitulo());
            } else {
                System.out.println("Error: No se pudo agregar '" + libro.getTitulo() + "' (biblioteca llena).");
            }
        }

        System.out.println("--------------------------------------------------");
        miBiblioteca.mostrarLibros();
    }
}
