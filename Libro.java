package tp3_poo;

/**
 * Trabajo Práctico 3 - Punto 3: Encapsulamiento con la Clase Libro
 * @author Manuel Barrera
 */
public class Libro {
    private String titulo;
    private String autor;
    private int añoPublicacion;

    public Libro(String titulo, String autor, int añoPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        setAñoPublicacion(añoPublicacion); // Usamos el setter para aplicar validación
    }

    // Getters
    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAñoPublicacion() {
        return añoPublicacion;
    }

    // Setter con validación
    public void setAñoPublicacion(int año) {
        if (año >= 1900 && año <= 2025) {
            this.añoPublicacion = año;
        } else {
            System.out.println("Año inválido: " + año);
        }
    }

    // Método de prueba
    public static void main(String[] args) {
        // Crear libro con año válido
        Libro libro1 = new Libro("Java Básico", "Martínez", 2020);

        // Intentar modificar con año inválido
        libro1.setAñoPublicacion(1800); // No se aplica

        // Modificar con año válido
        libro1.setAñoPublicacion(2023); // Se aplica

        // Mostrar información final
        System.out.println("Título: " + libro1.getTitulo());
        System.out.println("Autor: " + libro1.getAutor());
        System.out.println("Año de publicación: " + libro1.getAñoPublicacion());
    }
}