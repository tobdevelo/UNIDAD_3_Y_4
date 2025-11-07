package PRO_15.USUARIO;

public class AuteunticacionService {
    public boolean autenticar(Usuario usuario, String contrasena){
        return usuario.getPassword().equals(contrasena);
    }
    //esta clase cumple con el principio de responsabilidad unica
    // ya que solo se encarga de la autenticacion de usuarios.
    
}
