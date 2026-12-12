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

    public boolean eliminarTeball(int id){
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

    public String toString(){
        String string = "";
        for (int i = 0; i<nElem; i++){
            string += llista[i].toString();
        }
        return string;
    }

    public String mostrarTaulaCompletaTreballs (){
        String text = "";
        for(int i = 0; i < nElem; i++){
            text += llista[i].toString() + "\n";
        }
        return text;
    }

    public String treballsPendentsUsuari (String nom){
        String text = "";
        for(int i = 0; i < nElem; i++){
            if(llista[i].getAliesUsuari().equals(nom) && llista[i].getEstat() == EstatTreball.PENDENT){
                text+= "\n" + llista[i].toString();
            }
        }
        return text;
    }

    public void iniciarTreball(int id){
        for(int i = 0; i < nElem; i++){
            if(llista[i].getCodiMaquina() == id && llista[i].getEstat() == EstatTreball.PENDENT){
                try {
                llista[i].iniciar();
                } catch (Exception e) {
                e.printStackTrace();
                }
                break;
            }    
        }
    }

    public void finalitzarTreball(int id){
        for(int i = 0; i < nElem; i++){
            if(llista[i].getCodiMaquina() == id && llista[i].getEstat() == EstatTreball.EN_CURS){
                try{
                    llista[i].finalitzar(LocalDateTime.now());
                }catch (Exception e){
                     e.printStackTrace();
                }
            }
        }
    }

    public String treballsPendents(){
        String treballsFil = "\n Maquina de filament: \n";
        String treballsResina = "\n Maquina de resina: \n";
        String treballsLaser = "\n Maquina de laser: \n";
        String text = "";
        long datatreball;
        for(int i = 0; i < nElem; i++){
            if(llista[i].getMaterial().equals("filament") && llista[i].getEstat() == EstatTreball.PENDENT){
                datatreball = ChronoUnit.DAYS.between(llista[i].getDataSollicitud(), LocalDateTime.now());
                treballsFil += llista[i].toString() + "Han passat" + datatreball + "dies";
            }
            if(llista[i].getMaterial().equals("resina") && llista[i].getEstat() == EstatTreball.PENDENT){
                datatreball = ChronoUnit.DAYS.between(llista[i].getDataSollicitud(), LocalDateTime.now());
                treballsResina += llista[i].toString() + "Han passat" + datatreball + "dies";
            }
            if(llista[i].getMaterial().equals("cap") && llista[i].getEstat() == EstatTreball.PENDENT){
                datatreball = ChronoUnit.DAYS.between(llista[i].getDataSollicitud(), LocalDateTime.now());
                treballsLaser += llista[i].toString() + "Han passat" + datatreball + "dies";
            }
        }
        text = treballsFil + treballsResina + treballsLaser;
        return text;
    }

    public String facturaMensualUsuari(String alies, int mes, int any){
        double total = 0;
        String text = "";
        for(int i = 0; i < nElem; i++){
            if(llista[i].getAliesUsuari().equals(alies)){
                LocalDateTime data = llista[i].getDataFi();
                if(data != null && data.getMonthValue() == mes && data.getYear() == any){
                    total +=  // Falta acabar esta funcion
                }
            }
        }
    }

    public String horesUsEntreDuesDates(LocalDateTime data1, LocalDateTime data2){
        String text = "";
        double hores = 0;
        int nMaquines = 0;
        int maquines[] = new int[nElem];
        for(int i = 0; i < nElem; i++){
            int codi = llista[i].getCodiMaquina();
            if(!maquinaConsultada(codi, maquines, nMaquines)){
                maquines[nMaquines] = codi;
                nMaquines++;
                hores = 0;
                for(int j = 0; j < nElem; j++){
                if(llista[j].getCodiMaquina() == codi && llista[j].getEstat() == EstatTreball.ACABAT){
                    if(!llista[j].getDataFi().isAfter(data1) && !llista[j].getDataFi().isBefore(data2)){
                        hores += llista[j].getDurada(); 
                    }
                }
            }
            text += "\n Codi maquina:" + codi + "Hores ús totals:" + hores;
        }
            }
            
        return text;
    }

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

