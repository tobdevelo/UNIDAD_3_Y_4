package PRO_17.TRANSPORTE;

public class Conductor {
    
    // Este método espera el "Padre"
    public void iniciarViaje(Transporte vehiculo) {
        System.out.println("Iniciando viaje...");
        // No importa si es Bici o Coche, podemos llamar a mover()
        // sin que el programa falle. 
        vehiculo.mover();
    }
}
// Aplico el principio de sustitución de Liskov
// ya que Conductor puede trabajar con cualquier subclase de Transporte
// sin alterar el comportamiento esperado.
