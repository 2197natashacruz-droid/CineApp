package model;

/**
 * Enum que define los tipos de entrada disponibles.
 * Permite calcular precios según el tipo (Bonus).
 */
public enum TipoEntrada {
    NORMAL(5000),
    ESTUDIANTE(3500);

    private final int precio;

    TipoEntrada(int precio) {
        this.precio = precio;
    }

    public int getPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return name() + " ($" + precio + ")";
    }
}
