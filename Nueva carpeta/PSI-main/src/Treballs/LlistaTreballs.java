package Treballs;

import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LlistaTreballs implements Serializable {
    private Treballs[] llista;
    private int nElem;

    public LlistaTreballs(int mida){
        llista = new Treballs[mida];
        nElem = 0;
    }

    public void afegirTreball(Treballs t){
        if(nElem < llista.length){
            llista[nElem] = t.copia();
            nElem++;
        }
    }
    
    public Treballs obtenirTreball(int id){
        boolean trobat = false;
        int i = 0;
        Treballs t = null;
        while(!trobat && i<nElem){
            if(id == llista[i].getCodi()){
                t = llista[i].copia();
                trobat = true;
            }
            i++;
        }
        return t;
    }

    public void eliminarTeball(int id){
        boolean trobat = false;
        int i = 0;
        while(!trobat && i<nElem){
            if(id == llista[i].getCodi()){
                trobat = true;
            }
            i++;
        }
        if(trobat){
            for(i = i-1; i<nElem-1; i++){
                llista[i] = llista[i+1];
            }
            nElem--;
            llista[nElem] = null;
        }
    }

    public String toString(){
        String string = "";
        for (int i = 0; i<nElem; i++){
            string += llista[i].toString();
        }
        return string;
    }

 /**
  * Mètode que retorna la factura mensual d'un usuari
  * @param alies alies de l'usuari
  * @param mes mes per fer la comprobació
  * @return factura mensual d'un usuari
  */   
    public double facturaMensual(String alies, int mes){
        double cost = 0;
        for(int i = 0; i < nElem; i++){
            if(llista[i].getAlies().equals(alies) && /** Coinxideix el mes de la data */){
                cost += llista[i].costTreball();

            }
        }
        return cost;
    }

/**
 * Mètode que retorna el numero de treballs fets en un mes
 * @param alies alies de l'usuari
 * @param mes mes per fer la comprobació
 * @return num de treballs en un mes per un alies
 */    
    public int numTreballsUnMes(String alies, int mes){
        int num = 0;
        for(int i = 0; i < nElem; i++){
            if(llista[i].getAlies().equals(alies) && /** Coinxideix el mes de la data */){
                num ++; 
            }
        }
        return num;
    }

/**
 * Mètode que retorna el codi de cada treball i el seu import
 * @param alies alies de l'usuari
 * @param mes mes per fer la comprobació
 * @return String amb el codi de cada treball i el seu import
 */    
    public String importTreball(String alies, int mes){
        String text = "";
        for(int i = 0; i < nElem; i++){
            if(llista[i].getAlies().equals(alies) && /** Coinxideix el mes de la data */){
                text += "\nTreball:" + llista[i].getCodi() + "Import: " + llista[i].costTreball(); 
            }
        }
        return text;
    }

    public double costTreball(){
        if(this.getMaterial().equals("Filament")){
            //Calcular coste filament
        } else if(this.getMaterial().equals("Resina"){
            //Calcular coste resina
        } else {
            //Calcular coste láser
        }
    }

    /** 
     * Mètode per llegir el fitxer de treballs
     * 
     * @param nom_fit nom del fitxer
     * @param numtreballs número de lineas a llegir
     */
    public void llegirTreballs(String nom_fit, int num_treballs) throws EOFException, ClassNotFoundException, IOException {

        ObjectInputStream entrada = null;

        try {
            entrada = new ObjectInputStream(new FileInputStream(nom_fit));

            for (int i = 0; i < num_lin; i++) {
                Treballs treball = (Treballs) entrada.readObject();
                afegirTreball(treball);
            }

        } finally {
            if (entrada != null) {
                entrada.close();
            }
        }
    }

    /** 
     * Mètode per llegir el nº de treballs al fitxer serialitzat
     * 
     * @param nom_fit nom del fitxer de treballs
     */
    public static int comptarTreballs(String nom_fit) throws IOException, ClassNotFoundException {

        ObjectInputStream entrada = null;
        int num_treballs = 0;

        try {
            entrada = new ObjectInputStream(new FileInputStream(nom_fit));

            while (true) {
                entrada.readObject();
                num_treballs++;
            }

        } catch (EOFException e) {
            // Hem arribat al final del fitxer.

        } finally {
            if (entrada != null) {
                entrada.close();
            }
        }

        return num_treballs;
    }
    
    /**
     * Funcio per saber quants treballs pendents té una maquina
     * @param codi
     * @return
     */
    public int treballsPendentsMaquina(int codiM){
        int comp = 0;
        for(int i = 0; i<nElem; i++){
            if(llista[i].getCodiMaquina() == codiM) comp++;
        }
        return comp;
    }
    /**
     * Busca el treball en curs d'una màquina.
     *
     * @param codiMaquina codi de la màquina
     * @return el treball en curs, o null si la màquina està lliure
     */
    public Treballs treballEnCurs(int codiMaquina){
        Treballs t = null;
        for(int i = 0; i < nElem; i++){
            if(llista[i].getCodiMaquina() == codiMaquina && llista[i].getEstat() == EstatTreball.EN_CURS){
                t = llista[i];
            }
        }
        return t;
    }
    /**
     * Retorna els treballs pendents d'una màquina, ordenats per data de sol·licitud
     *
     * @param codiMaquina codi de la màquina
     * @return nova llista amb els treballs pendents de la màquina
     */
    public LlistaTreballs pendentsMaquina(int codiMaquina){
        LlistaTreballs llistaPendents = new LlistaTreballs(nElem);
        for(int i = 0; i < nElem; i++){
            if (llista[i].getCodiMaquina() == codiMaquina && llista[i].getEstat() == EstatTreball.PENDENT){
                llistaPendents.afegirTreball(llista[i]);
            }
        }
        llistaPendents.ordenarPerData();
        return llistaPendents;
    }
    /**
     * Ordena la llista per data de sol·licitud, del més antic al més recent.
     */
    private void ordenarPerData(){
        for(int i = 0; i < nElem - 1; i++){
            int min = i;
            for(int j = i + 1; j < nElem; j++){
                if(llista[j].getDataSollicitud().isBefore(llista[min].getDataSollicitud())){
                    min = j;
                }
            }
            Treballs aux = llista[i];
            llista[i] = llista[min];
            llista[min] = aux;
        }
    }

    /**
     * Retorna el nombre de treballs de la llista.
     *
     * @return nombre d'elements
     */
    public int getNelem(){
        return nElem;
    }

    /**
     * Retorna el treball d'una posició.
     *
     * @param i posició 
     * @return treball de la posició i
     */
    public Treballs getTreball(int i){
        return llista[i];
    }
    
}

