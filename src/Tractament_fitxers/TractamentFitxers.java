package Tractament_fitxers;

import java.io.EOFException;
import java.io.IOException;

import Maquinas.*;
import Treballs.*;
import Usuaris.*;


public class TractamentFitxers {
    LlistaUsuaris llista_u;
    LlistaMaquina llista_m;
    LlistaTreballs llista_t;

    public TractamentFitxers(String doc_u, String doc_m, String doc_t) throws EOFException, ClassNotFoundException, IOException{
        int nLineasUsuaris, nLineaMaquina, numTreballs;
        llista_u = new LlistaUsuaris(50);
        llista_m = new LlistaMaquina(50);
        llista_t = new LlistaTreballs(50);
        try {
            nLineasUsuaris = llista_u.comptarUsuaris(doc_u);
            llista_u.llegirUsuaris(doc_u, nLineasUsuaris);
            // Falta tractament de fitxers de maquina
            llista_m.llegirMaquines(doc_m, num_lin_m);
            numTreballs = llista_t.comptarTreballs(doc_t);
            llista_t.llegirTreballs(doc_t, numTreballs);
        } catch (EOFException | ClassNotFoundException | IOException e){
            e.printStackTrace();
        }
        
        
        

    }

}

