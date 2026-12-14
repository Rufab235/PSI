package Proves;

import java.io.*;
import java.time.LocalDateTime;
import Usuaris.*;
import Treballs.*;

/** Joc de proves dels usuaris i treballs. */
public class ProvaUsuarisITreballs {

    /** Executa les proves.
     * @param args arguments del programa
     */
    public static void main(String[] args) {
        provarUsuaris();
        try {
            provarTreballs();
            provarFitxer();
        } catch (TreballNoValidException e) {
            System.out.println("Error en un treball: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error de fitxer: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("Error al llegir el treball");
        }
    }

    /** Compara el resultat esperat amb el resultat de la prova.
     * @param esperat resultat esperat
     * @param obtingut resultat obtingut
     * @param nom nom de la prova
     */
    public static void comparar(Object esperat, Object obtingut, String nom) {
        if (esperat.equals(obtingut)) {
            System.out.println("Prova " + nom + " correcta.");
        } else {
            System.out.println("Prova " + nom + " incorrecta. Esperat: " + esperat + ", obtingut: " + obtingut);
        }
    }

    /** Prova els tres tipus d'usuari i la llista. */
    public static void provarUsuaris() {
        System.out.println("Proves d'usuaris");
        Estudiant est = new Estudiant("est1", "Pau", "pau@exemple.com", "GEI", 2026);
        Investigadors invest = new Investigadors("invest1", "Maria", "maria@exemple.com", "Enginyeria", "P1");
        EmpresaExterna emp = new EmpresaExterna("emp1", "Empresa", "emp@exemple.com", "B12345678", "Anna");

        System.out.println(est);
        System.out.println(invest);
        System.out.println(emp);

        comparar(50.0, est.calcularImport(100), "Import estudiant");
        comparar(100.0, invest.calcularImport(100), "Import investigador");
        comparar(130.0, emp.calcularImport(100), "Import empresa");
        comparar(true, est.getMaxPendents() == 2 && invest.getMaxPendents() == 5
                && emp.getMaxPendents() == 3, "Limits d'usuaris");

        LlistaUsuaris llista = new LlistaUsuaris(5);
        llista.afegir(est);
        llista.afegir(invest);
        llista.afegir(emp);
        comparar(false, llista.afegir(est), "Usuari repetit");
        comparar(est, llista.cercar("est1"), "Cercar usuari");
    }

    /** Prova els estats i els pendents.
     * @throws TreballNoValidException si hi ha un error en un treball
     */
    public static void provarTreballs() throws TreballNoValidException {
        System.out.println("Proves de treballs");
        LocalDateTime data = LocalDateTime.of(2026, 12, 10, 10, 0);
        LocalDateTime fi = LocalDateTime.of(2026, 12, 10, 12, 0);
        Treballs t = new Treballs(1, 101, "est1", "filament", data, 2, 20);
        comparar(EstatTreball.PENDENT, t.getEstat(), "Treball nou");

        LlistaTreballs llista = new LlistaTreballs(5);
        llista.afegirTreball(t);
        llista.afegirTreball(new Treballs(2, 101, "est1", "filament", data, 1, 10));
        comparar(2, llista.numTreballsPendentsUsuari("est1"), "Treballs pendents");

        t.iniciar();
        comparar(true, t.getEstat() == EstatTreball.EN_CURS && t.esPendent(), "Iniciar treball");
        t.finalitzar(fi);
        comparar(EstatTreball.ACABAT, t.getEstat(), "Finalitzar treball");
        comparar(fi, t.getDataFi(), "Data final");

        try {
            new Treballs(3, 101, "est1", "filament", data, -2, 20);
            System.out.println("Prova durada negativa incorrecta.");
        } catch (TreballNoValidException e) {
            System.out.println("Prova durada negativa correcta.");
        }
    }

    /** Guarda i recupera un treball.
     * @throws IOException si falla el fitxer
     * @throws ClassNotFoundException si no es troba la classe
     * @throws TreballNoValidException si el treball no es valid
     */
    public static void provarFitxer() throws IOException, ClassNotFoundException, TreballNoValidException {
        System.out.println("Prova de fitxer de treballs");
        File fitxer = new File("prova_oriol_treballs.dat");
        if (fitxer.exists()) {
            System.out.println("El fitxer de prova ja existeix. No es modifica.");
            return;
        }

        LocalDateTime data = LocalDateTime.of(2026, 12, 10, 10, 0);
        LlistaTreballs llista = new LlistaTreballs(5);
        Treballs t = new Treballs(1, 101, "est1", "filament", data, 2, 20);
        llista.afegirTreball(t);

        try {
            EscripturaTreballs.guardarTreballs(fitxer.getPath(), llista);
            LlistaTreballs llegits = new LlistaTreballs(5);
            int num = LlistaTreballs.comptarTreballs(fitxer.getPath());
            llegits.llegirTreballs(fitxer.getPath(), num);
            comparar(1, llegits.getNelem(), "Nombre de treballs llegits");
            if (llegits.getNelem() == 1) {
                comparar(t.toString(), llegits.getTreball(0).toString(), "Dades del treball llegit");
            }
        } finally {
            if (fitxer.exists() && !fitxer.delete()) {
                System.out.println("No s'ha pogut esborrar el fitxer de prova");
            }
        }
    }
}
