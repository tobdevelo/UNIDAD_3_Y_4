package PRO_18.VEHICULO;

public class Coche implements Conducible {
    @Override
    public void conducir() {
        System.out.println("Conduciendo el coche.");
    }

    @Override
    public void frenar() {
        System.out.println("Frenando el coche.");
    }
}
