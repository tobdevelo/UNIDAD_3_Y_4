package PRO_14.PERSONA;

public class Prueba_persona {
    public static void main(String[] args) {
        Persona miPersona = new Persona("VALENTINA");
        Estudiante miEstudiante = new Estudiante("JAIRO", "SISTEMAS");
        Profesor miProfesor = new Profesor("RODRIGO","CIENCIAS");


        miPersona.presentarse();
        miEstudiante.presentarse();
        miProfesor.presentarse();


    }
}
