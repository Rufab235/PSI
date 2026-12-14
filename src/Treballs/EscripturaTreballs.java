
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
* @throws IOException si hi ha un error amb el fitxer
*/
    public static void guardarTreballs(String nomFitxer,
        LlistaTreballs treballs) throws IOException {

        ObjectOutputStream fitxer = new ObjectOutputStream(
            new FileOutputStream(nomFitxer));

        try {

            for (int i = 0; i < treballs.getNelem(); i++) {
                fitxer.writeObject(treballs.getTreball(i));
            }
        } finally {
            fitxer.close();
        }
    }
}
