package PRO_11.Empleado;

public class Gerente extends Empleado {
    private double bono;
    private double salarioBase;    

    public Gerente(){

    }
    public Gerente(String nombre, double bono, double salarioBase){
        super(nombre);
        this.bono=bono;
        this.salarioBase=salarioBase;
    } 
@Override
public double calcularSalario(){
    return this.salarioBase + this.bono;

}

}
