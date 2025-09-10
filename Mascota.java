package tp3_poo;

/**
 * Trabajo Práctico 3 - Punto 2: Registro de Mascotas
 * @author Manuel Barrera
 */
public class Mascota {
    private String nombre;
    private String especie;
    private int edad;

    public Mascota(String nombre, String especie, int edad) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
    }

    public void mostrarInfo() {
        System.out.println("Mascota: " + nombre + " | Especie: " + especie + " | Edad: " + edad);
    }

    public void cumplirAnios() {
        edad++;
    }

    public static void main(String[] args) {
        // Crear una mascota
        Mascota mascota1 = new Mascota("Luna", "Perro", 3);

        // Mostrar información inicial
        mascota1.mostrarInfo();

        // Simular el paso del tiempo
        mascota1.cumplirAnios();

        // Mostrar información final
        mascota1.mostrarInfo();
    }
}