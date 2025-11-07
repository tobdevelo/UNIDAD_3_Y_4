package PRO_14.FIGURA;
public class Circulo  extends Figura {
    private double radio; 

    public Circulo(){

    }
    public Circulo(double radio){
        this.radio=radio;
    }
 @Override
 public void calcularArea(){
    double area = Math.PI * radio * radio;
    System.out.println("El area del Circulo es: " + area);
 }    
}
