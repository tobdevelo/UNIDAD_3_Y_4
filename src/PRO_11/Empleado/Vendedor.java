package PRO_11.Empleado;

public class Vendedor extends Empleado {
    private double salarioBase;
    private double comisionPorVenta;
    private int numeroDeVentas;

    public Vendedor(){

    }
    public Vendedor(String nombre, double salarioBase, double comisionPorVenta, int numeroDeVentas){
        super(nombre);
        this.salarioBase = salarioBase;
        this.comisionPorVenta = comisionPorVenta;
        this.numeroDeVentas = numeroDeVentas; 
    }

@Override
public double calcularSalario(){
    return salarioBase + (this.comisionPorVenta * this.numeroDeVentas);
}
    
}
