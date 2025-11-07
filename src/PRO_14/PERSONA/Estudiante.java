package PRO_14.PERSONA;

public class Estudiante extends Persona {
    private String carrera;

    public Estudiante(){
        
    }
    public Estudiante (String nombre,String carrera){
        super(nombre);
        this.carrera=carrera;
    }
@Override
public void presentarse(){
    System.out.println("Mi nombre es: " + this.nombre);
    System.out.println("Estudio : " + this.carrera);
}
}
