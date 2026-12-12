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
    

    public TractamentFitxers(String docU, String docM, String docT) throws EOFException, IOException{
        llistaU = new LlistaUsuaris(MAX);
        llistaM = new LlistaMaquina(MAX);
        llistaT = new LlistaTreballs(MAX);
        llistaU.llegirUsuaris(docU, LlistaUsuaris.comptarUsuaris(docU));
        llistaM.llegirMaquines(docM, LlistaMaquina.comptarMaquines(docM));
        llistaT.llegirTreballs(docT, LlistaTreballs.comptarTreballs(docT));
        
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

