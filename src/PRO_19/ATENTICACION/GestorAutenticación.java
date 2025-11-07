package PRO_19.ATENTICACION;
// depende de la interfaz ServicioAutenticacion y no de clases concretas
// esto permite cambiar facilmente el metodo de autenticacion sin afectar al gestor
// aplicando el principio de inversion de dependencias
// ya que GestorAutenticación depende de la abstracción (interfaz) y no de implementaciones concretas.
// el gestor puede trabajar con cualquier implementación de ServicioAutenticacion
// como AutenticacionLocal o AutenticacionOAuth sin necesidad de modificar su código.
// esto mejora la flexibilidad y mantenibilidad del sistema.
// ademas, cumple con el principio de segregacion de interfaces
// ya que la interfaz ServicioAutenticacion es específica y no obliga a las clases a implementar

public class GestorAutenticación {
    private ServicioAutenticacion servicioAutenticacion; // dependencia de la abstracción
// y no de clases concretas
// aqui se inyecta la dependencia a través del constructor
    public GestorAutenticación(ServicioAutenticacion servicioAutenticacion) {
        this.servicioAutenticacion = servicioAutenticacion;
    }
// metodo que utiliza el servicio de autenticacion para iniciar sesion
// el gestor no sabe ni le importa cómo se realiza la autenticación
// solo sabe que puede llamar al método autenticarUsuario de la interfaz
// ServicioAutenticacion
    public void IniciarSesion(String usuario, String contrasena) {
        if (servicioAutenticacion.autenticarUsuario(usuario, contrasena)) {
            System.out.println("Inicio de sesión exitoso para el usuario: " + usuario);
        } else {
            System.out.println("Error de autenticación para el usuario: " + usuario);
        }
    }
    // esta clase cumple con el principio de inversion de dependencias
    // ya que depende de la abstracción (interfaz ServicioAutenticacion)
    // y no de implementaciones concretas.

}
