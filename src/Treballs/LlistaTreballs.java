package Treballs;

import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.Serializable;

public class LlistaTreballs implements Serializable {
    private Treballs[] llista;
    private int nElem;

    public LlistaTreballs(int mida){
        llista = new Treballs[mida];
        nElem = 0;
    }

    public void afegirTreball(Treball t){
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
            if(id == taula[i].id){
                t = taula[i].copia();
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
            if(id == taula[i].id){
                trobat = true;
            }
            i++;
        }
        if(trobat){
            for(i = i-1; i<nElem; i++){
                taula[i] = taula[i+1];
            }
            nElem--;
            taula[nElem] = null;
        }
    }

    public String toString(){
        String string = "";
        for (int i = 0; i<nElem; i++){
            string += llista[i].toString;
        }
        return string;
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
                afegirTreballs(treball);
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

