package PRO_15.PRODUCTO;

public class Producto {
    private String nombre;  
    private double precioBase;

    public Producto(){
        this.nombre = "Desconocido";
        this.precioBase = 0.0;         
    }
    public Producto(String nombre, double precioBase){
        this.nombre = nombre;
        this.precioBase = precioBase;         
    }

    // getters y setters se usan para acceder a los atributos privados
    public String getNombre() {
        return nombre;
    }   
    public double getPrecioBase() {
        return precioBase;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }
    //aqui la clase cumple con el principio de responsabilidad unica
    // ya que solo se encarga de manejar los atributos del producto

    
}
