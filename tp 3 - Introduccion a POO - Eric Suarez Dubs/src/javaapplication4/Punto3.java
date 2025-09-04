public class Punto3 {

    public static void main(String[] args) {
        Libro miLibro = new Libro("Cien Años de Soledad", "Gabriel García Márquez", 1967);
        
        System.out.println("Información inicial del libro:");
        miLibro.mostrarInfo();

        System.out.println("\nIntentando cambiar el año a 1400 (inválido):");
        miLibro.setAnioPublicacion(1400); 

        System.out.println("\nCambiando el año a 1970 (válido):");
        miLibro.setAnioPublicacion(1970);

        System.out.println("\nInformación final del libro:");
        miLibro.mostrarInfo();
    }
}

class Libro {
    private String titulo;
    private String autor;
    private int anioPublicacion;

    public Libro(String titulo, String autor, int anioPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        setAnioPublicacion(anioPublicacion); 
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(int anio) {
        if (anio > 1450 && anio <= 2025) { 
            this.anioPublicacion = anio;
            System.out.println("Año de publicación actualizado a " + anio);
        } else {
            System.out.println("Error: año de publicación inválido (" + anio + ")");
        }
    }

    public void mostrarInfo() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Año de publicación: " + anioPublicacion);
    }
}
