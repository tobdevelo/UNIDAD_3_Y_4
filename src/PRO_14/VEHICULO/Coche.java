package PRO_14.VEHICULO;

public class Coche extends Vehiculo {
    private String marca;
    private String modelo;

    public Coche(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public void mostrarInfo() {
        System.out.println("Marca: " + marca + ", Modelo: " + modelo);
    }
    @Override
    public void mover() {
        System.out.println("El coche " + marca + " " + modelo + " se está moviendo");
    }
    
}
