package afANTDRON2K25.afTropa;

import java.util.Arrays;
import java.util.HashSet;

import java.util.Set;

public class afHzangano extends afHormiga {

    private static final Set<String> ALIMENTOS_VALIDOS = new HashSet<>(
    Arrays.asList("azucar", "hojas", "semillas", "nectar", "proteina")
    );

    public afHzangano() {
        super("afHzangano");
    }

    @Override
    public boolean afValidarAlimento() {
        return afAlimento != null && ALIMENTOS_VALIDOS.contains(afAlimento.toLowerCase());
    }

    public boolean afVivir(String alimento) {
        this.afAlimento = alimento;
        if (afValidarAlimento()) {
            System.out.println(afTipoHormiga + " VIVE al comer: " + afAlimento);
            return true;
        }
        System.out.println(afTipoHormiga + " NO PUEDE VIVIR con: " + afAlimento);
        return false;
    }

    public boolean afMorir(String alimento) {
        this.afAlimento = alimento;
        if (!afValidarAlimento()) {
            System.out.println(afTipoHormiga + " MUERE por alimento inválido: " + afAlimento);
            return true;
        }
        System.out.println(afTipoHormiga + " NO MUERE (alimento válido): " + afAlimento);
        return false;
    }
}


