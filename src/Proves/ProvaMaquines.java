package Proves;

import java.io.IOException;
import Maquinas.*;


/**
 * Classe de proves per a les classes de màquines i LlistaMaquina.
 */
public class ProvaMaquines {

    /**
     * Mètode principal per executar les proves.
     * 
     * @param args Arguments del programa (no s'utilitzen).
     */
    public static void main(String[] args) {
        System.out.println("Proves de la classe de maquines.");
        provarMaquines();
        provarFitxer();
    }

    /**
     * Compara el valor esperat amb l'obtingut i escriu el resultat per pantalla.
     * 
     * @param esperat Valor esperat.
     * @param obtingut Valor obtingut.
     * @param nom Nom de la prova.
     */
    public static void comparar(Object esperat, Object obtingut, String nom) {
        if (esperat.equals(obtingut)) {
            System.out.println("Prova " + nom + " correcta.");
        } else {
            System.out.println("Prova " + nom + " incorrecta. Esperat: " + esperat + ", obtingut: " + obtingut);
        }
    }

    /**
     * Prova la classe LlistaMaquina i les classes de màquines.
     */
    public static void provarMaquines() {
        System.out.println("Creació de la llista de màquines");
        LlistaMaquina llistaM = new LlistaMaquina(10);
        Filament m1 = new Filament(1, "Prusa MK4", 101, false, 250, 210, 220, 1.75);
        Filament m2 = new Filament(2, "Prusa MK4", 102, true, 250, 210, 220, 1.75);
        ImpresoraResina m3 = new ImpresoraResina(3, "Elegoo Mars 3", 201, false, 1000, 25);
        ImpresoraResina m4 = new ImpresoraResina(4, "Elegoo Mars 3", 202, true, 500, 50);
        TalladoraLaser m5 = new TalladoraLaser(5, "Glowforge Pro", 301, false, 40, 610, 305);
        TalladoraLaser m6 = new TalladoraLaser(6, "xTool P2", 302, true, 55, 600, 308);
        
        llistaM.afegirMaquina(m1);
        llistaM.afegirMaquina(m2);
        llistaM.afegirMaquina(m3);
        llistaM.afegirMaquina(m4);
        llistaM.afegirMaquina(m5);
        llistaM.afegirMaquina(m6);
        comparar(6, llistaM.getNelem(), "Nombre de màquines a la llista");
        Filament repetit = new Filament(1, "Prusa MK4", 101, false, 250, 210, 220, 1.75);
        llistaM.afegirMaquina(repetit);
        comparar(6, llistaM.getNelem(), "No afegir màquina repetida a la llista");

        System.out.println("Llista de màquines:");
        for (int i = 0; i < llistaM.getNelem(); i++) {
            System.out.println(llistaM.getMaquina(i));
        }
     
        comparar(3.5, m1.calcularCost(2, 10), "Cost filament normal");
        comparar(36.5, m1.calcularCost(24, 10), "Cost filament limit");
        comparar(0.0, m1.calcularCost(25, 10), "Cost filament masses hores");
        comparar(6.5, m3.calcularCost(2, 10), "Cost resina normal");
        comparar(-1.0, m3.calcularCost(13, 10), "Cost resina masses hores");
        comparar(-1.0, m4.calcularCost(2, 600), "Cost resina massa material");
        comparar(15.0, m5.calcularCost(1, 0), "Cost laser normal");
        comparar(0.0, m5.calcularCost(3, 0), "Cost laser masses hores");
        comparar(true, llistaM.existeixCodi(101), "Existeix codi de maquina");
        comparar(false, llistaM.existeixCodi(999), "No existeix codi de maquina");
        LlistaMaquina petita = new LlistaMaquina(2);
        petita.afegirMaquina(m1);
        petita.afegirMaquina(m2);
        comparar(2, petita.getNelem(), "Nombre de màquines a la llista petita");
        petita.afegirMaquina(m3);
        comparar(2, petita.getNelem(), "No afegeix si la llista està plena");
    }
    /**
     * Prova la lectura i escriptura de fitxers amb la llista de màquines.
     */
    public static void provarFitxer() {
        System.out.println("Prova de fitxer de màquines");
        LlistaMaquina llistaM = new LlistaMaquina(10);
        Filament m1 = new Filament(1, "Prusa MK4", 101, false, 250, 210, 220, 1.75);
        ImpresoraResina m3 = new ImpresoraResina(3, "Elegoo Mars 3", 201, false, 1000, 25);
        TalladoraLaser m5 = new TalladoraLaser(5, "Glowforge Pro", 301, false, 40, 610, 305);
        llistaM.afegirMaquina(m1);
        llistaM.afegirMaquina(m3);
        llistaM.afegirMaquina(m5);

        String nomFitxer = "prova_maquines.txt";                       
        try {
            llistaM.escriureMaquines(nomFitxer);                      
            System.out.println("Llista de màquines guardada a " + nomFitxer);

            LlistaMaquina llistaLlegida = new LlistaMaquina(10);
            llistaLlegida.llegirMaquines(nomFitxer);                   
            System.out.println("Llista de màquines llegida de " + nomFitxer);

            comparar(llistaM.getNelem(), llistaLlegida.getNelem(), "Nombre de màquines després de llegir el fitxer");
            for (int i = 0; i < llistaM.getNelem(); i++) {
                
                comparar(llistaM.getMaquina(i).getid(), llistaLlegida.getMaquina(i).getid(), "Codi màquina " + i + " després de llegir el fitxer");
                comparar(llistaM.getMaquina(i).getModel(), llistaLlegida.getMaquina(i).getModel(), "Model màquina " + i + " després de llegir el fitxer");
                comparar(llistaM.getMaquina(i).getlaboratori(), llistaLlegida.getMaquina(i).getlaboratori(), "Laboratori màquina " + i + " després de llegir el fitxer");
            }
        } catch (IOException e) {
            System.out.println("Error en guardar o carregar el fitxer: " + e.getMessage());
        }
    }
    
}
