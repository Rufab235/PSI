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
     * Retorna tota la taula d'usuaris
     * 
     * @return
     */
    public String mostrarTaulaCompletaUsuaris (){
        String text = "";
        for(int i = 0; i < numUsuaris; i++){
            text += usuaris[i].toString() + "\n";
        }
        return text;
    }

/**
 * Mètode per mostrar la informació dels usuaris d'un tipus
 * 
 * @param tipus     Tipus d'usuari que es vol mostrar
 * @return Cadena de text amb la informació del tipus d'usuari que es passa per paràmetre
 */
    public String mostrarTaulaTipusUsuari (String tipus){
        String text = "";
        boolean trobat = false;
        for (int i = 0; i < numUsuaris; i++){
            if (tipus.equals("Estudiant")&&usuaris[i] instanceof Estudiant){
                text += usuaris[i].toString() + "\n";
                trobat = true;
            }
            else if(tipus.equals("Investigador")&&usuaris[i] instanceof Investigadors){
                text += usuaris[i].toString() + "\n";
                trobat = true;
            }
            else if(tipus.equals("EmpresaExterna")&&usuaris[i] instanceof EmpresaExterna){
                text += usuaris[i].toString() + "\n";
                trobat = true;
            }
        }   
        if (trobat){
            return text;
        } else {
            return "No s'ha trobat cap usuari el tipus indicat";
        }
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
        if(u != null){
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
    * Retorna una nova llista només amb els usuaris d'un tipus.
    *
    * @param tipus nom de la classe a filtrar (per exemple "Estudiant")
    * @return llista amb els usuaris d'aquest tipus, ordenada per àlies
    */
    public LlistaUsuaris filtrarPerTipus(String tipus){
        LlistaUsuaris filtrada = new LlistaUsuaris(usuaris.length);
        for (int i = 0; i < numUsuaris; i++){
            if (usuaris[i].getClass().getSimpleName().equals(tipus)){
                filtrada.afegir(usuaris[i]);
            }
        }
        return filtrada;
    }

    

    /**
     * Funcio que rep una linia y transforma amb els parametres en classe Usuari
     * @param linia
     * @return
     */
    public Usuari liniaUsuaris(String linia){
        String[] trossos = linia.split(";",-1);                        //el primer element es el tipus
        Usuari u = null;
        boolean espaiBlanc = false;
        if(trossos.length == 6){
            for(int i = 0; i<6; i++){
                if(trossos[i].isBlank()) espaiBlanc = true;
            }
            if(!espaiBlanc){
                    if(trossos[0].equals("Estudiant")){
                        try{
                            Integer.parseInt(trossos[5]);
                        }catch(NumberFormatException e){
                            return null;
                        }
                        u = new Estudiant(trossos[1], trossos[2], trossos[3], trossos[4], Integer.parseInt(trossos[5]));
                    }
                    else if (trossos[0].equals("Investigadors")){
                        u = new Investigadors(trossos[1], trossos[2], trossos[3], trossos[4], trossos[5]);
                    }
                    else if(trossos[0].equals("EmpresaExterna")){
                        u = new EmpresaExterna(trossos[1], trossos[2], trossos[3], trossos[4], trossos[5]);
                    }
            }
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
            linia = u.getAlies()+";"+u.getNom()+";"+u.getCorreu()+";"+((Estudiant)u).getEnsenyament()+";"+Integer.toString(((Estudiant)u).getAnyInici());
        }
        else if(u instanceof Investigadors){
            linia = u.getAlies()+";"+u.getNom()+";"+u.getCorreu()+";"+((Investigadors)u).getDepartament()+";"+((Investigadors)u).getCodiProjecte();
        }
        else if(u instanceof EmpresaExterna){
            linia = u.getAlies()+";"+u.getNom()+";"+u.getCorreu()+";"+((EmpresaExterna)u).getCif()+";"+((EmpresaExterna)u).getPersonaContacte();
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
                afegir(liniaUsuaris(entrada.readLine()));
            }
        } finally{
            if(entrada != null){
                entrada.close();
            }
        }
    }

    /**
     * Mètode que compta quants usuaris hi ha al fitxer.
     * @param nom_fit nom del fitxer d'usuaris
     */
    public static int comptarUsuaris(String nom_fit) throws IOException {

        BufferedReader entrada = null;
        int num_usuaris = 0;

        try {
            entrada = new BufferedReader(new FileReader(nom_fit));

            entrada.readLine(); // Saltem la primera línia (format)

            while (entrada.readLine() != null) {
                num_usuaris++;
            }

        } finally {
            if (entrada != null) {
                entrada.close();
            }
        }

        return num_usuaris;
    }

/**
 * Mètode per escriure els usuaris al fitxer
 * @param nom_fit nom del fitxer
 * @throws FileNotFoundException
 * @throws IOException
 */    
    public void escriureUsuaris(String nom_fit) throws FileNotFoundException, IOException{
        BufferedWriter sortida = null;
        String linea = "";
        sortida = new BufferedWriter(new FileWriter(nom_fit));
        try{ 
            //bucle principal escriure al fitxer
            sortida.write("Tipus;Alies;Nom;Correu;Fill1;Fill2");
            sortida.newLine();
            for(int i = 0; i<numUsuaris;i++){
                if(usuaris[i] instanceof Estudiant){
                    linea = "Estudiant;" + usuaris[i].getAlies()+";"+usuaris[i].getNom()+";"+usuaris[i].getCorreu()+";"+((Estudiant)usuaris[i]).getEnsenyament()+";"+Integer.toString(((Estudiant)usuaris[i]).getAnyInici());
                }
                else if(usuaris[i] instanceof Investigadors){
                    linea = "Investigadors;" + usuaris[i].getAlies()+";"+usuaris[i].getNom()+";"+usuaris[i].getCorreu()+";"+((Investigadors)usuaris[i]).getDepartament()+";"+((Investigadors)usuaris[i]).getCodiProjecte();
                
                } 
                else if(usuaris[i] instanceof EmpresaExterna){
                    linea = "EmpresaExterna;" + usuaris[i].getAlies()+";"+usuaris[i].getNom()+";"+usuaris[i].getCorreu()+";"+((EmpresaExterna)usuaris[i]).getCif()+";"+((EmpresaExterna)usuaris[i]).getPersonaContacte();
                }
                sortida.write(linea);
                sortida.newLine();
            }
            
        }finally{
            if(sortida!=null) sortida.close();
        }
        
        
    }
    
/**
 * Mostra per consola tots els usuaris d'una llista.
 *
 * @param llista llista d'usuaris a mostrar
 */
    public static void mostrarUsuaris(LlistaUsuaris llista){
    if (llista.getNumUsuaris() == 0){
        System.out.println("No hi ha usuaris per mostrar");
    } else {
        for (int i = 0; i < llista.getNumUsuaris(); i++){
            System.out.println(llista.getUsuari(i));
        }
    }
    }

    
}

