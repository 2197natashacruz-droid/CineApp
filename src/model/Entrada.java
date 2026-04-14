package model;

/**
 * Representa una entrada comprada por un cliente para una función específica.
 * Asocia al cliente, la función, el asiento y el tipo de entrada.
 */
public class Entrada {

    private static int contadorId = 1;

    private int id;
    private Cliente cliente;
    private Funcion funcion;
    private int numeroAsiento;
    private TipoEntrada tipo;

    public Entrada(Cliente cliente, Funcion funcion, int numeroAsiento, TipoEntrada tipo) {
        this.id = contadorId++;
        this.cliente = cliente;
        this.funcion = funcion;
        this.numeroAsiento = numeroAsiento;
        this.tipo = tipo;
    }

    public int getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Funcion getFuncion() {
        return funcion;
    }

    public int getNumeroAsiento() {
        return numeroAsiento;
    }

    public TipoEntrada getTipo() {
        return tipo;
    }

    /**
     * Retorna el precio de la entrada según su tipo.
     */
    public int getPrecio() {
        return tipo.getPrecio();
    }

    /**
     * Muestra el resumen completo de la entrada (boleta).
     */
    public void mostrarResumen() {
        System.out.println("  ╔══════════════════════════════════════╗");
        System.out.println("  ║           ENTRADA DE CINE            ║");
        System.out.println("  ╠══════════════════════════════════════╣");
        System.out.printf( "  ║  # Entrada  : %-23d║%n", id);
        System.out.printf( "  ║  Cliente    : %-23s║%n", cliente.getNombre());
        System.out.printf( "  ║  Película   : %-23s║%n", funcion.getPelicula().getTitulo());
        System.out.printf( "  ║  Horario    : %-23s║%n", funcion.getHorario());
        System.out.printf( "  ║  Asiento N° : %-23d║%n", numeroAsiento);
        System.out.printf( "  ║  Tipo       : %-23s║%n", tipo.name());
        System.out.printf( "  ║  Precio     : $%-22d║%n", getPrecio());
        System.out.println("  ╚══════════════════════════════════════╝");
    }
}
