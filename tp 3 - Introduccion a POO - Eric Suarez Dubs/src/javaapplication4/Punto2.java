class Mascota {   
    private String nombre;
    private String especie;
    private int edad;

    public Mascota(String nombre, String especie, int edad) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
    }

    public void mostrarInfo() {
        System.out.println("Mascota: " + nombre);
        System.out.println("Especie: " + especie);
        System.out.println("Edad: " + edad + " años");
        System.out.println("-----------------------------");
    }

    public void cumplirAnios() {
        edad++;
        System.out.println(nombre + " cumplió años 🎉 Ahora tiene " + edad + " años.");
    }
}

public class Punto2 {
    public static void main(String[] args) {
        Mascota mascota1 = new Mascota("Firulais", "Perro", 3);

        mascota1.mostrarInfo();

        mascota1.cumplirAnios();
        mascota1.cumplirAnios();

        mascota1.mostrarInfo();
    }
}

