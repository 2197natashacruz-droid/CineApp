package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa a un cliente del cine.
 * Hereda de Persona y agrega la capacidad de guardar entradas compradas.
 */
public class Cliente extends Persona {

    private String correo;
    // Lista de entradas compradas por el cliente (polimorfismo: tipo padre Entrada)
    private List<Entrada> entradasCompradas;

    public Cliente(String nombre, String correo) {
        super(nombre);
        this.correo = correo;
        this.entradasCompradas = new ArrayList<>();
    }

    public String getCorreo() {
        return correo;
    }

    public List<Entrada> getEntradasCompradas() {
        return entradasCompradas;
    }

    /**
     * Agrega una entrada a la lista de compras del cliente.
     */
    public void agregarEntrada(Entrada entrada) {
        entradasCompradas.add(entrada);
    }

    /**
     * Calcula el total gastado por el cliente.
     */
    public int calcularTotalGastado() {
        int total = 0;
        for (Entrada e : entradasCompradas) {
            total += e.getPrecio();
        }
        return total;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Cliente: " + nombre + " | Correo: " + correo +
                " | Entradas compradas: " + entradasCompradas.size());
    }
}
