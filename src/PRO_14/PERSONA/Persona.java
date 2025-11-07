package PRO_14.PERSONA;

public abstract class Persona {
    protected String nombre;
    
    public Persona (){
    }
    public Persona(String nombre){
        this.nombre = nombre;
    }

  public abstract void presentarse();
}
