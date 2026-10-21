public class Libro {
    //Atributos privados para almacenar los datos del libro y del autor
    private String codigo;
    private String titulo;
    private String autor;
    private int ejemplares;
    //Constructor para crear el nuevo objeto Libro con new
    public Libro(String codigo, String titulo, String autor,int ejemplares){
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.ejemplares = ejemplares;
    }
    //Metodos getters para leer y obtener los atributos privados
    public String getCodigo(){
        return codigo;
    }
    public String getTitulo(){
        return titulo;
    }
    public String getAutor(){
        return autor;
    }
    public int getEjemplares(){
        return ejemplares;
    }
    //Metodo setter para modificar la cantidad de ejemplares
    public void setEjemplares(int ejemplares){
        this.ejemplares = ejemplares;
    }
    //Metodo para que al imprimir el objeto, devuelva un texto ordenado
    @Override
    public String toString() {
        return "Código: " + codigo + " | Título: " + titulo + " | Autor: " + autor + " | Ejemplares: " + ejemplares;
    }
}
