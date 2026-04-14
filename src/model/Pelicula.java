package model;

/**
 * Representa una película disponible en el cine.
 */
public class Pelicula {

    private String titulo;
    private int duracionMinutos;
    private String genero;

    public Pelicula(String titulo, int duracionMinutos, String genero) {
        this.titulo = titulo;
        this.duracionMinutos = duracionMinutos;
        this.genero = genero;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public String getGenero() {
        return genero;
    }

    /**
     * Muestra la información detallada de la película.
     */
    public void mostrarInfo() {
        System.out.println("  Película : " + titulo);
        System.out.println("  Género   : " + genero);
        System.out.println("  Duración : " + duracionMinutos + " minutos");
    }
}
