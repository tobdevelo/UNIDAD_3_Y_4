package PRO_18.MANTENIMIENTO;

public class TecnicoReparador implements Reparador{
    
    @Override
    public void realizarReparacion() {
        System.out.println("Reparacion realizada por TecnicoReparador.");
    }
}
