import java.io.EOFException;
import java.io.IOException;

import Maquinas.*;
import Treballs.*;
import Usuaris.*;

package Tractament_fitxers;

public class TractamentFitxers {
    LlistaUsuaris llista_u;
    LlistaMaquina llista_m;
    LlistaTreballs llista_t;

    public TractamentFitxers(String doc_u, int num_lin_u, String doc_m, int num_lin_m,
         String doc_t, int num_lin_t) throws EOFException, ClassNotFoundException, IOException{
        llista_u = new LlistaUsuaris(num_lin_u);
        llista_m = new LlistaMaquina(num_lin_m);
        llista_t = new LlistaTreballs(num_lin_t);
        llista_u.llegirUsuaris(doc_u, num_lin_u);
        llista_m.llegirMaquines(doc_m, num_lin_m);
        llista_t.llegirTreballs(doc_t, num_lin_t);
        
        

    }

}

