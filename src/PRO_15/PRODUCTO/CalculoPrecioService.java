package PRO_15.PRODUCTO;

public class CalculoPrecioService {

    public double CalcularPrecioConIva( Producto producto, double iva){
        return producto.getPrecioBase() * (1 + iva/100);    
        }
    //esta clase cumple con el principio de responsabilidad unica
    // ya que solo se encarga del calculo del precio con IVA de un producto.
    
}
