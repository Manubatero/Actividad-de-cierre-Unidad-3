package tp3_poo;

/**
 * Trabajo Práctico 3 - Punto 5: Simulación de Nave Espacial
 * @author Manuel Barrera
 */
public class NaveEspacial {
    private String nombre;
    private int combustible;
    private final int LIMITE_COMBUSTIBLE = 100;

    public NaveEspacial(String nombre, int combustible) {
        this.nombre = nombre;
        this.combustible = combustible;
    }

    public void despegar() {
        if (combustible >= 10) {
            combustible -= 10;
            System.out.println(nombre + " ha despegado.");
        } else {
            System.out.println("Combustible insuficiente para despegar.");
        }
    }

    public void avanzar(int distancia) {
        int consumo = distancia * 2;
        if (combustible >= consumo) {
            combustible -= consumo;
            System.out.println(nombre + " avanzó " + distancia + " km.");
        } else {
            System.out.println("No hay suficiente combustible para avanzar " + distancia + " km.");
        }
    }

    public void recargarCombustible(int cantidad) {
        if (combustible + cantidad <= LIMITE_COMBUSTIBLE) {
            combustible += cantidad;
            System.out.println("Combustible recargado: +" + cantidad);
        } else {
            System.out.println("No se puede superar el límite de combustible (" + LIMITE_COMBUSTIBLE + ").");
        }
    }

    public void mostrarEstado() {
        System.out.println("Nave: " + nombre + " | Combustible restante: " + combustible);
    }

    public static void main(String[] args) {
        // Crear nave con 50 unidades de combustible
        NaveEspacial nave = new NaveEspacial("Explorer", 50);

        // Intentar avanzar sin recargar
        nave.avanzar(30); // Requiere 60 unidades, no alcanza

        // Recargar combustible
        nave.recargarCombustible(40); // Total: 90

        // Avanzar correctamente
        nave.avanzar(30); // Consume 60, queda 30

        // Mostrar estado final
        nave.mostrarEstado();
    }
}