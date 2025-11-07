package PRO_15.USUARIO;

public class ValidacionService {
    public boolean validarUsuario(Usuario usuario){
        return usuario.getNombre() != null && !usuario.getNombre().isEmpty();
    }
    //esta clase cumple con el principio de responsabilidad unica
    // ya que solo se encarga de la validacion de usuarios.
    
}
