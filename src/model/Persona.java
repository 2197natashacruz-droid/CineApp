package model;

/**
 * Clase base que representa una persona genérica.
 * Sirve como padre para otros tipos de personas en el sistema.
 */
public abstract class Persona {

    protected String nombre;

    public Persona(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    /**
     * Método polimórfico que cada subclase debe implementar
     * para mostrar su información específica.
     */
    public abstract void mostrarInfo();
}
