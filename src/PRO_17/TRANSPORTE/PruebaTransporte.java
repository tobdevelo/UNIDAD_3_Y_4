package PRO_17.TRANSPORTE;

public class PruebaTransporte {
    public static void main(String[] args) {
Conductor conductor = new Conductor();

Transporte miBici = new Bicicleta();
Transporte miCoche = new Coche();

//Prueba de sustitución 1
conductor.iniciarViaje(miBici);

//Prueba de sustitución 2
conductor.iniciarViaje(miCoche);
}
// Aplico el principio de sustitución de Liskov
// ya que PruebaTransporte puede trabajar con cualquier subclase de Transporte
// sin alterar el comportamiento esperado.
    
}
