package PRO_15.LIBRO;

public class Libro {
    private String titulo;
    private String autor;

    public Libro(){
        this.titulo = "Desconocido";
        this.autor = "Desconocido";         
    }
    public Libro(String titulo, String autor){
        this.titulo = titulo;
        this.autor = autor;         
    }
    // getters y setters se usan para acceder a los atributos privados
    public String getAutor() {
        return autor;
    }   
    public String getTitulo() {
        return titulo;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    //esta clase cumple con el principio de responsabilidad unica
    // ya que solo se encarga de manejar los atributos del libro
    //es decir, titulo y autor.
    // los metodos de generar informe y guardar en archivo
    // han sido movidos a otras clases.
    
}
