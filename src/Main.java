public class Main {
    public static void main(String[] args){
        System.out.println("SIMULACIÓN DE PANTALLAS DE BIBLIOTECA\n");
        //1. Pantalla del Personal accede al catálogo y agrega un libro
        CatalogoBiblioteca pantallaPersonal = CatalogoBiblioteca.getInstance();
        pantallaPersonal.agregarLibro("L001", "Clean Code", "Robert C. Martin", 5);
        //Intentamos agregar un libro con errores para probar las restricciones
        pantallaPersonal.agregarLibro("L002", "", "Autor Anónimo", 3);//No le ponemos titulo
        pantallaPersonal.agregarLibro("L001", "Java Avanzado", "Deitel", 2);//El codigo está duplicado
        pantallaPersonal.agregarLibro("L003", "Refactoring", "Martin Fowler", -1);//El ejemplar es negativo
        //2. Pantalla de Consulta accede al catálogo (sin haber creado uno nuevo)
        CatalogoBiblioteca pantallaConsulta = CatalogoBiblioteca.getInstance();

        System.out.println("\nCatálogo visto desde la Pantalla de Consulta:");
        for (Libro l : pantallaConsulta.getCatalogoCompleto()) {
            System.out.println(l);
        }
        //3. Demostración de sincronización en tiempo real
        System.out.println("\nEl personal agrega un segundo libro...");
        pantallaPersonal.agregarLibro("L003", "Design Patterns", "Erich Gamma", 4);

        System.out.println("\nCatálogo actualizado visto desde la Pantalla de Consulta:");
        for (Libro l : pantallaConsulta.getCatalogoCompleto()){
            System.out.println(l);
        }
        //4. Comprobación final de identidad Singleton
        boolean mismaInstancia = (pantallaPersonal == pantallaConsulta);
        System.out.println("\n¿Ambas pantallas comparten exactamente la misma instancia?: " + mismaInstancia);
    }
}
