import java.io.*;
import Maquinas.*;
import Treballs.*;
import Usuaris.*;

package Tractament_fitxers;

public class TractamentFitxers {
    private LlistaUsuaris llistaU;
    private LlistaMaquina llistaM;
    private LlistaTreballs llistaT;
    final static int MAX = 50;
    

    public TractamentFitxers(String docU, int numLinU, String docM, int numLinM,
         String docT, int numLinT) throws EOFException, ClassNotFoundException, IOException{
        llistaU = new LlistaUsuaris(MAX);
        llistaM = new LlistaMaquina(MAX);
        llistaT = new LlistaTreballs(MAX);
        llistaU.llegirUsuaris(docU, numLinU);
        llistaM.llegirMaquines(docM, numLinM);
        llistaT.llegirTreballs(docT, numLinT);
        
    }

    public LlistaUsuaris getLlistaU() {
        return llistaU;
    }

    public LlistaMaquina getLlistaM() {
        return llistaM;
    }

    public LlistaTreballs getLlistaT() {
        return llistaT;
    }

    public void guardarDocuments(String docU, String docM, String docT) throws IOException{
        llistaU.escriureUsuaris(docU);
        llistaM.escriureMaquines(docM);
        llistaT.escriureTreballs(docT);
    }

}

