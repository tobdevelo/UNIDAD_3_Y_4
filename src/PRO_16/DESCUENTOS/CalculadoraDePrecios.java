package PRO_16.DESCUENTOS;

public class CalculadoraDePrecios {
    public double mostrarPrecioFinal(double precioBase, Descuento descuento){
        return descuento.aplicar(precioBase);
    }
    
}
