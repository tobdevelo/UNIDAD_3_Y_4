package PRO_13.FIGURA;

public abstract class Figura {

    public abstract double calcularArea(); // Método abstracto, es obligatorio su uso en las clases hijas

    public void mostrarArea() {  // Método concreto
        System.out.println("Soy una figura geométrica.");
        
    }
}