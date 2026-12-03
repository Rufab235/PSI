public class Estudiant extends Usuari{
   
    private String ensenyament;
    private int anyInici;

     public Estudiant(String alies, String nom, String correu, String ensenyament, int anyInici) {
        super(alies, nom, correu);
        this.ensenyament = ensenyament;
        this.anyInici = anyInici;
    }

     /**
     * @return l'ensenyament de l'estudiant
     */
    public String getEnsenyament() {
        return ensenyament;
    }
    /**
     * @return l'any d'inici dels estudis
     */
    public int getAnyInici() {
        return anyInici;
    }

    /**
     * Calcula l'import final aplicant un 50% de descompte.
     *
     * @param cost cost d'ús del treball
     * @return la meitat del cost
     */
    @Override
    public double calcularImport(double cost) {
        return cost * 0.5;
    }

    /**
     * @return nombre màxim de treballs pendents (2)
     */
    @Override
    public int getMaxPendents() {
        return 2;
    }

    /**
     * @return text amb les dades de l'usuari i les pròpies de l'estudiant
     */
    @Override
    public String toString() {
        return super.toString() + ", ensenyament: " + ensenyament + ", any d'inici: " + anyInici;
    }
}
























