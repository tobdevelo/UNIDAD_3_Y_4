package PRO_14.PERSONA;

public class Profesor extends Persona{
    private String departamento;

    public Profesor (){

    }
    public Profesor (String nombre, String departamento){
        super(nombre);
        this.departamento = departamento;
    }
@Override
public void presentarse(){
    System.out.println("Mi nomrbre es : " + this.nombre);
    System.out.println("Soy profesor del area de : " + this.departamento);
}
}
