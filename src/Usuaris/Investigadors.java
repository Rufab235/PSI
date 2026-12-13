package Usuaris;

public class Investigadors extends Usuari{

    private String departament;
    private String codiProjecte;

/**
 * Constructor de la classe Investigadors
 * @param alies alies de l'usuari
 * @param nom nom de l'usuari
 * @param correu correu de l'usuari
 * @param departament departament de l'usuari
 * @param codiProjecte codi del projecte
 */    
    public Investigadors(String alies, String nom, String correu, String departament, String codiProjecte) {
        super(alies, nom, correu);
        this.departament = departament;
        this.codiProjecte = codiProjecte;
    }

    /**
     * @return el departament de l'investigador
     */
    public String getDepartament() {
        return departament;
    }

    /**
     * @return el codi del projecte de recerca
     */
    public String getCodiProjecte() {
        return codiProjecte;
    }

    /**
     * Calcula l'import final. Els PDI no tenen descompte ni recàrrec.
     *
     * @param cost cost d'ús del treball
     * @return el mateix cost, sense modificar
     */
    @Override
    public double calcularImport(double cost) {
        return cost;
    }

     /**
     * @return nombre màxim de treballs pendents (5)
     */
    @Override
    public int getMaxPendents() {
        return 5;
    }

    /**
     * @return text amb les dades de l'usuari i les pròpies del PDI
     */
    @Override
    public String toString() {
        return super.toString() + ", departament: " + departament + ", projecte: " + codiProjecte;
    }

}
