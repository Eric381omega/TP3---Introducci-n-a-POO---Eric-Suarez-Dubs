public class Punto5 {

    public static void main(String[] args) {
        NaveEspacial nave = new NaveEspacial("Apollo", 50, 100); 

        System.out.println("Estado inicial de la nave:");
        nave.mostrarEstado();

        System.out.println("\nIntentando avanzar 60 unidades:");
        nave.avanzar(60); 

        System.out.println("\nRecargando 40 unidades de combustible:");
        nave.recargarCombustible(40);

        System.out.println("\nAvanzando 70 unidades:");
        nave.avanzar(70); 

        System.out.println("\nEstado final de la nave:");
        nave.mostrarEstado();
    }
}

class NaveEspacial {
    private String nombre;
    private int combustible;
    private int maxCombustible;

    public NaveEspacial(String nombre, int combustibleInicial, int maxCombustible) {
        this.nombre = nombre;
        this.maxCombustible = maxCombustible;
        if (combustibleInicial <= maxCombustible) {
            this.combustible = combustibleInicial;
        } else {
            this.combustible = maxCombustible;
        }
    }

    public void despegar() {
        System.out.println(nombre + " ha despegado.");
    }

    public void avanzar(int distancia) {
        if (distancia <= combustible) {
            combustible -= distancia;
            System.out.println(nombre + " avanzó " + distancia + " unidades. Combustible restante: " + combustible);
        } else {
            System.out.println("No hay suficiente combustible para avanzar " + distancia + " unidades. Combustible actual: " + combustible);
        }
    }

    public void recargarCombustible(int cantidad) {
        if (combustible + cantidad <= maxCombustible) {
            combustible += cantidad;
            System.out.println("Combustible recargado. Combustible actual: " + combustible);
        } else {
            combustible = maxCombustible;
            System.out.println("Recarga excede el máximo. Combustible ajustado a " + maxCombustible);
        }
    }

    public void mostrarEstado() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Combustible: " + combustible + "/" + maxCombustible);
    }

    public String getNombre() { return nombre; }
    public int getCombustible() { return combustible; }
}
