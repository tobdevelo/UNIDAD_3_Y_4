package PRO_19.ATENTICACION;

public class MainAutenticacion {
    public static void main(String[] args) {

        // Aquí podrías crear instancias de GestorAutenticación y probar diferentes métodos de autenticación
    ServicioAutenticacion servicioLocal = new AutenticacionLocal();

    GestorAutenticación gestor1 = new GestorAutenticación(servicioLocal);
    gestor1.IniciarSesion("usuarioLocal", "contrasenaLocal"); //funciona
    gestor1.IniciarSesion("LDOSO", "12345");// falla    

    // Cambiando el método de autenticación a OAuth
    // sin modificar el código del GestorAutenticación
    System.out.println("Cambio de proveedor de autenticación a OAuth");

    ServicioAutenticacion servicioOAuth = new AutenticacionOAuth();
    GestorAutenticación gestor2 = new GestorAutenticación(servicioOAuth);   
    gestor2.IniciarSesion("usuarioOAuth", "contrasenaOAuth"); //funciona
    gestor2.IniciarSesion("LDOSO", "12345");// falla    

    // Esto demuestra la flexibilidad del GestorAutenticación
    // al poder cambiar fácilmente el método de autenticación sin modificar su código.
 //cumple con el principio de inversion de dependencias
 // ya que depende de la abstracción (interfaz ServicioAutenticacion)
 // y no de implementaciones concretas.

    }

    
}
