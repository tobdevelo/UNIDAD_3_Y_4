package PRO_11.Figura;

public abstract class Figura{

    public abstract double calcularArea(); // Método abstracto, es obligatorio su uso en las clases hijas

    public void mostrarArea() {  // Método concreto, usa el abstracto personalizado de acuerdo a la figura. 
        double area = calcularArea();
        System.out.println("El area es: " + area);
        
    }
}
