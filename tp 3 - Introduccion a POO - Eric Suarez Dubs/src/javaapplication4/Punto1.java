class Estudiante {   // 👈 ojo, sin "public"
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
        System.out.println("Estudiante: " + nombre + " " + apellido);
        System.out.println("Curso: " + curso);
        System.out.println("Calificación: " + calificacion);
        System.out.println("-----------------------------");
    }

    public void subirCalificacion(double puntos) {
        calificacion += puntos;
        if (calificacion > 10) calificacion = 10;
        System.out.println(nombre + " subió su calificación a: " + calificacion);
    }

    public void bajarCalificacion(double puntos) {
        calificacion -= puntos;
        if (calificacion < 0) calificacion = 0;
        System.out.println(nombre + " bajó su calificación a: " + calificacion);
    }
}

public class Punto1 {   // 👈 la clase pública coincide con el archivo
    public static void main(String[] args) {
        Estudiante estudiante1 = new Estudiante("Juan", "Pérez", "Programación 1", 7.5);

        estudiante1.mostrarInfo();
        estudiante1.subirCalificacion(1.5);
        estudiante1.bajarCalificacion(2.0);
        estudiante1.mostrarInfo();
    }
}
