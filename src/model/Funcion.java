package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa una función (proyección) de una película en el cine.
 * Controla la capacidad, asientos disponibles y entradas vendidas.
 */
public class Funcion {

    private static int contadorId = 1;

    private int id;
    private Pelicula pelicula;
    private String horario;
    private int capacidadTotal;
    private int asientosDisponibles;
    // Lista de asientos ocupados para evitar duplicados
    private List<Integer> asientosOcupados;
    // Lista de entradas vendidas en esta función
    private List<Entrada> entradasVendidas;

    public Funcion(Pelicula pelicula, String horario, int capacidadTotal) {
        this.id = contadorId++;
        this.pelicula = pelicula;
        this.horario = horario;
        this.capacidadTotal = capacidadTotal;
        this.asientosDisponibles = capacidadTotal;
        this.asientosOcupados = new ArrayList<>();
        this.entradasVendidas = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public Pelicula getPelicula() {
        return pelicula;
    }

    public String getHorario() {
        return horario;
    }

    public int getCapacidadTotal() {
        return capacidadTotal;
    }

    public int getAsientosDisponibles() {
        return asientosDisponibles;
    }

    public List<Entrada> getEntradasVendidas() {
        return entradasVendidas;
    }

    /**
     * Verifica si aún hay asientos disponibles en la sala.
     */
    public boolean hayAsientosDisponibles() {
        return asientosDisponibles > 0;
    }

    /**
     * Verifica si un asiento específico ya fue vendido.
     */
    public boolean asientoOcupado(int numeroAsiento) {
        return asientosOcupados.contains(numeroAsiento);
    }

    /**
     * Registra una entrada vendida y actualiza la disponibilidad.
     * @return true si se pudo registrar, false si el asiento ya estaba ocupado.
     */
    public boolean registrarVenta(Entrada entrada) {
        if (asientoOcupado(entrada.getNumeroAsiento())) {
            return false;
        }
        if (!hayAsientosDisponibles()) {
            return false;
        }
        entradasVendidas.add(entrada);
        asientosOcupados.add(entrada.getNumeroAsiento());
        asientosDisponibles--;
        return true;
    }

    /**
     * Calcula el total recaudado en esta función.
     */
    public int calcularRecaudacion() {
        int total = 0;
        for (Entrada e : entradasVendidas) {
            total += e.getPrecio();
        }
        return total;
    }

    /**
     * Muestra la información de la función en cartelera.
     */
    public void mostrarInfo() {
        System.out.println("  [ID: " + id + "] " + pelicula.getTitulo() +
                " | Horario: " + horario +
                " | Asientos disponibles: " + asientosDisponibles + "/" + capacidadTotal);
    }

    /**
     * Muestra la información detallada de la función.
     */
    public void mostrarInfoDetallada() {
        System.out.println("  ID Función : " + id);
        pelicula.mostrarInfo();
        System.out.println("  Horario    : " + horario);
        System.out.println("  Capacidad  : " + capacidadTotal + " asientos");
        System.out.println("  Disponibles: " + asientosDisponibles + " asientos");
        System.out.println("  Recaudado  : $" + calcularRecaudacion());
    }
}
