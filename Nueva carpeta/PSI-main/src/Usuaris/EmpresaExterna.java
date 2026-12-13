package Usuaris;

/** Usuari del taller que es d una empresa externa. */
public class EmpresaExterna extends Usuari {
    private String cif;
    private String personaContacte;
    private static final double RECARREC = 0.30;
    private static final int MAX_PENDENTS = 3;

    /**
     * Crea una empresa externa
     * @param alies alies de l'empresa
     * @param nom nom de l'empresa
     * @param correu correu 
     * @param cif CIF de la empresa
     * @param personaContacte nom de la persona de contacte
     */
    public EmpresaExterna(String alies, String nom, String correu, String cif, String personaContacte) {
        super(alies, nom, correu);
        this.cif = cif;
        this.personaContacte = personaContacte;
    }

    /** @return CIF de la empresa */
    public String getCif() {
        return cif;
    }

    /** @return persona de contacte */
    public String getPersonaContacte() {
        return personaContacte;
    }

    /**
     * Aplica el recarreg del 30%
     * @param cost cost de us de treball
     * @return import amb el recarrec 
     */
    @Override
    public double calcularImport(double cost) {
        return cost * (1 + RECARREC);
    }

    /** @return nombre ,maxim de treballs pendents */
    @Override
    public int getMaxPendents() {
        return MAX_PENDENTS;
    }

    /** @return dades de la empresa externa */
    @Override
    public String toString() {
        return super.toString() + ", CIF: " + cif + ", persona de contacte: " + personaContacte;
    }
}
