package Maquinas;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class LlistaMaquina {
    private int mida;
    private Maquina llistaMaquina [];
    private int nElem;


/**
 * Constructor de la classe LListaMaquina
 * 
 * @param mida_taula    Mida màxima de la llista
 */
    public LlistaMaquina (int mida_taula){
        if(mida_taula > 0){
            llistaMaquina = new Maquina [mida_taula];
            mida = mida_taula;
            nElem = 0;
        }
    }


/**
 * Getter de la mida de la llista
 * 
 * @return La mida de la llista
 */
    public int getMida (){
        return mida;
    }

/**
 * Getter d'una instància de la llista
 * 
 * @param i     Posició de la taula a retornar
 * @return      Instància Maquina de la llista
 */    
    public Maquina getMaquina (int i){
        return llistaMaquina[i];
    }

/**
 * Getter del nombre d'elements a la llista
 * 
 * @return  Nombre d'elements a la llista
 */    
    public int getNelem (){
        return nElem;
    }

/**
 * Mètode per afegir uns instància a la llista de maquines
 * 
 * @param novaMaquina   Instància a afegir a la llista
 */
    public void afegirMaquina (Maquina novaMaquina){
        if (nElem < mida && novaMaquina != null && !existeixCodi(novaMaquina.getid())){
            llistaMaquina[nElem] = novaMaquina ; 
            nElem ++;
        }
    }

/**
 * 
 * @param codi Codi identificador de la maquina
 * @return booleà si existeix el codi o no
 */
    public boolean existeixCodi (int codi){
        boolean existeix = false;
        for (int i = 0; i < nElem; i++){
            if(llistaMaquina[i].getid() == codi){
                return true;
            }
        }
        return existeix;
    }

/**
 * Mètode que indica si una maquina es troba disponible o no
 * @param codi codi identificador de la maquina
 * @return un booleà que indica si es troba disponible o no
 */    
    public boolean maquinaDisponible(int codi){
        boolean disponible = true;
        for(int i = 0; i < nElem; i++){
            if(llistaMaquina[i].getid() == codi){
                if(llistaMaquina[i].getUsant() == true){
                    disponible = false;
                }
            }
        }
        return disponible;
    }

/**
 * Mètode per mostrar la informació de tota la llista
 * 
 * @return Cadena de text amb la informació de totes les maquines de la llista
 */    
    public String mostrarTaulaCompletaMaquines (){
        String text = "";
        for(int i = 0; i < nElem; i++){
            text += llistaMaquina[i].toString() + "\n";
        }
        return text;
    }

/**
 * Mètode per mostrar la informació de les maquines d'un tipus
 * 
 * @param tipus     Tipus de maquina que es vol mostrar
 * @return Cadena de text amb la informació del tipus de màquina que es passa per paràmetre
 */
    public String mostrarTaulaTipusMaquina (String tipus){
        String text = "";
        boolean trobat = false;
        for (int i = 0; i < nElem; i++){
            if (tipus.equals("Filament")&&llistaMaquina[i] instanceof Filament){
                text += llistaMaquina[i].toString() + "\n";
                trobat = true;
            }
            else if(tipus.equals("ImpresoraResina")&&llistaMaquina[i] instanceof ImpresoraResina){
                text += llistaMaquina[i].toString() + "\n";
                trobat = true;
            }
            else if(tipus.equals("TalladoraLaser")&&llistaMaquina[i] instanceof TalladoraLaser){
                text += llistaMaquina[i].toString() + "\n";
                trobat = true;
            }
        }   
        if (trobat){
            return text;
        } else {
            return "No s'ha trobat cap màquina el tipus indicat";
        }
    }

/**
* Métode per obtenir l'instància d'una certa màquina amb codi
* @param codi
* @return
*/
    public Maquina obtenirMaquina(int codi){
        for (int i = 0; i < nElem; i++){
            if(llistaMaquina[i].getid() == codi){
                return llistaMaquina[i];
            }
        }
        return null;
    }

/**
 * Mètode per mostrar les dades d'una maquina amb un cert codi
 * 
 * @param codi  Codi de la maquina que es vol consultar
 * @return  Cadena de text amb les dades de la màquina amb el codi que es passa per paràmetre
 */
    public String dadesMaquina (int codi){
        
        return obtenirMaquina(codi).toString();
    }


    
/**
* Retorna una nova llista només amb les màquines d'un tipus.
* 
* @param tipus tipus de màquina a filtrar
* @return nova llista amb les màquines del tipus indicat
*/
    public Maquina liniaMaquina(String linia){
        String[] trossos = linia.split(";");
        Maquina m = null;
        if (trossos[0].equals("Filament")){
            m = new Filament(Integer.parseInt(trossos[1]), trossos[2], Integer.parseInt(trossos[3]), Boolean.parseBoolean(trossos[4]), Double.parseDouble(trossos[5]), Double.parseDouble(trossos[6]), Double.parseDouble(trossos[7]), Double.parseDouble(trossos[8]));
        } else if (trossos[0].equals("ImpresoraResina")){
            m = new ImpresoraResina(Integer.parseInt(trossos[1]), trossos[2], Integer.parseInt(trossos[3]), Boolean.parseBoolean(trossos[4]), Double.parseDouble(trossos[5]), Double.parseDouble(trossos[6]));
        } else if (trossos[0].equals("TalladoraLaser")){
            m = new TalladoraLaser(Integer.parseInt(trossos[1]), trossos[2], Integer.parseInt(trossos[3]), Boolean.parseBoolean(trossos[4]), Double.parseDouble(trossos[5]), Double.parseDouble(trossos[6]), Double.parseDouble(trossos[7]));
        }
        return m;
    }

/**
 * Mètode per comprovar si una maquina és compatible amb un treball
 * @param codi codi de la màquina
 * @param material material del treball
 * @return booleà que indica si és compatible
 */    
    public boolean maquinaCompatible(int codi, String material){
        Maquina maquina = obtenirMaquina(codi);
        if(maquina.getModel().equals(material)){
            return true;
        }
        return false;
    }

/**
 * Mètode per comprovar que la durada i el material son correctes 
 * @param codi codi de la màquina
 * @param durada durada del treball
 * @param quantitat quantitat de material
 * @param diametre diametre del treball
 * @return booleà que indica si és correcte o no
 */    
    public boolean duradaMaterialCorrectes (int codi, double durada, double quantitat, double diametre){
        Maquina maquina = obtenirMaquina(codi);
        if(maquina.getModel().equals("TalladoraLaser") || maquina.getModel().equals("ImpresoraResina")){
            return maquina.superaLimits(durada, quantitat);
        } else {
            return maquina.superaLimits(durada, quantitat, diametre);
        }
    }

/**
 * Mètode per calcular el cost d'un treball
 * @param codi codi de la màquina
 * @param durada durada del treball
 * @param quantMaterial quantitat de material
 * @return el cost d'un treball
 */    
    public double costTreball (int codi, double durada, double quantMaterial){
        Maquina maquina = obtenirMaquina(codi);
        return maquina.calcularCost(durada, quantMaterial);
    }

/**
* Funcio per passar una variable tipus maquina a linia
* 
* @param m
* @return linia amb els parametres de la maquina
*/
    public String maquinaLinia(Maquina m){
        String linia = "";
        if (m instanceof Filament){
            linia = "Filament;" + m.getlaboratori() + ";" + m.getModel() + ";" + m.getid() + ";" + m.getUsant() + ";" + ((Filament) m).getAmplada() + ";" + ((Filament) m).getProfunditat() + ";" + ((Filament) m).getAltura() + ";" + ((Filament) m).getDiamFil();
        } else if (m instanceof ImpresoraResina){
            linia = "ImpresoraResina;" + m.getlaboratori() + ";" + m.getModel() + ";" + m.getid() + ";" + m.getUsant() + ";" + ((ImpresoraResina) m).getCapacitat() + ";" + ((ImpresoraResina) m).getResolucio();
        } else if (m instanceof TalladoraLaser){
            linia = "TalladoraLaser;" + m.getlaboratori() + ";" + m.getModel() + ";" + m.getid() + ";" + m.getUsant() + ";" + ((TalladoraLaser) m).getPotencia() + ";" + ((TalladoraLaser) m).getAmplada() + ";" + ((TalladoraLaser) m).getProfunditat();
        }
        return linia;
    }

/**
 * Mètode per comptar el num de màquines al fitxer
 * @param nomFit nom del fitxer
 * @return num de màquines
 */    
    public static int comptarMaquines(String nomFit){
        int comp = 0;
        return comp;
    }

/**
* Rep el nom del fitxer, quantes linies vol llegir i ho transforma en una taula de maquines
* 
* @param nomFitxer     Nom del fitxer a llegir
* @param numLinies     Nombre de linies a llegir del fitxer
*/
    public void llegirMaquines(String nomFitxer) throws IOException{
        BufferedReader entrada = null;
        try {
            entrada = new BufferedReader(new FileReader(nomFitxer));
            String linia = entrada.readLine();
            while (linia != null){
                afegirMaquina(liniaMaquina(linia));
                linia = entrada.readLine();
            }
        } finally{
            if(entrada != null){
                entrada.close();
            }
        }
    }

/**
* Rep el nom del fitxer, quantes linies vol escriure i ho transforma en una taula de maquines
* 
* @param nomFitxer Nom del fitxer a escriure
*/
    public void escriureMaquines(String nomFitxer) throws FileNotFoundException, IOException{
        BufferedWriter sortida = null;
        String linia = "";
        sortida = new BufferedWriter(new FileWriter(nomFitxer));
        try{
            //bucle principal escriure al fitxer
            for(int i = 0; i<nElem;i++){
                if (llistaMaquina[i] instanceof Filament){
                    linia = "Filament;" + llistaMaquina[i].getlaboratori() + ";" + llistaMaquina[i].getModel() + ";" + llistaMaquina[i].getid() + ";" + llistaMaquina[i].getUsant() + ";" + ((Filament) llistaMaquina[i]).getAmplada() + ";" + ((Filament) llistaMaquina[i]).getProfunditat() + ";" + ((Filament) llistaMaquina[i]).getAltura() + ";" + ((Filament) llistaMaquina[i]).getDiamFil();
                } else if (llistaMaquina[i] instanceof ImpresoraResina){
                    linia = "ImpresoraResina;" + llistaMaquina[i].getlaboratori() + ";" + llistaMaquina[i].getModel() + ";" + llistaMaquina[i].getid() + ";" + llistaMaquina[i].getUsant() + ";" + ((ImpresoraResina) llistaMaquina[i]).getCapacitat() + ";" + ((ImpresoraResina) llistaMaquina[i]).getResolucio();
                } else if (llistaMaquina[i] instanceof TalladoraLaser){
                    linia = "TalladoraLaser;" + llistaMaquina[i].getlaboratori() + ";" + llistaMaquina[i].getModel() + ";" + llistaMaquina[i].getid() + ";" + llistaMaquina[i].getUsant() + ";" + ((TalladoraLaser) llistaMaquina[i]).getPotencia() + ";" + ((TalladoraLaser) llistaMaquina[i]).getAmplada() + ";" + ((TalladoraLaser) llistaMaquina[i]).getProfunditat();
                }
                sortida.write(linia);
                sortida.newLine();
            }

        }finally{
            if(sortida!=null) sortida.close();
        }
    }



}