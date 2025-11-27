package afANTDRON2K25.afObjetivo;

public class afArsenal {
    // Atributos
    private String TA;          // Tipo de arsenal
    private String coordenada;  // Coordenada asociada

    // Constructor
    public afArsenal(String TA, String coordenada) {
        this.TA = TA;
        this.coordenada = coordenada;
    }

    // Método para explotar arsenal SIN parámetros
    public boolean afExplotarArsenal() {
        System.out.println("Evaluando arsenal en coordenada: " + coordenada);

        // Autómata para abcd* (dígito 7)
        if (TA.matches("abcdd*")) {
            System.out.println("Cadena aceptada por Coord-07 (abcd*). ¡Arsenal explotó!");
            return true;
        }

        // Autómata para abcdt+ (dígito 4)
        if (TA.matches("abcdt+")) {
            System.out.println("Cadena aceptada por Coord-04 (abcdt+). ¡Arsenal explotó!");
            return true;
        }

        // Si no pertenece a ninguno de los lenguajes
        System.out.println("Cadena no aceptada, arsenal no explota.");
        return false;
    }
}

