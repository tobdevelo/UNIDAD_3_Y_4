package PRO_15.PRODUCTO;

public class EtiquetaService {
    
    public void generarEtiqueta(Producto producto){
        System.out.println("-----Etiqueta------");    
        System.out.println("Producto: " + producto.getNombre());
        System.out.println("Precio Base: " + producto.getPrecioBase());
        System.out.println("------------------");
    }
    //esta clase cumple con el principio de responsabilidad unica
    // ya que solo se encarga de generar etiquetas para productos.
    
}
