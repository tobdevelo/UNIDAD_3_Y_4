package PRO_12.Ave;

public class Ave implements Cantante, Volador {
    @Override
    public void cantar() {
        System.out.println("El ave está cantando.");
    }

    @Override
    public void volar() {
        System.out.println("El ave está volando.");
    }
    
}
