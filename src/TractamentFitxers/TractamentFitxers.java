package TractamentFitxers;

import java.io.*;
import java.io.ObjectInputStream.GetField;

import Maquinas.*;
import Treballs.*;
import Usuaris.*;



public class TractamentFitxers {
    private LlistaUsuaris llistaU;
    private LlistaMaquina llistaM;
    private LlistaTreballs llistaT;
    final static int MAX = 50;
    

/**
 * Constructor de la classe TractamentFitxers
 * @param docU nom del fitxer d'usuaris
 * @param docM nom del fitxer de maquines
 * @param docT nom del fitxer de treballs
 * @throws EOFException 
 * @throws IOException
 */    
    public TractamentFitxers(String docU, String docM, String docT) throws EOFException, IOException{
        llistaU = new LlistaUsuaris(MAX);
        llistaM = new LlistaMaquina(MAX);
        llistaT = new LlistaTreballs(MAX);
        llistaU.llegirUsuaris(docU, LlistaUsuaris.comptarUsuaris(docU));
        llistaM.llegirMaquines(docM, LlistaMaquina.comptarMaquines(docM));
        llistaT.llegirTreballs(docT, LlistaTreballs.comptarTreballs(docT));
        
    }

/**
 * Getter de llista d'usuaris
 * @return llista usuaris
 */    
    public LlistaUsuaris getLlistaU() {
        return llistaU;
    }

/**
 * Getter de llista de màquines
 * @return llista de màquines
 */    
    public LlistaMaquina getLlistaM() {
        return llistaM;
    }

/**
 * Getter de llista de treballs
 * @return llista de treballs
 */    
    public LlistaTreballs getLlistaT() {
        return llistaT;
    }

/**
 * Mètode per guardar les llistes als fitxers
 * @param docU nom del fitxer d'usuaris
 * @param docM nom del fitxer de maquines
 * @param docT nom del fitxer de treballs
 * @throws IOException
 */    
    public void guardarDocuments(String docU, String docM, String docT) throws IOException{
        llistaU.escriureUsuaris(docU);
        llistaM.escriureMaquines(docM);
        llistaT.escriureTreballs(docT);
    }

}

