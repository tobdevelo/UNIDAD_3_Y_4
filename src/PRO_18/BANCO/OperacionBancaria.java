package PRO_18.BANCO;

public interface OperacionBancaria {
    void realizartranferencia(double cantidad);
    void realizarRetiro(double cantidad);
    void pagarFactura(String servicio, double monto);
    // esta interfaz define operaciones bancarias comunes
    // pero vemos que rompe el principio de segregacion de interfaces
    // ya que no todas las clases que implementen esta interfaz 
    // necesitaran implementar todos los metodos definidos aqui.
    // por ejemplo, una clase que solo maneje transferencias    
    // no deberia verse obligada a implementar los metodos de retiro y pago de facturas.
    //deberia dividirse en interfaces mas pequeñas y específicas
}
