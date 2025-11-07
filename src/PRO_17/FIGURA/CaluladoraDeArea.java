package PRO_17.FIGURA;

public class CaluladoraDeArea {
    public void imprimirArea(Figura figura) {
        double area = figura.calcularArea();
        System.out.println("El área de la figura es: " + area);
    }
    // Aplico el principio de sustitución de Liskov
    // ya que CaluladoraDeArea puede trabajar con cualquier subclase de Figura  
    //no importa si es un Circulo o un Rectangulo
    
    
}
