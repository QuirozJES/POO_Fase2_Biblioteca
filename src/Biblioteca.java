public class Biblioteca {
    // [Encapsulamiento] Arreglos estáticos privados. Nadie externo a Biblioteca 
    // debe poder acceder directamente, borrar usuarios o inyectar objetos falsos. 
    // La centralización previene anomalías estructurales si el proyecto escala.
    private Libro[] inventario;
    private Usuario[] usuarios;
    private Prestamo[] prestamos;
    
    // Contadores para controlar de manera segura las posiciones físicas a rellenar en los arrays.
    private int contLibros;
    private int contUsuarios;
    private int contPrestamos;

    // Nuestro constructor que prepara la memoria de la Biblioteca justo cuando se crea.
    public Biblioteca() {
        this.inventario = new Libro[100];   // Límite de sistema: 100 libros distintos.
        this.usuarios = new Usuario[50];    // Límite de sistema: 50 miembros en total.
        this.prestamos = new Prestamo[200]; // Historial topado a 200 transacciones.
        this.contLibros = 0;
        this.contUsuarios = 0;
        this.contPrestamos = 0;
    }

    // Delegamos la inserción mediante este método que abstrae el cómo agregarlo.
    // Evita desbordamiento de memoria verificando que el arreglo tenga espacio.
    public void registrarLibro(Libro libro) {
        if (contLibros < inventario.length) {
            inventario[contLibros] = libro;
            contLibros++;
        } else {
            System.out.println("ERROR: Inventario de libros lleno.");
        }
    }

    // [Polimorfismo] Este método es una ventaja ENORME.
    // Aunque nuestro sistema usa 'Usuario' como parámetro, podemos pasarle sin problemas 
    // un Estudiante o un Profesor. ¡Java sabrá tratar a ambos de forma correcta!
    public void registrarUsuario(Usuario usuario) {
        if (contUsuarios < usuarios.length) {
            usuarios[contUsuarios] = usuario;
            contUsuarios++;
        } else {
            System.out.println("ERROR: Límite de usuarios alcanzado.");
        }
    }

    // La función central y más importante (El Préstamo real).  
    // Agrupa (Abstracción) toda la lógica de validación para que no esté regada en el Main.
    public void gestionarPrestamo(String tituloLibro, String nombreUsuario) {
        // Aprovechamos los métodos de búsqueda auxiliares.
        Libro libroEncontrado = buscarLibro(tituloLibro);
        Usuario usuarioEncontrado = buscarUsuario(nombreUsuario);

        if (libroEncontrado != null && usuarioEncontrado != null) {
            
            // [Polimorfismo mágico en acción] 
            // Al ejecutar 'usuarioEncontrado.validarLimite()', Java evalúa dinámicamente:
            // ¿Es un Estudiante? Ejecuta la regla límite de 3. 
            // ¿Es Profesor? Ejecuta la regla de 5. 
            // Cero dolores de cabeza con 'ifs' o etiquetas extrañas, muy fácil de mantener.
            if (libroEncontrado.getStock() > 0 && usuarioEncontrado.validarLimite()) {
                
                // Reducimos inventarios y ocupamos espacio en el perfil del usuario.
                libroEncontrado.prestarCopia();
                usuarioEncontrado.incrementarLibros();
                
                // Registramos esta acción en nuestro historial estático.
                Prestamo nuevoPrestamo = new Prestamo(libroEncontrado, usuarioEncontrado);
                prestamos[contPrestamos] = nuevoPrestamo;
                contPrestamos++;
                
                System.out.println("EXITO: Prestamo realizado -> " + tituloLibro + " a " + nombreUsuario);
            } else {
                System.out.println("RECHAZADO: No hay stock de '" + tituloLibro + "' o '" + nombreUsuario + "' excedió su límite.");
            }
        } else {
            System.out.println("ERROR: Libro o Usuario no encontrado en la base de datos.");
        }
    }

    // [Encapsulamiento y Abstracción] Estos métodos son privados ('private')
    // Fueron diseñados como herramientas internas que solo Biblioteca usa para sus operaciones.
    private Libro buscarLibro(String titulo) {
        for (int i = 0; i < contLibros; i++) {
            if (inventario[i].getTitulo().equalsIgnoreCase(titulo)) {
                return inventario[i];
            }
        }
        return null; // Ausencia del objeto
    }

    private Usuario buscarUsuario(String nombre) {
        for (int i = 0; i < contUsuarios; i++) {
            if (usuarios[i].getNombre().equalsIgnoreCase(nombre)) {
                return usuarios[i];
            }
        }
        return null;
    }

    // Una función de consola para darnos retroalimentación sin complicarnos la vida.
    // Aprovecha el polimorfismo de toString() oculto en Libro y Usuario.
    public void generarReporte() {
        System.out.println("\n========================================");
        System.out.println("    REPORTE ACTUAL DE LA BIBLIOTECA     ");
        System.out.println("========================================");
        
        System.out.println("\n--- LIBROS REGISTRADOS ---");
        for (int i = 0; i < contLibros; i++) {
            System.out.println("* " + inventario[i].toString());
        }
        
        System.out.println("\n--- USUARIOS REGISTRADOS ---");
        for (int i = 0; i < contUsuarios; i++) {
            System.out.println("* " + usuarios[i].toString());
        }
        System.out.println("\n========================================");
        System.out.println("          FIN DEL REPORTE               ");
        System.out.println("========================================\n");
    }
}