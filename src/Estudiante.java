// [Herencia] Estudiante hereda ('extends') de Usuario. Esto significa que reutiliza
// atributos (nombre, librosPrestados) y métodos (getNombre, incrementarLibros) ya escritos,
// evitando duplicar código y haciendo el sistema más mantenible.
public class Estudiante extends Usuario {
    
    // Constante que define la regla de negocio para Estudiantes. 
    // Se usa 'final' para que no cambie su valor durante la ejecución.
    private final int LIMITE_LIBROS = 3;

    public Estudiante(String nombre) {
        // [Herencia] 'super' llama al constructor de la clase padre (Usuario)
        // para inicializar el nombre correctamente.
        super(nombre); 
    }

    // [Polimorfismo] Sobrescribimos ('@Override') el método abstracto de la clase padre.
    // Cada vez que el sistema pida validar a un usuario que resulte ser un Estudiante,
    // se ejecutará esta lógica específica de forma automática (Límite: 3 libros).
    @Override
    public boolean validarLimite() {
        // Retorna verdadero (puede pedir más) si aún no alcanza su límite.
        return getLibrosPrestados() < LIMITE_LIBROS;
    }

    // [Polimorfismo] Volvemos a sobrescribir toString() para dar formato personalizado 
    // en los reportes, mostrando no solo que es un Usuario, sino específicamente un Estudiante.
    @Override
    public String toString() {
        return "Estudiante: " + getNombre() + " (Libros: " + getLibrosPrestados() + "/" + LIMITE_LIBROS + ")";
    }
}