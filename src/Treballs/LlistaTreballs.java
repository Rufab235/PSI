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
 * Mètode per llegir els treballs d'un fitxer Serialitzable
 */
    public void llegirTreballs() {
        
        ObjectInputStream entrada;

        try {
            entrada = new ObjectInputStream(new FileInputStream("treballs.dat"));

            Treballs treball;
            while(true){
                treball = (Treballs) entrada.readObject();
                afegirTreball(treball);
            }

        } catch (EOFException e) {

            System.out.println("S'han llegit tots els treballs.");

        } catch (IOException e) {

            System.out.println("Error en llegir el fitxer de treballs.");

        } catch (ClassNotFoundException e) {

            System.out.println("No s'ha trobat la classe Treball.");
        } finally {
           try {
            if(entrada != null){
                 entrada.close();
            }
           } catch (IOException e) {
             System.out.println("Error en obrir el fitxer de treballs.");
           }
        }
    }

    
}

