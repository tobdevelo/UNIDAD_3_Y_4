package PRO_14.VEHICULO;

public class Bicicleta extends Vehiculo {
    private String tipo;

    public Bicicleta(String tipo) {
        this.tipo = tipo;
    }

    public void mostrarInfo() {
        System.out.println("Tipo de bicicleta: " + tipo);
    }

    @Override
    public void mover() {
        System.out.println("La bicicleta de tipo " + tipo + " se está moviendo");
    }
    
}
