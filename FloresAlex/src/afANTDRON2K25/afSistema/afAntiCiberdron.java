package afANTDRON2K25.afSistema;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;


public class afAntiCiberdron implements afIIA {

    // Método para crear archivo CSV con coordenadas y arsenal
    public boolean afCrearArchivo() {
        try {
            FileWriter fw = new FileWriter("floresalex.csv");
            PrintWriter pw = new PrintWriter(fw);

            pw.println("Geoposición;Lunes;Martes;Miércoles;Jueves;Viernes;Tipo Arsenal;Ejemplos");

            // Ejemplos de coordenadas según tu cédula (termina en 74 → Coord-07 y Coord-04)
            pw.println("Coord-01;01-02;;;;;a+;a, aa, aaa");          
            pw.println("Coord-07;;;03-06;;;;abcd*;abcd, abcdd, abcddd"); 
            pw.println("Coord-05;;;;;05-10;abcdt+;abcdt, abcdtt, abcdttt"); 
            pw.println("Coord-00;;;;;;;a+;a, aa");                   
            pw.println("Coord-09;01-02;;;;;ab*;a, ab, abb");        
            pw.println("Coord-02;;02-04;;;;ab*;a, ab, abb");         
            pw.println("Coord-03;;;03-06;;;;abc;abc");             
            pw.println("Coord-04;;;;04-08;;;abcd*;abcd, abcdd");    
            pw.println("Coord-07;;;03-06;;;;abcd*;abcd, abcdd");     
            pw.println("Coord-04;;;;04-08;;;abcdt+;abcdt, abcdtt");  


            pw.close();
            fw.close();

            System.out.println("Archivo floresalex.csv creado correctamente.");
            return true;
        } catch (IOException e) {
            System.out.println("Error al crear archivo: " + e.getMessage());
            return false;
        }
    }


    // Método para presentar coordenada
    public void afPresentarCoordenada() {

        afCrearArchivo();

        // Simulación de carga visual
        String[] formas = {"o0o", "oOo", "0o0", "O0O", "oOo", "o0o"};
        int index = 0;

        for (int i = 0; i <= 100; i++) {
            String forma = formas[index % formas.length];
            System.out.println(forma + " " + i + "%");
            index++;
            try {
                Thread.sleep(30);
            } catch (InterruptedException e) {
                System.out.println("Error en la simulación de carga.");
            }
        }

        // Leer y presentar coordenadas desde el CSV
        System.out.println("\n[+] COORDENADAS UCRANIANAS:");
        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader("floresalex.csv"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println("100%    | " + linea.replace(";", " | "));
            }
        } catch (IOException e) {
            System.out.println("Error al leer archivo: " + e.getMessage());
        }

        
        System.out.println("o0o 100%");
    }



    // Método para crear bomba BBA
    public boolean afCrearBomba() {
        System.out.println("Bomba BBA creada.");
        return true;
    }

    // Método para explotar bomba
    public boolean afExplotarBomba() {
    // Simulación de cuenta regresiva antes de explotar
        for (int i = 3; i >= 1; i--) {
            System.out.println("... " + i);
            try {
                Thread.sleep(500); // medio segundo de pausa
            } catch (InterruptedException e) {
                System.out.println("Error en la cuenta regresiva.");
            }
        }

        
        System.out.println("¡Bomba BBA explotó!");

        return true;
    }


    // Implementación de la interfaz afIIA
    @Override
    public boolean afBuscar(String afTA) {
       
        System.out.println("Buscando arsenal tipo: " + afTA);
       
        if (afTA.startsWith("abcdt") || afTA.startsWith("ab")) {
            System.out.println("Coordenada encontrada, bomba explota.");
            return true;
        }
        System.out.println("No se encontró coincidencia.");
        return false;
    }
}

