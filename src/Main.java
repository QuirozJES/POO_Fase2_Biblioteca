public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  SISTEMA DE GESTION BIBLIOTECARIA    ");
        System.out.println("========================================");

        // 1. [Abstracción] Ocultamos toda la complejidad del sistema 
        // y de los manejos de memoria instanciando únicamente un objeto controlador central.
        Biblioteca miBiblioteca = new Biblioteca();

        // 2. Instanciamos libros en memoria
        Libro libro1 = new Libro("Java para Novatos", 2);
        Libro libro2 = new Libro("Estructuras de Datos", 0); // Falla premeditada de negocio (0 stock)
        Libro libro3 = new Libro("Clean Code", 5);

        // Registramos hacia el inventario protegido de la biblioteca
        miBiblioteca.registrarLibro(libro1);
        miBiblioteca.registrarLibro(libro2);
        miBiblioteca.registrarLibro(libro3);

        // 3. [Polimorfismo y Herencia] Nos ahorramos mucho dolor de cabeza declarando  
        // a instanciar sus comportamientos concretos (Estudiante / Profesor).
        Usuario estudiante1 = new Estudiante("Eduardo Quiroz");
        Usuario profesor1 = new Profesor("Adalberto Rojas");

        // Fíjense cómo 'registrarUsuario' recibe cualquier clase que herede de 'Usuario' de forma natural.
        miBiblioteca.registrarUsuario(estudiante1);
        miBiblioteca.registrarUsuario(profesor1);

        // 4. Testeo automatizado que valida si nuestras restricciones de negocio operan solas.
        System.out.println("\n--- INICIANDO PRUEBAS DE PRESTAMOS ---");
        
        // Simulación Exitosa: Hay stock (2 copias) y el límite de Estudiante es suficiente (límite 3)
        miBiblioteca.gestionarPrestamo("Java para Novatos", "Eduardo Quiroz");
        
        // Simulación Fallida (Evidencia de Encapsulamiento en Libro):
        // El setter y el getter frenan el registro porque 'Estructuras de Datos' tiene stock en 0.
        miBiblioteca.gestionarPrestamo("Estructuras de Datos", "Adalberto Rojas");
        
        // Simulación Fallida por Exceso de límite (Evidencia de Polimorfismo dinámico):
        // Intentaremos saturar al Estudiante superando sus 3 cupos (él ya pidió 'Java para Novatos'!).
        miBiblioteca.gestionarPrestamo("Clean Code", "Eduardo Quiroz"); // Aquí lleva 2 prestados...
        miBiblioteca.gestionarPrestamo("Clean Code", "Eduardo Quiroz"); // Aquí lleva 3 prestados (tope)...
        
        // ¡Alerta!  La clase 'Estudiante' bloquea este registro al retornar false en su validación.
        // Si fuera 'Profesor', esto sí se habría registrado porque su tope legal es 5.
        miBiblioteca.gestionarPrestamo("Java para Novatos", "Eduardo Quiroz"); 

        // 5. Validamos mediante un feedback visual en consola recurriendo a la función de reporte
        miBiblioteca.generarReporte();
    }
}