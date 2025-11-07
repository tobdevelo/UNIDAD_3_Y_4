package PRO_18.VEHICULO;

public class Camion implements Conducible, Cargable {
    @Override
    public void conducir() {
        System.out.println("Conduciendo el camión.");
    }

    @Override
    public void frenar() {
        System.out.println("Frenando el camión.");
    }

    @Override
    public void cargarMercancias() {
        System.out.println("Cargando mercancías en el camión.");
    }

    @Override
    public void descargarMercancias() {
        System.out.println("Descargando mercancías del camión.");
    }
    
}
