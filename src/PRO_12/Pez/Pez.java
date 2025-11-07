package PRO_12.Pez;

public class Pez implements Respirador, Nadador {
    @Override
    public void respirar() {
        System.out.println("El pez está respirando.");
    }

    @Override
    public void nadar() {
        System.out.println("El pez está nadando.");
    }
    
}
