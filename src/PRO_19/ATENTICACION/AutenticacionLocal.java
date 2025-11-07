package PRO_19.ATENTICACION;

public class AutenticacionLocal implements ServicioAutenticacion {
    @Override
    public boolean autenticarUsuario(String usuario, String contrasena) {
        // Lógica de autenticación local
        System.out.println("Autenticando usuario " + usuario + " de forma local.");
        return true;
    }

    // este clase implementa la interfaz ServicioAutenticacion
    // por lo tanto, debe proporcionar una implementación concreta del método autenticarUsuario
    // que en este caso simula la autenticación local imprimiendo un mensaje en la consola.
    // conviertiendo la abstraccion en algo concreto, es decir, definiendo que hacer en el metodo.
}
