package service;

import model.*;
import util.Consola;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

/**
 * Servicio principal del sistema de cine.
 * Contiene la lógica de negocio, el menú por consola y las validaciones.
 * Usa listas de tipo padre (polimorfismo) para gestionar clientes y funciones.
 */
public class CineService {

    // Listas del sistema (Persona como tipo padre → polimorfismo)
    private List<Persona> personas;
    private List<Funcion> funciones;
    // Mapa para búsqueda rápida de clientes por nombre (Bonus: uso de Map)
    private Map<String, Cliente> mapaClientes;

    public CineService() {
        this.personas = new ArrayList<>();
        this.funciones = new ArrayList<>();
        this.mapaClientes = new LinkedHashMap<>();
        cargarDatosIniciales();
    }

    // ─────────────────────────────────────────────
    // DATOS INICIALES DE EJEMPLO
    // ─────────────────────────────────────────────

    /**
     * Carga películas y funciones de ejemplo para poder probar el sistema
     * sin necesidad de crearlos manualmente.
     */
    private void cargarDatosIniciales() {
        Pelicula p1 = new Pelicula("Inception", 148, "Ciencia Ficción");
        Pelicula p2 = new Pelicula("El Rey León", 88, "Animación");
        Pelicula p3 = new Pelicula("John Wick 4", 169, "Acción");

        funciones.add(new Funcion(p1, "14:00", 10));
        funciones.add(new Funcion(p2, "16:30", 8));
        funciones.add(new Funcion(p3, "19:00", 12));
    }

    // ─────────────────────────────────────────────
    // MENÚ PRINCIPAL
    // ─────────────────────────────────────────────

    /**
     * Inicia el sistema y muestra el menú principal en bucle
     * hasta que el usuario elija salir.
     */
    public void iniciar() {
        imprimirBienvenida();
        boolean ejecutando = true;

        while (ejecutando) {
            mostrarMenu();
            int opcion = Consola.leerEntero("  Seleccione una opción: ");

            switch (opcion) {
                case 1 -> crearCliente();
                case 2 -> verCartelera();
                case 3 -> comprarEntrada();
                case 4 -> verEntradasCliente();
                case 5 -> mostrarReporteVentas();
                case 0 -> {
                    System.out.println("\n  ¡Hasta pronto! Gracias por usar CineApp. 🎬\n");
                    ejecutando = false;
                }
                default -> System.out.println("\n  ⚠ Opción no válida. Intente de nuevo.\n");
            }
        }

        Consola.cerrar();
    }

    private void imprimirBienvenida() {
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║          🎬  BIENVENIDO A CINEAPP  🎬    ║");
        System.out.println("╚══════════════════════════════════════════╝\n");
    }

    private void mostrarMenu() {
        System.out.println("┌──────────────────────────────────────────┐");
        System.out.println("│               MENÚ PRINCIPAL             │");
        System.out.println("├──────────────────────────────────────────┤");
        System.out.println("│  1) Crear cliente                        │");
        System.out.println("│  2) Ver cartelera                        │");
        System.out.println("│  3) Comprar entrada                      │");
        System.out.println("│  4) Ver entradas del cliente             │");
        System.out.println("│  5) Reporte de ventas                    │");
        System.out.println("│  0) Salir                                │");
        System.out.println("└──────────────────────────────────────────┘");
    }

    // ─────────────────────────────────────────────
    // OPCIÓN 1: CREAR CLIENTE
    // ─────────────────────────────────────────────

    private void crearCliente() {
        System.out.println("\n── CREAR CLIENTE ──────────────────────────");

        String nombre = Consola.leerTexto("  Nombre del cliente : ");
        if (nombre.isEmpty()) {
            System.out.println("  ⚠ El nombre no puede estar vacío.");
            return;
        }

        if (mapaClientes.containsKey(nombre.toLowerCase())) {
            System.out.println("  ⚠ Ya existe un cliente con ese nombre.");
            return;
        }

        String correo = Consola.leerTexto("  Correo electrónico : ");
        if (correo.isEmpty()) {
            System.out.println("  ⚠ El correo no puede estar vacío.");
            return;
        }

        Cliente cliente = new Cliente(nombre, correo);
        personas.add(cliente);                          // lista tipo padre (polimorfismo)
        mapaClientes.put(nombre.toLowerCase(), cliente);

        System.out.println("  ✔ Cliente '" + nombre + "' creado exitosamente.\n");
    }

    // ─────────────────────────────────────────────
    // OPCIÓN 2: VER CARTELERA
    // ─────────────────────────────────────────────

    private void verCartelera() {
        System.out.println("\n── CARTELERA ──────────────────────────────");

        if (funciones.isEmpty()) {
            System.out.println("  No hay funciones disponibles.");
            return;
        }

        for (Funcion f : funciones) {
            f.mostrarInfo();
        }
        System.out.println();
    }

    // ─────────────────────────────────────────────
    // OPCIÓN 3: COMPRAR ENTRADA
    // ─────────────────────────────────────────────

