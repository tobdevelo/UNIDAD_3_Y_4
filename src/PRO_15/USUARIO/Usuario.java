package PRO_15.USUARIO;

public class Usuario {
    private String nombre;
    private String password;

    public Usuario(String nombre, String contrasena) {
        this.nombre = nombre;
        this.password = contrasena;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String contrasena) {
        this.password = contrasena;
    }
    
}
