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

