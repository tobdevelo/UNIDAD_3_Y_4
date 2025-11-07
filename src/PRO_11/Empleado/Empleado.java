package PRO_11.Empleado;

public abstract class  Empleado {
    private String nombre;

    public Empleado(){

    }
    public Empleado(String nombre){
        this.nombre= nombre;
    }

    public abstract double calcularSalario();

    public void mostrarDetalles(){
        System.out.println("El nombre del empleado es" + this.nombre);
        System.out.println("El salario es : $" + calcularSalario());

    }
    
}
