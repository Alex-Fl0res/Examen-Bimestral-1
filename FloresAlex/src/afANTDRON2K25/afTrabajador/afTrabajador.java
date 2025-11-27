package afANTDRON2K25.afTrabajador;

import java.util.Scanner;

public class afTrabajador {
    private final String afCedula = "1750923474";

    public void afEntrarSistema() {
        try (Scanner sc = new Scanner(System.in)) {
            String entrada;

            System.out.println("======================================");
            System.out.println("   Bienvenido al Proyecto ANTDron2K25 ");
            System.out.println("======================================");

            do {
                System.out.println("Ingrese su cédula (ejemplo: " + afCedula + "):");
                entrada = sc.nextLine();

                if (!entrada.equals(afCedula)) {
                    System.out.println("Cédula no encontrada, intente otra vez.\n");
                }
            } while (!entrada.equals(afCedula));

            System.out.println("Acceso concedido. ¡Bienvenido al sistema!");
        }
    }
}


