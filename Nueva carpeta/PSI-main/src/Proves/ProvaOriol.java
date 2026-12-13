package Proves;

import java.io.*;
import java.time.LocalDateTime;
import Usuaris.*;
import Treballs.*;

/** Proves de les classes d'usuari i treballs. */
public class ProvaOriol {

    /**
     * Fa les proves.
     * @param args arguments del programa
     */
    public static void main(String[] args) {
        provarUsuaris();

        try {
            provarTreballs();
            provarFitxer();
        } catch (TreballNoValidException e) {
            System.out.println("ERROR: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error de fitxer: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("Error al llegir el treball");
        }
    }

// Encara queda per fer
