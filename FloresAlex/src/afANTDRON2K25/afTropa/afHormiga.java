package afANTDRON2K25.afTropa;

public abstract class afHormiga implements afIHormiga {
    // Atributos 
    protected String afTipoHormiga;
    protected String afAlimento;

    // Constructor
    public afHormiga(String afTipoHormiga) {
        this.afTipoHormiga = afTipoHormiga;
    }

    // Método
    public abstract boolean afValidarAlimento();

    // Implementación de la interfaz
    @Override
    public boolean afComer(String alimento) {
        this.afAlimento = alimento;
        
        return afValidarAlimento();
    }
}


