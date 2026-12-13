package Usuaris;

/** Classe jefa dels usuaris del taller. */
public abstract class Usuari {
    private String alies;
    private String nom;
    private String correu;

    /**
     * Crear un usuari amb les seves dades
     * @param alies identificacio o dni del usuari
     * @param nom nom del usuari
     * @param correu correu que tingui
     */
    public Usuari(String alies, String nom, String correu) {
        this.alies = alies;
        this.nom = nom;
        this.correu = correu;
    }

    /** @return alies delusuari */
    public String getAlies() {
        return alies;
    }

    /** @return nom del usuari */
    public String getNom() {
        return nom;
    }

    /** @return correu de l'usuari */
    public String getCorreu() {
        return correu;
    }

    /**
     * Calcula import segons el tipus d usuari
     * @param cost cost d'us de la màquina
     * @return import final
     */
    public abstract double calcularImport(double cost);

    /** @return maxim de treballs pendents o en curs */
    public abstract int getMaxPendents();

    /** @return text amb les dades comunes de l'usuari */
    @Override
    public String toString() {
        return "Àlies: " + alies + ", nom: " + nom + ", correu: " + correu;
    }
}
