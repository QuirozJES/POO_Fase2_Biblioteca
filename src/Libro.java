public class Libro {
    // [Encapsulamiento] Usamos 'private' en los atributos para asegurar que el estado 
    // interno del libro (su título y stock) no pueda ser modificado directamente desde 
    // fuera de la clase. Esto protege la integridad de los datos de nuestra biblioteca.
    private String titulo;
    private int stock;

    // Nuestro constructor inicializa el libro en memoria cuando lo creamos,
    // asignándole de una vez su título y la cantidad de copias disponibles.
    public Libro(String titulo, int stock) {
        this.titulo = titulo;
        this.stock = stock;
    }

    // Usamos Getters para permitir que otras clases (como Biblioteca) puedan leer
    // el título y el stock del libro, sin que puedan alterarlos directamente.
    public String getTitulo() {
        return titulo;
    }

    public int getStock() {
        return stock;
    }

    // Usamos Setters con lógica de validación para modificar el stock de forma segura.
    // ¿Por qué? Para evitar que otro programador asigne un valor sin sentido, como 
    // un inventario negativo. Esta es una ventaja principal del Encapsulamiento.
    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        } else {
            System.out.println("Error: El stock no puede ser negativo.");
        }
    }

    // Métodos que representan las reglas de negocio, manejando su propio estado.
    // Al pedir prestada una copia, la clase libro se encarga de restar 1 a su propio stock,
    // manteniendo la lógica centralizada y fácil de mantener para futuros programadores.
    public boolean prestarCopia() {
        if (this.stock > 0) {
            this.stock--;
            return true; // Préstamo exitoso
        }
        return false; // No hay stock suficiente
    }

    // Similarmente, al devolverlo, el libro aumenta su propio inventario.
    public void devolverCopia() {
        this.stock++;
    }

    // [Polimorfismo] Sobrescribimos el método toString() (que heredamos de la clase Object de Java)
    // para que cuando queramos imprimir un libro (por ejemplo, en reportes), 
    // nos muestre sus datos básicos en lugar del espacio de memoria.
    @Override
    public String toString() {
        return "Libro: " + titulo + " | Stock: " + stock;
    }
}