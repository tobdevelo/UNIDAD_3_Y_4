package PRO_11.Empleado;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
     
        Scanner scanner = new Scanner(System.in);

        System.out.println("introducuce el nommbre del empleado: ");
        String nombre = scanner.nextLine();
      
        System.out.println("digite el valor del bono ");
        double bono = scanner.nextDouble();
      
        System.out.println("digite el valor de su salario base");
        double salarioBase = scanner.nextDouble();

        Empleado miGerente = new Gerente(nombre,bono, salarioBase);
        miGerente.mostrarDetalles();
        
        
     
        scanner.close();
    }
}