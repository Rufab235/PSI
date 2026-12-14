package Treballs;

import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Date;


import Maquinas.*;
import Usuaris.LlistaUsuaris;

public class LlistaTreballs implements Serializable {
    private Treballs[] llista;
    private int nElem;

/**
 * Constructor de la classe LlistaTreballs
 * @param mida mida de la llista
 */    
    public LlistaTreballs(int mida){
        llista = new Treballs[mida];
        nElem = 0;
    }

    /**
     * Funcio que a partir del codi d'un treball comprova si existeix
     * @param codi
     * @return
     */
    public boolean existeixTreball(int codi){
        boolean existeix = false;
        int i = 0;
        while(i<nElem && !existeix){
            if(codi == llista[i].getCodi()) existeix = true;
            i++;
        }
        return existeix;
    }
/**
 * Mètode per afegir un treball, no pot estar repetit
 * @param t Instància de treball a afegir
 */    
    public void afegirTreball(Treballs t){
        if(nElem < llista.length && !existeixTreball(t.getCodi())){
            llista[nElem] = t.copia();
            nElem++;
            ordenarPerData();
        }
    }
    
/**
 * Mètode per obtenir un treball
 * @param id codi identificador del treball
 * @return Instància trobada o null si no s'ha trobat
 */    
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

/**
 * Mètode per eliminar un treball de la llista
 * @param id codi identificador del treball
 * @return Un booleà indicant si s'ha eliminat o no
 */    
    public boolean eliminarTreball(int id){
        boolean trobat = false;
        int i = 0;
        while(!trobat && i<nElem){
            if(id == llista[i].getCodi() && llista[i].getEstat() == EstatTreball.PENDENT){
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
        return trobat;
    }

/**
 * Mètode toString
 * @see java.lang.Object#toString()
 */    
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
 * Mètode per mostrar la taula completa de LlistaTreballs
 * @return cadena de text amb la informació
 */    
    public String mostrarTaulaCompletaTreballs (){
        String text = "";
        for(int i = 0; i < nElem; i++){
            text += llista[i].toString() + "\n";
        }
        return text;
    }

/**
 * Mètode que retorna els treballs pendents d'un usuari
 * @param alies alies de l'usuari
 * @return cadena de text amb els treballs pendents
 */  
    public String treballsPendentsUsuari (String alies){
        String text = "";
        for(int i = 0; i < nElem; i++){
            if(llista[i].getAliesUsuari().equals(alies) && llista[i].getEstat() != EstatTreball.ACABAT){
                text+= "\n" + llista[i].toString();
            }
        }
        return text;
    }

    public int numTreballsPendentsUsuari (String alies){
        int comp = 0;
        for(int i = 0; i < nElem; i++){
            if(llista[i].getAliesUsuari().equals(alies) && llista[i].getEstat() != EstatTreball.ACABAT){
                comp++;
            }
        }
        return comp;
    }

/**
 * Mètode per iniciar un treball que estaba pendent
 * @param id codi identificador de la maquina
 */    
    public void iniciarSeguentTreballPendent(Maquina maquina){
        int i = 0;
        while (!maquina.getUsant() && i<nElem) {
            if(llista[i].getCodiMaquina() == maquina.getid() && llista[i].getEstat() == EstatTreball.PENDENT){
                try {
                llista[i].iniciar();
                maquina.setUsant(true);
                } catch (Exception e) {
                e.printStackTrace();
                }
                break;
            }    
            i++;
        }
    }

/**
 * Mètode per finalitzar un treball en curs
 * @param id codi identificador del treball
 */    
    public void finalitzarTreball(Maquina maquina, LocalDateTime dataActual){
        int i = 0;
        while(i<nElem && maquina.getUsant()){
            if(llista[i].getCodiMaquina() == maquina.getid() && llista[i].getEstat() == EstatTreball.EN_CURS){
                try{
                    llista[i].finalitzar(dataActual);
                    maquina.setUsant(false);
                }catch (Exception e){
                     e.printStackTrace();
                }
            }
            i++;
        }
    }

/**
 * Mètode per mostrar els treballs pendents agrupats per tipus de màquina
 * @return cadena de text amb els treballs pendents per tipus de màquina
 */    
    public String treballsPendents(LocalDateTime dataActual){
        String treballsFil = "\n Maquina de filament: \n";
        String treballsResina = "\n Maquina de resina: \n";
        String treballsLaser = "\n Maquina de laser: \n";
        String text = "";
        long datatreball;
        for(int i = 0; i < nElem; i++){
            if(llista[i].getMaterial().equals("filament") && llista[i].getEstat() != EstatTreball.ACABAT){
                datatreball = ChronoUnit.DAYS.between(llista[i].getDataSollicitud(), dataActual);
                treballsFil += llista[i].toString() + "Han passat" + datatreball + "dies";
            }
            if(llista[i].getMaterial().equals("resina") && llista[i].getEstat() != EstatTreball.ACABAT){
                datatreball = ChronoUnit.DAYS.between(llista[i].getDataSollicitud(), dataActual);
                treballsResina += llista[i].toString() + "Han passat" + datatreball + "dies";
            }
            if(llista[i].getMaterial().equals("cap") && llista[i].getEstat() != EstatTreball.ACABAT){
                datatreball = ChronoUnit.DAYS.between(llista[i].getDataSollicitud(), dataActual);
                treballsLaser += llista[i].toString() + "Han passat" + datatreball + "dies";
            }
        }
        text = treballsFil + treballsResina + treballsLaser;
        return text;
    }

/**
 * Mètode per mostrar les hores d'us entre dues dates de cada màquina
 * @param data1 primera data
 * @param data2 segona data
 * @return cadena de text amb les hores d'us de cada màquina
 */    
    public String horesUsEntreDuesDates(LocalDateTime data1, LocalDateTime data2, LlistaMaquina llistaM){
        
        String text = "";
        double hores;
        for(int i = 0; i < llistaM.getNelem(); i++){
            hores = 0;
            for(int j = 0; j < nElem; j++){
                if(llista[j].getCodiMaquina() == llistaM.getMaquina(i).getid() && llista[j].getEstat() == EstatTreball.ACABAT){
                    if(!llista[j].getDataFi().toLocalDate().isAfter(data2.toLocalDate()) 
                        && !llista[j].getDataFi().toLocalDate().isBefore(data1.toLocalDate())){
                        hores += llista[j].getDurada(); 
                    }
                }
            }
            text += "\n Codi maquina:" + llistaM.getMaquina(i).getid() + "Hores ús totals:" + hores;
        
            }
            
        return text;
    }

/**
 * Mètode auxiliar per comprobar si ja s'ha consultat una maquina
 * @param codi codi identificador de la màquina
 * @param maquines taula amb les maquines consultades
 * @param nMaquines número de màquines consultades
 * @return un booleà indicant si s'ha consultat o no una maquina
 */    
    public boolean maquinaConsultada(int codi, int[] maquines, int nMaquines){
        for(int i = 0; i < nMaquines; i++){
            if(maquines[i] == codi){
                return true;
            }
        }
        return false;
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
            if(llista[i].getCodiMaquina() == codiM && llista[i].getEstat() != EstatTreball.ACABAT) comp++;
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
            if (llista[i].getCodiMaquina() == codiMaquina && (llista[i].getEstat() == EstatTreball.PENDENT)){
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

