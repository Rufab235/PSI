public class LlistaUsuaris {
    private Usuari[] usuaris;
    private int numUsuaris;


    /**
     * Crea una llista buida.
     *
     * @param capacitat nombre màxim d'usuaris
     */
    public LlistaUsuaris(int capacitat) {
        usuaris = new Usuari[capacitat];
        numUsuaris = 0;
    }

    /**
     * Busca la posició on és l'usuari amb el mateix àlies. 
     * 
     * @param alies àlies a buscar
     * @return posició de l'usuari amb el mateix àlies, o major
     */
    private int trobarPosicio(String alies){
        int i = 0;
        while (i < numUsuaris && usuaris[i].getAlies().compareTo(alies) < 0) {
            i++;
        }
        return i;
    }

    /**
     * Cerca un usuari per àlies.
     *
     * @param alies àlies de l'usuari
     * @return l'usuari, o null si no hi és
     */
    public Usuari cercar(String alies){
        Usuari trobat = null;
        int pos = trobarPosicio(alies);
        if (pos < numUsuaris && usuaris[pos].getAlies().equals(alies)) {
            trobat = usuaris[pos];
        }
        return trobat;
    }

    /**
     * Afegeix un usuari mantenint l'ordre per àlies.
     *
     * @param u usuari a afegir
     * @return true si s'ha afegit, false si l'àlies ja existeix o la llista és plena
     */
    public boolean afegir(Usuari u){
        boolean afegit = false;
        int pos = trobarPosicio(u.getAlies());
        boolean repetit = (pos < numUsuaris && usuaris[pos].getAlies().equals(u.getAlies()));
        if (!repetit && numUsuaris < usuaris.length) {
            for (int i = numUsuaris; i > pos; i--) {
                usuaris[i] = usuaris[i - 1];
            }
            usuaris[pos] = u;
            numUsuaris++;
            afegit = true;
        }
        return afegit;
    }

    /**
     * @return nombre d'usuaris a la llista
     */
    public int getNumUsuaris() {
        return numUsuaris;
    }
    /**
     * @param i posició de l'usuari a obtenir
     * @return usuari a la posició i
     */
    public Usuari getUsuari(int i) {
        return usuaris[i];
    }
}

