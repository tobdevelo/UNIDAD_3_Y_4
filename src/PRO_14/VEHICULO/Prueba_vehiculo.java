package PRO_14.VEHICULO;

public class Prueba_vehiculo {
    public static void main(String[] args) {
        
        Bicicleta miBicicleta = new Bicicleta("Montaña");
        miBicicleta.mostrarInfo();
        miBicicleta.mover();
        Coche miCoche = new Coche("Toyota", "Corolla"); 
        miCoche.mostrarInfo();
        miCoche.mover();

    }
    
}
