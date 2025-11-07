package PRO_11.Figura;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
     
        Scanner scanner = new Scanner(System.in);

        System.out.println("introducuce el radio del circulo: ");
        double radio = scanner.nextDouble();
      
        System.out.println("digite la medida de la base ");
        double base = scanner.nextDouble();
      
        System.out.println("digite la medida de la altura");
        double altura = scanner.nextDouble();

        Figura miRectangulo = new Rectangulo(altura,base);
        miRectangulo.calcularArea();
        
        Figura miCirculo = new Circulo(radio);
        miCirculo.mostrarArea();

        //Figura miFigura = new Figura(); // No se puede instanciar una clase abstracta 
        
      
        scanner.close();
    }
    
}
