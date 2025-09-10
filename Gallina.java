package tp3_poo;

/**
 * Trabajo Práctico 3 - Punto 4: Gestión de Gallinas en Granja Digital
 * @author Manuel Barrera
 */
public class Gallina {
    private int idGallina;
    private int edad;
    private int huevosPuestos;

    public Gallina(int idGallina, int edad) {
        this.idGallina = idGallina;
        this.edad = edad;
        this.huevosPuestos = 0;
    }

    public void ponerHuevo() {
        huevosPuestos++;
    }

    public void envejecer() {
        edad++;
    }

    public void mostrarEstado() {
        System.out.println("Gallina #" + idGallina + " | Edad: " + edad + " | Huevos puestos: " + huevosPuestos);
    }

    public static void main(String[] args) {
        // Crear dos gallinas
        Gallina g1 = new Gallina(1, 2);
        Gallina g2 = new Gallina(2, 1);

        // Simular acciones
        g1.envejecer();
        g1.ponerHuevo();
        g1.ponerHuevo();

        g2.ponerHuevo();

        // Mostrar estado final
        g1.mostrarEstado();
        g2.mostrarEstado();
    }
}