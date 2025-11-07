package PRO_17.TRANSPORTE;

public class Bicicleta extends Transporte {
    @Override
    public void mover() {
        System.out.println("La bicicleta se mueve pedaleando.");
    }
    // Aplico el principio de sustitución de Liskov
    // ya que Bicicleta es una subclase de Transporte y   
    // puede ser utilizada en cualquier lugar donde se espere un Transporte.
    
}
