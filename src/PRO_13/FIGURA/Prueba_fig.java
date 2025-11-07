package PRO_13.FIGURA;

public class Prueba_fig {
    public static void main(String[] args) {
        Figura miRectangulo = new Rectangulo(5, 10);
        Figura miTriangulo = new Triangulo(4, 8);
        miRectangulo.mostrarArea();
        System.out.println("Área del rectángulo: " + miRectangulo.calcularArea());
        System.out.println("-------------------------");
        miTriangulo.mostrarArea();
        System.out.println("Área del triángulo: " + miTriangulo.calcularArea());
    }
}
