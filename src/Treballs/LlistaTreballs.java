package Treballs;

import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import Maquinas.LlistaMaquina;
import Usuaris.LlistaUsuaris;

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
    public String facturaMensual(String alies, int mes, int any, LlistaMaquina llistaM, LlistaUsuaris llistaU){
        double cost = 0;
        String factura = "";
        for(int i = 0; i < nElem; i++){
            if(llista[i].getAliesUsuari().equals(alies) && llista[i].getDataFi() != null &&
            llista[i].getDataFi().getMonthValue() == mes && any==llista[i].getDataFi().getYear()){
                cost += llista[i].costTreball(llistaM, llistaU);
                factura += llista[i].toString() + "\n Cost treball : " + llista[i].costTreball(llistaM, llistaU)+"\n\n";

            }
        }
        factura+="COST TOTAL: "+ cost;
        return factura;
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

    /** Mètode per llegir el fitxer de treballs
     * 
     * @param nom_fit nom del fitxer
     * @param numtreballs número de lineas a llegir
     */
    public void llegirTreballs(String nom_fit, int num_treballs) throws EOFException, ClassNotFoundException, IOException {

        ObjectInputStream entrada = null;

        try {
            entrada = new ObjectInputStream(new FileInputStream(nom_fit));

            for (int i = 0; i < num_treballs; i++) {
                Treballs treball = (Treballs) entrada.readObject();
                afegirTreball(treball);
            }

        } finally {
            if (entrada != null) {
                entrada.close();
            }
        }
    }

    /** Mètode per llegir el nº de treballs al fitxer serialitzat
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

    
}

