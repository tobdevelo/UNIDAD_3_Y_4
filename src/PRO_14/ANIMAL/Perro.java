package PRO_14.ANIMAL;

public class Perro extends Animal {
    private String nombre;  
    public Perro() {
        // Constructor del perro
    }
    public Perro(String nombre) {
        this.nombre=nombre;// Constructor con nombre
    }
    public void ladrar() {
        System.out.println("El perro está ladrando: Guau Guau");
    }
    @Override
    public void hacerSonido() {
        
    }
    
}
