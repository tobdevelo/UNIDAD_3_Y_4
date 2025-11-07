package PRO_11.Figura;
public class Rectangulo extends Figura{
    private double base;
    private double altura; 
      
    
public Rectangulo(){

}
public Rectangulo (double lado, double base){
    this.altura = lado;
    this.base = base;
}
@Override
public double calcularArea(){
    return base * altura;
}
    
}
