package PRO_17.FIGURA;

public class PruebaFigura {
    public static void main(String[] args) {
        Circulo circulo = new Circulo(5);
        Rectangulo rectangulo = new Rectangulo(4, 6);

        CaluladoraDeArea calculadora = new CaluladoraDeArea();

        calculadora.imprimirArea(circulo);      // El área de la figura es: 78.53981633974483
        calculadora.imprimirArea(rectangulo);   // El área de la figura es: 24.0
    }
    // Aquí se demuestra el principio de sustitución de Liskov
    // ya que tanto Circulo como Rectangulo son subclases de Figura
    // y pueden ser utilizadas indistintamente en el método imprimirArea
    
    
}
