package PRO_11.Figura;
public class Circulo extends Figura {
    private double radio;

    public Circulo(){
    }
    
    public Circulo(double radio){
        this.radio= radio;
    }

    @Override
    public double calcularArea(){
        return Math.PI * radio * radio;
    }
}
