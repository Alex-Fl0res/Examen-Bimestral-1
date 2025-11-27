package afANTDRON2K25.afLanzador;

import java.util.Scanner;
import afANTDRON2K25.afTrabajador.afTrabajador;
import afANTDRON2K25.afSistema.afAntiCiberdron;
import afANTDRON2K25.afTropa.afHzangano;
import afANTDRON2K25.afObjetivo.afArsenal;

public class afMain {
    public static void main(String[] args) {
        // 1. Arranque con trabajador
        afTrabajador trabajador = new afTrabajador();
        trabajador.afEntrarSistema();

        // 2. Menú de opciones
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n===== MENÚ PRINCIPAL =====");
            System.out.println("1. Ver expedientes");
            System.out.println("2. Solicitar soldado");
            System.out.println("3. Explotar arsenal enemigo");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    // Expedientes
                    System.out.println("\n===== EXPEDIENTE =====");
                    System.out.println("Nombre: Alex Flores");
                    System.out.println("Cédula: 1750923474\n");

                    afAntiCiberdron sistema = new afAntiCiberdron();
                    sistema.afPresentarCoordenada();
                    break;

                case 2:
                    // Solicitar soldado
                    System.out.println("\n===== SOLICITAR SOLDADO =====");
                    afHzangano hz = new afHzangano();

                    System.out.print("Ingrese alimento para el Hzangano: ");
                    String alimento = sc.nextLine();

                    hz.afVivir(alimento);
                    hz.afMorir(alimento);
                    break;

                case 3:
                    // Explotar arsenal enemigo
                    System.out.println("\n===== EXPLOTAR ARSENAL ENEMIGO =====");
                    String cedula = "1750923474";

                    // recorrer cada dígito de la cédula
                    for (int i = 0; i < cedula.length(); i++) {
                        char digito = cedula.charAt(i);
                        String coord = "Coord-" + (i + 1);

                        // ejemplo de cadena asociada (puedes variar según tu lógica)
                        String cadena = (digito == '7') ? "abcdd" :
                                        (digito == '4') ? "abcdtt" :
                                        "xyz"; // no válido

                        afArsenal arsenal = new afArsenal(cadena, coord);
                        boolean resultado = arsenal.afExplotarArsenal();

                        if (!resultado) {
                            System.out.println("Coordenada " + (i + 1) + " no coincide, la bomba no explotó y el arsenal no se destruyó.\n");
                        }
                    }
                    break;

                case 4:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida, intente otra vez.");
            }
        } while (opcion != 4);

        sc.close();
    }
}

