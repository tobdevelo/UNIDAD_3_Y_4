package PRO_15.PRODUCTO;

public class ProductoMal {
    private String nombre;  
    private double precioBase;

    public ProductoMal(){
        this.nombre = "Desconocido";
        this.precioBase = 0.0;         
    }
    public ProductoMal(String nombre, double precioBase){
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

    // calcular precio con impuesto no se cumple el principio de responsabilidad unica
    public double calcularPrecioConIva(double iva){
        return this.precioBase + (this.precioBase * iva);
    }
    // Responsabilidad: logica de presentacion/inpresion
    public void generarEtiqueta(){
System.out.println("-----Etiqueta------");    
System.out.println("Producto: " + this.nombre);
System.out.println("Precio Base: " + this.precioBase);
System.out.println("------------------");
}
//no se cumple el principio de responsabilidad unica
// ya que esta clase maneja tanto la logica del producto    
// como la logica de presentacion/impresion
}
