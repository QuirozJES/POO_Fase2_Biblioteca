// [Herencia] Profesor se basa en la plantilla general de Usuario ('extends Usuario'),
// adquiriendo todo el comportamiento básico de un usuario sin escribirlo de nuevo.
public class Profesor extends Usuario {
    
    // Regla de negocio exclusiva de los profesores (tienen un límite mayor).
    private final int LIMITE_LIBROS = 5;

    public Profesor(String nombre) {
        // [Herencia] Llamada al constructor base de Usuario.
        super(nombre); 
    }

    // [Polimorfismo] Sobrescribimos el mismo método abstracto que 'Estudiante', 
    // pero con un comportamiento exclusivo para Profesor (Límite: 5 libros).
    // Esto es muy útil en mantenimiento: si un día nos piden agregar un "Director", 
    // solo creamos una nueva clase con su límite, sin tocar el código existente.
    @Override
    public boolean validarLimite() {
        return getLibrosPrestados() < LIMITE_LIBROS;
    }

    // [Polimorfismo] Especializamos la impresión para saber a simple vista 
    // el rol de la persona en los reportes.
    @Override
    public String toString() {
        return "Profesor: " + getNombre() + " (Libros: " + getLibrosPrestados() + "/" + LIMITE_LIBROS + ")";
    }
}