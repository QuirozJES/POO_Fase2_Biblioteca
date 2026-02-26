import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Prestamo {
    // [Abstracción y Encapsulamiento] Agrupamos en esta clase toda la información
    // y lógica que conforma a un Préstamo en el mundo real. 
    // Mantenemos atributos privados ('private') para proteger la integridad del préstamo.
    private Libro libro; // Asociación: este préstamo conoce qué libro físico se llevó.
    private Usuario usuario; // Asociación: conoce a qué usuario se le prestó.
    private LocalDate fechaInicio;
    private LocalDate fechaDevolucionEsperada;
    private boolean estaActivo;

    // Al construir un préstamo, inicializamos el registro en el momento actual.
    public Prestamo(Libro libro, Usuario usuario) {
        this.libro = libro;
        this.usuario = usuario;
        
        // Asignamos la fecha de creación de forma automática.
        this.fechaInicio = LocalDate.now();
        // Lógica de negocio: el préstamo tiene 7 días de gracia para devolverse.
        this.fechaDevolucionEsperada = fechaInicio.plusDays(7); 
        
        // Empieza activo por defecto, al devolverlo, un método cambiará este estado.
        this.estaActivo = true;
    }

    // Regla de negocio (Multas): Retorna el dinero a cobrar si hubo retraso.
    // Encapsular esta lógica aquí permite que si mañana la multa es de $20 en vez de $15, 
    // solo modifiquemos esta pequeña sección de código, mejorando la mantenibilidad.
    public double calcularMulta(LocalDate fechaRealDevolucion) {
        if (fechaRealDevolucion.isAfter(fechaDevolucionEsperada)) {
            // Contamos los días extra transcurridos después de la fecha esperada.
            long diasRetraso = ChronoUnit.DAYS.between(fechaDevolucionEsperada, fechaRealDevolucion);
            return diasRetraso * 15.0; // Aplica una tarifa de $15.0 por día tarde.
        }
        return 0.0; // Todo en orden, sin multa.
    }

    // Exponemos de forma segura (solo lectura) atributos esenciales.
    public Libro getLibro() { return libro; }
    public Usuario getUsuario() { return usuario; }
    public boolean isActivo() { return estaActivo; }

    // Cambia el estado del historial. Usar un método en lugar de hacerlo público 
    // evita errores accidentales en el resto del sistema.
    public void terminarPrestamo() {
        this.estaActivo = false;
    }

    // [Polimorfismo] Hacemos 'Override' del método toString para facilitar la generación 
    // de registros detallados sin llenar todo de molestas concatenaciones manuales en otras clases.
    @Override
    public String toString() {
        String estado = estaActivo ? "ACTIVO" : "DEVUELTO";
        return "Préstamo [" + estado + "] -> " + libro.getTitulo() + " a " + usuario.getNombre();
    }
}