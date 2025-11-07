package PRO_17.FIGURA;

public class Circulo extends Figura {
    private double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }
    // Aplico el principio de sustitución de Liskov
    // ya que Circulo es una subclase de Figura y   
    // puede ser utilizada en cualquier lugar donde se espere una Figura.
}
