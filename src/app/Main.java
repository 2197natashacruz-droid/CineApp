package app;

import service.CineService;

/**
 * Punto de entrada de la aplicación CineApp.
 * No contiene lógica de negocio: solo instancia y lanza el servicio principal.
 */
public class Main {

    public static void main(String[] args) {
        CineService cine = new CineService();
        cine.iniciar();
    }
}
