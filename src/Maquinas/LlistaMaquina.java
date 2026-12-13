package Maquinas;

import Treballs.*;
import Usuaris.*; 

public class LlistaMaquina {
    private int mida;
    private Maquina llistaMaquina [];
    private int nElem;


/**
 * Constructor de la classe LListaMaquina
 * 
 * @param mida_llista[    Mida màxima de la llista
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
 * Mètode per mostrar les dades d'una maquina amb un cert codi
 * 
 * @param codi  Codi de la maquina que es vol consultar
 * @return  Cadena de text amb les dades de la màquina amb el codi que es passa per paràmetre
 */
    public String dadesMaquina (int codi){
        for (int i = 0; i < nElem; i++){
            if(llistaMaquina[i].getid() == codi){
                return llistaMaquina[i].toString();
            }
        }
        return null;
    }

    
}