package PRO_17.TRANSPORTE;

public abstract class Transporte {
    // Todos los transportes se pueden mover, aunque sea de formas distintas.
    public abstract void mover();
}
    
    // Esta clase cumple con el principio de sustitución de Liskov
    // ya que cualquier subclase de Transporte puede ser utilizada
    // en lugar de Transporte sin alterar el comportamiento esperado.   
