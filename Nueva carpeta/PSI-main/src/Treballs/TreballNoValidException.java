package Treballs;

/** Excepció per a dades o canvis d'estat no vàlids d'un treball. */
public class TreballNoValidException extends Exception {
    private static final long serialVersionUID = 1L;

    /**
     * Crea l'excepció amb el motiu de l'error.
     * @param missatge descripció de l'error
     */
    public TreballNoValidException(String missatge) {
        super(missatge);
    }
}
