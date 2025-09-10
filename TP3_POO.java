package tp3_poo;

/**
 * Trabajo Práctico 3 - Punto 1: Registro de Estudiantes
 * @author Manuel Barrera
 */
public class TP3_POO {

    public static void main(String[] args) {
        // Instanciar un estudiante
        Estudiante estudiante1 = new Estudiante("Manuel", "Barrera", "Programación II", 7.5);

        // Mostrar información inicial
        estudiante1.mostrarInfo();

        // Aumentar calificación
        estudiante1.subirCalificacion(1.0);

        // Disminuir calificación
        estudiante1.bajarCalificacion(0.5);

        // Mostrar información final
        estudiante1.mostrarInfo();
    }
}

// Clase Estudiante incluida en el mismo archivo
class Estudiante {
    private String nombre;
    private String apellido;
    private String curso;
    private double calificacion;

    public Estudiante(String nombre, String apellido, String curso, double calificacion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.curso = curso;
        this.calificacion = calificacion;
    }

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre + " " + apellido);
        System.out.println("Curso: " + curso);
        System.out.println("Calificación: " + calificacion);
    }

    public void subirCalificacion(double puntos) {
        calificacion += puntos;
    }

    public void bajarCalificacion(double puntos) {
        calificacion -= puntos;
    }
}