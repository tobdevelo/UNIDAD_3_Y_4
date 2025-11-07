package PRO_17.FIGURA;

public class Rectangulo extends Figura {
    private double ancho;
    private double alto;

    public Rectangulo(double ancho, double alto) {
        this.ancho = ancho;
        this.alto = alto;
    }
    public double getAlto() {
        return alto;
    }
    public double getAncho() {
        return ancho;
    }
    void setAlto(double alto) {
        this.alto = alto;
    }   
    void setAncho(double ancho) {
        this.ancho = ancho;
    }   
    //los metodos get y set son propios de Rectangulo
    //ya que manejan los atributos privados de la clase
    //no violan el principio liskov porque no afectan
    //el comportamiento esperado de la clase base Figura    

    @Override
    public double calcularArea() {
        return ancho * alto;
    }
    
}
