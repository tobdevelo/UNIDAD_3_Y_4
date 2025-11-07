package PRO_18.MANTENIMIENTO;

public class TecnicoMultifuncion implements Reparador, Limpiador {
    @Override
    public void realizarReparacion() {
        System.out.println("Reparacion realizada por TEcnicoMiltifuncion.");
    }

    @Override
    public void realizarLimpieza() {
        System.out.println("Limpieza realizada por TEcnicoMiltifuncion.");
    }
    // Aqui vemos una buena practica de programacion ya que esta clase implementa dos interfaces separadas
    // una para reparacion (Reparador) y otra para limpieza (Limpiador
    // esto cumple con el principio de responsabilidad unica, ya que cada interfaz tiene una unica responsabilidad
    
    
}
