package PRO_18.MANTENIMIENTO;

public interface MantenimineoGordo {
    void realizarReparacion();
    void realizarLimpieza();
// aqui vemos una mala practica de programacion ya que no tiene sentido que una interfaz de mantenimiento gordo 
// tenga un metodo para realizar limpieza
// esto viola el principio de responsabilidad unica, ya que una interfaz debe tener una unica responsabilidad
// en este caso, la interfaz deberia estar dividida en dos interfaces separadas:
// una para mantenimiento (realizarReparacion) y otra para limpieza (realizarLimpieza)
        
}
