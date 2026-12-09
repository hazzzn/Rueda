public class Bicicleta {
    private String marca;
    private Rueda delantera;
    private Rueda trasera;

    public Bicicleta(String marca, Rueda delantera, Rueda trasera) {
        this.marca = marca;
        this.delantera = delantera;
        this.trasera = trasera;
    }

    public void mostrarInfo() {
        System.out.println("Bicicleta marca: " + marca +
                " | Rueda delantera: " + delantera.getDiametro() + "\"" +
                " | Rueda trasera: " + trasera.getDiametro() + "\"");
    }
}
