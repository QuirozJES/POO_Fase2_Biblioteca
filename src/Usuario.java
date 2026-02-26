// [Abstracción] Definimos Usuario como una clase abstracta porque en la vida real 
// del sistema no existen "Usuarios genéricos"; alguien siempre debe ser o un Estudiante 
// o un Profesor. Sin embargo, abstraemos y agrupamos aquí atributos y métodos comunes.
public abstract class Usuario {
    
    // [Encapsulamiento] Ocultamos los datos críticos usando 'private' para que no se alteren
    // erróneamente desde fuera. Solo la propia clase controla cómo cambian.
    private String nombre;
    private int librosPrestados;

    // Constructor que toda clase hija (Estudiante/Profesor) usará para inicializar datos base.
    public Usuario(String nombre) {
        this.nombre = nombre;
        this.librosPrestados = 0; // Por lógica del negocio, todo usuario nuevo empieza con 0 libros.
    }

    // Getters para exponer los datos en modo "solo lectura" a otras partes del sistema.
    public String getNombre() {
        return nombre;
    }

    public int getLibrosPrestados() {
        return librosPrestados;
    }

    // Métodos para controlar el estado interno. 
    // En lugar de hacer 'usuario.librosPrestados++', creamos este método, facilitando el 
    // control si a futuro decidimos agregar reglas adicionales al aumentar libros.
    public void incrementarLibros() {
        this.librosPrestados++;
    }

    // Validación interna para asegurar consistencia: un usuario no puede tener deuda negativa.
    public void decrementarLibros() {
        if (this.librosPrestados > 0) {
            this.librosPrestados--;
        }
    }

    // [Polimorfismo] Definimos este método como abstracto (sin cuerpo). 
    // ¿Por qué? Porque tanto Estudiantes como Profesores tienen límites de préstamo, 
    // pero ese límite es diferente para cada uno. Así obligamos a las clases hijas a 
    // implementar SU propia regla específica sin romper el sistema, facilitando el mantenimiento.
    public abstract boolean validarLimite();
}