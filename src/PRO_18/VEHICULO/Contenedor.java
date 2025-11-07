package PRO_18.VEHICULO;

public class Contenedor  implements Cargable {
    @Override
    public void cargarMercancias() {
        System.out.println("Cargando mercancías en el contenedor.");
    }

    @Override
    public void descargarMercancias() {
        System.out.println("Descargando mercancías del contenedor.");
    }
    
}
