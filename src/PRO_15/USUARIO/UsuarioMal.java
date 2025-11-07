package PRO_15.USUARIO;
//la clase usuario no deberia saber como autenticarse a si misma
public class UsuarioMal {
    private String nombre;
    private String password; // atributo innecesario para este ejemplo

    public UsuarioMal(String nombre, String password) {
        this.nombre = nombre;
        this.password = password;
    }

    //metodos getters y setters
    public String getNombre() {
        return nombre;
    }               
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    //metodo de autenticacion, no cumple con el principio de responsabilidad unica
    public boolean autenticar(String passwordIngresado) {
        //logica de autenticacion
        return this.password.equals(passwordIngresado);
    }

    //validacion de usuario, no cumple con el principio de responsabilidad unica
    public boolean ValidarDatos() {
        //logica de validacion
        return this.nombre != null && !this.nombre.isEmpty() && this.password != null && !this.password.isEmpty();
    }
    //esta clase maneja tanto la logica de usuario
    // como la logica de autenticacion y validacion
}
