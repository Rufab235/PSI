package Usuaris;
import java.io.*;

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
    /**
     * Funcio que rep una linia y transforma amb els parametres en classe Usuari
     * @param linia
     * @return
     */
    public Usuari liniaUsuaris(String linia){
        String[] trossos = linia.split(";");                        //el primer element es el tipus
        Usuari u = null;
        if(trossos[0].equals("Estudiant")){
            u = new Estudiant(trossos[1], trossos[2], trossos[3], trossos[4], Integer.parseInt(trossos[5]));
        }
        else if (trossos[0].equals("Investigador")){
            u = new Investigadors(trossos[1], trossos[2], trossos[3], trossos[4], trossos[5]);
        }
        else{
            u = new EmpresaExterna(trossos[1], trossos[2], trossos[3], trossos[4], trossos[5]);
        }
        
        return u;
    }

    /**
     * Funcio per passar una variable tipus usuaris a linia
     * @param u
     * @return
     */
    public String usarisLinia(Usuari u){
        String linia = "";
        if(u instanceof Estudiant){
            linia = u.alies+";"+u.nom+";"+u.correu+";"+u.ensenyament+";"+Integer.toString(u.anyInici);
        }
        else if(u instanceof Investigadors){
            linia = u.alies+";"u.nom+";"+u.correu+";"+u.departament+";"+u.codiProjecte;
        }
        else if(u instanceof EmpresaExterna){
            linia = u.alies+";"+u.nom+";"+u.correu+";"+u.cif+";"+u.contacte;
        }
        return linia;

    }

    /**
     * Rep el nom del fitxer, quantes linies vol llegir i ho transforma en una taula d'usuaris
     * @param nom_fit
     * @param num_lin
     */
    public void llegirUsuaris(String nom_fit, int num_lin)throws EOFException, ClassNotFoundException, IOException{
        BufferedReader entrada = null;
        try {
            entrada = new BufferedReader(new FileReader(nom_fit));
            entrada.readLine();             //la primera linia indica el format de l'arxiu, llavors la saltem
            for(int i = 0; i<num_lin;i++){
                usuaris[i] = liniaUsuaris(entrada.readLine());
            }
        } finally{
            if(entrada != null){
                entrada.close();
            }
        }
    }

    public void escriureUsuaris(String nom_fit) throws FileNotFoundException{
        BufferedWriter sortida = null;
        String linea = "";
        sortida = new BufferedWriter(new FileWriter(nom_fit));
        if(sortida != null){ 
            //bucle principal escriure al fitxer
            sortida.write("Tipus;Alies;Nom;Correu;Fill1;Fill2");
            for(int i = 0; i<numUsuaris;i++){
                if(usuaris[i] instanceof Estudiant){
                    linea = "Estudiant;" + usuaris[i].alies+";"+usuaris[i].nom+";"+usuaris[i].correu+";"+usuaris[i].ensenyament+";"+Integer.toString(usuaris[i].anyInici);
                }
                else if(usuaris[i] instanceof Investigadors){
                    linea = "Investigador;" + usuaris[i].alies+";"+usuaris[i].nom+";"+usuaris[i].correu+";"+usuaris[i].departament+";"+usuaris[i].codiProjecte;
                
                } 
                else if(usuaris[i] instanceof EmpresaExterna){
                    linea = "Empresa Externa;" + usuaris[i].alies+";"+usuaris[i].nom+";"+usuaris[i].correu+";"+usuaris[i].cif+";"+usuaris[i].personaContacte;
                }
                sortida.write(linea);
                sortida.newLine();
            }
            sortida.close();
        }
        else throw new FileNotFoundException("El fitxer no existeix");
        
    
}

