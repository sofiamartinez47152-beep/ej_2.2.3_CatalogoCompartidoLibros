import java.util.ArrayList;
import java.util.List;

public class CatalogoBiblioteca {
    //Atributo estático privado que almacena la única instancia
    private static CatalogoBiblioteca instanciaUnica;
    //Estructura privada que almacena todos los objetos 'Libro' agregados
    private List<Libro> libros;
    //Constructor privado para evitar que usen 'new CatalogoBiblioteca()' afuera
    private CatalogoBiblioteca(){
        //Inicializamos la lista vacía al momento de crear la única instancia
        this.libros = new ArrayList<>();
        System.out.println("\nCatálogo Compartido de Libros inicializado.");
    }
    //Metodo estático de acceso público
    public static CatalogoBiblioteca getInstance(){
        //Si la instancia es nula nadie la creó todavía
        if(instanciaUnica == null){
            //Se crea por primera vez
            instanciaUnica = new CatalogoBiblioteca();
        }
        //Devolvemos la instancia que se creo recientemente o que ya estaba creada antes.
        return instanciaUnica;
    }
    //Metodo para agregar un libro aplicando validaciones estrictas de negocio.
    public boolean agregarLibro(String codigo, String titulo, String autor, int ejemplares) {
        //Validación 1: Comprueba si el título o el código están vacíos, nulos o formados solo por espacios
        if(titulo == null || titulo.trim().isEmpty() || codigo == null || codigo.trim().isEmpty()) {
            System.out.println("Error: El código y el título no pueden estar vacíos.");
            return false; //Retorna falso indicando que la operación falló
        }
        //Validación 2: Comprueba que la cantidad de ejemplares no sea un número negativo
        if(ejemplares < 0) {
            System.out.println("Error: La cantidad de ejemplares no puede ser negativa.");
            return false; //Retorna falso porque el dato es inválido.
        }
        //Validación 3: Recorre la lista para verificar que el código único no esté repetido
        for(Libro l : libros) {
            if(l.getCodigo().equalsIgnoreCase(codigo)) { //Compara ignorando mayúsculas y minúsculas.
                System.out.println("Error: Ya existe un libro registrado con el código [" + codigo + "].");
                return false; //Retorna falso si el código ya existe en el catálogo
            }
        }
        //Si pasa todas las validaciones de seguridad, crea el nuevo objeto Libro
        Libro nuevoLibro = new Libro(codigo, titulo, autor, ejemplares);
        libros.add(nuevoLibro);
        System.out.println("Libro agregado exitosamente al catálogo.");
        return true; //Retorna verdadero indicando que se agregó el libro
    }
    //Metodo para buscar libros que coincidan parcialmente con un texto (en título o autor)
    public List<Libro> buscarLibros(String criterio) {
        List<Libro> resultados = new ArrayList<>();
        String criterioMinuscula = criterio.toLowerCase();
        //Bucle para recorrer cada libro guardado en el catálogo
        for (Libro l : libros) {
            if (l.getTitulo().toLowerCase().contains(criterioMinuscula) ||
                    l.getAutor().toLowerCase().contains(criterioMinuscula)) {
                resultados.add(l);//Si hay coincidencia, lo añade a la lista de resultados
            }
        }
        return resultados; //Devuelve la lista con los libros encontrados.
    }

    // Metodo para actualizar los ejemplares de un libro buscándolo por su código único.
    public boolean actualizarEjemplares(String codigo, int nuevaCantidad) {
        //Valida que la nueva cantidad no sea negativa.
        if (nuevaCantidad < 0) {
            System.out.println("Error: La cantidad de ejemplares no puede ser negativa.");
            return false;
        }
        //Recorre la lista de libros buscando el código con el que coincide
        for (Libro l : libros) {
            if (l.getCodigo().equalsIgnoreCase(codigo)) { //Si encuentra el libro:
                l.setEjemplares(nuevaCantidad);//Modifica sus ejemplares utilizando el setter del objeto Libro
                System.out.println("Ejemplares actualizados para: " + l.getTitulo());
                return true;
            }
        }
        System.out.println("Error: No se encontró un libro con el código " + codigo);
        return false; //Retorna false si el código nunca existió
    }
    //Metodo para consultar el catálogo completo
    public List<Libro> getCatalogoCompleto() {
        return new ArrayList<>(libros); //Devuelve una copia de la lista para evitar que modifiquen la original desde afuera.
    }
}
