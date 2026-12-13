
package Treballs;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

/**
 * Classe per guardar els treballs en un fitxer.
 */
public class EscripturaTreballs {

    /**
     * Guarda els treballs de la llista.
     * @param nomFitxer nom del fitxer
     * @param treballs taula de treballs
     * @param nElem nombre de treballs
     * @throws IOException si hi ha un error amb el fitxer
     */
    public static void guardarTreballs(String nomFitxer,
            Treballs[] treballs, int nElem) throws IOException {

        ObjectOutputStream fitxer = new ObjectOutputStream(
                new FileOutputStream(nomFitxer));

        try {
            fitxer.writeInt(nElem);

            for (int i = 0; i < nElem; i++) {
                fitxer.writeObject(treballs[i]);
            }
        } finally {
            fitxer.close();
        }
    }
}
