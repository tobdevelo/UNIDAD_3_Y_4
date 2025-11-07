package PRO_17.TRANSPORTE;

public class Coche extends Transporte {
    @Override
    public void mover() {
        System.out.println("El coche se mueve conduciendo.");
    }
    // Aplico el principio de sustitución de Liskov
    // ya que Coche es una subclase de Transporte y   
    // puede ser utilizada en cualquier lugar donde se espere un Transporte.    
        
}