    private void comprarEntrada() {
        System.out.println("\n── COMPRAR ENTRADA ────────────────────────");

        // Validar que existan clientes
        if (mapaClientes.isEmpty()) {
            System.out.println("  ⚠ No hay clientes registrados. Cree un cliente primero.");
            return;
        }

        // Validar que existan funciones con asientos disponibles
        List<Funcion> funcionesDisponibles = new ArrayList<>();
        for (Funcion f : funciones) {
            if (f.hayAsientosDisponibles()) {
                funcionesDisponibles.add(f);
            }
        }
        if (funcionesDisponibles.isEmpty()) {
            System.out.println("  ⚠ No hay funciones con asientos disponibles.");
            return;
        }

        // Seleccionar cliente
        Cliente cliente = seleccionarCliente();
        if (cliente == null) return;

        // Mostrar cartelera y seleccionar función
        System.out.println("\n  Funciones disponibles:");
        for (Funcion f : funcionesDisponibles) {
            f.mostrarInfo();
        }

        int idFuncion = Consola.leerEntero("\n  Ingrese el ID de la función: ");
        Funcion funcionElegida = buscarFuncionPorId(idFuncion);

        if (funcionElegida == null) {
            System.out.println("  ⚠ No existe una función con ese ID.");
            return;
        }
        if (!funcionElegida.hayAsientosDisponibles()) {
            System.out.println("  ⚠ La función seleccionada no tiene asientos disponibles.");
            return;
        }

        // Seleccionar asiento
        System.out.println("  Asientos disponibles: " + funcionElegida.getAsientosDisponibles() +
                " (del 1 al " + funcionElegida.getCapacidadTotal() + ")");
        int numeroAsiento = Consola.leerEnteroEnRango(
                "  Ingrese número de asiento: ", 1, funcionElegida.getCapacidadTotal());

        if (funcionElegida.asientoOcupado(numeroAsiento)) {
            System.out.println("  ⚠ El asiento " + numeroAsiento + " ya está ocupado. Elija otro.");
            return;
        }

        // Seleccionar tipo de entrada (Bonus)
        System.out.println("  Tipos de entrada:");
        System.out.println("    1) " + TipoEntrada.NORMAL);
        System.out.println("    2) " + TipoEntrada.ESTUDIANTE);
        int tipoOpcion = Consola.leerEnteroEnRango("  Seleccione tipo (1-2): ", 1, 2);
        TipoEntrada tipo = (tipoOpcion == 1) ? TipoEntrada.NORMAL : TipoEntrada.ESTUDIANTE;

        // Crear y registrar la entrada
        Entrada entrada = new Entrada(cliente, funcionElegida, numeroAsiento, tipo);
        boolean exito = funcionElegida.registrarVenta(entrada);

        if (exito) {
            cliente.agregarEntrada(entrada);
            System.out.println("\n  ✔ ¡Compra exitosa!");
            entrada.mostrarResumen();
        } else {
            System.out.println("  ✖ No se pudo completar la compra. Intente con otro asiento.");
        }
    }

    // ─────────────────────────────────────────────
    // OPCIÓN 4: VER ENTRADAS DEL CLIENTE
    // ─────────────────────────────────────────────

    private void verEntradasCliente() {
        System.out.println("\n── ENTRADAS DEL CLIENTE ───────────────────");

        if (mapaClientes.isEmpty()) {
            System.out.println("  ⚠ No hay clientes registrados.");
            return;
        }

        Cliente cliente = seleccionarCliente();
        if (cliente == null) return;

        List<Entrada> entradas = cliente.getEntradasCompradas();
        if (entradas.isEmpty()) {
            System.out.println("  El cliente '" + cliente.getNombre() + "' no ha comprado entradas.");
            return;
        }

        System.out.println("\n  Entradas de: " + cliente.getNombre());
        for (Entrada e : entradas) {
            e.mostrarResumen();
        }
        System.out.println("  Total gastado: $" + cliente.calcularTotalGastado() + "\n");
    }

    // ─────────────────────────────────────────────
    // OPCIÓN 5: REPORTE DE VENTAS (BONUS)
    // ─────────────────────────────────────────────

    private void mostrarReporteVentas() {
        System.out.println("\n── REPORTE DE VENTAS ──────────────────────");
        int totalGeneral = 0;
        int totalEntradas = 0;

        for (Funcion f : funciones) {
            System.out.println();
            f.mostrarInfoDetallada();
            totalGeneral += f.calcularRecaudacion();
            totalEntradas += f.getEntradasVendidas().size();
        }

        System.out.println("\n  ════════════════════════════════");
        System.out.println("  Total entradas vendidas : " + totalEntradas);
        System.out.println("  Recaudación total       : $" + totalGeneral);
        System.out.println("  ════════════════════════════════\n");
    }

    // ─────────────────────────────────────────────
    // MÉTODOS AUXILIARES
    // ─────────────────────────────────────────────

    /**
     * Muestra la lista de clientes y permite seleccionar uno por nombre.
     * @return el Cliente seleccionado, o null si no se encontró.
     */
    private Cliente seleccionarCliente() {
        System.out.println("  Clientes registrados:");
        // Polimorfismo: recorremos la lista de Persona, mostramos cada uno
        for (Persona p : personas) {
            p.mostrarInfo();  // llamada polimórfica
        }

        String nombreBuscado = Consola.leerTexto("\n  Ingrese el nombre del cliente: ");
        Cliente cliente = mapaClientes.get(nombreBuscado.toLowerCase());

        if (cliente == null) {
            System.out.println("  ⚠ Cliente '" + nombreBuscado + "' no encontrado.");
        }
        return cliente;
    }

    /**
     * Busca una función por su ID.
     * @return la Funcion si existe, null en caso contrario.
     */
    private Funcion buscarFuncionPorId(int id) {
        for (Funcion f : funciones) {
            if (f.getId() == id) {
                return f;
            }
        }
        return null;
    }
}
