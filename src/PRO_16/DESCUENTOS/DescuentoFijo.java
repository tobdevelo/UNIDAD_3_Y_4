package PRO_16.DESCUENTOS;

public class DescuentoFijo extends Descuento {
    private double montoFijo;

    public DescuentoFijo(double montoFijo) {
        this.montoFijo = montoFijo;
    }
@Override
    public double aplicar(double precio) {
        return precio - montoFijo;
    }
    
}
