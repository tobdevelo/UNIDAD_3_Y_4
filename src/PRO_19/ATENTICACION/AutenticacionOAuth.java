package PRO_19.ATENTICACION;
// Clase que implementa la autenticación OAuth externa como faceebook, google, etc.
public class AutenticacionOAuth implements ServicioAutenticacion {
    
    @Override
    public boolean autenticarUsuario(String usuario, String contrasena) {
        // Lógica de autenticación OAuth
        System.out.println("Autenticando usuario " + usuario + " mediante OAuth.");
        return true;
    }

    // este clase implementa la interfaz ServicioAutenticacion
    // por lo tanto, debe proporcionar una implementación concreta del método autenticarUsuario
    // que en este caso simula la autenticación OAuth imprimiendo un mensaje en la consola.
    // conviertiendo la abstraccion en algo concreto, es decir, definiendo que hacer en el metodo.

    
}
