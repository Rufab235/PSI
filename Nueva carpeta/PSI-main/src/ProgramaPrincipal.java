import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.*;
import java.sql.Date;

import Maquinas.*;
import Usuaris.*;
import Treballs.*;

public class ProgramaPrincipal {  

    static Scanner teclat = new Scanner(System.in);
    static LlistaUsuaris llistaUsuaris;
    static LlistaTreballs llistaTreballs;

    public static void carregarDades(){
        llistaUsuaris = new LListaUsuaris();
        llistaTreballs = new LlistaTreballs();
        int numTreballs, nLineasUsuaris;

        try {
        nLineasUsuaris = llistaUsuaris.comptarUsuaris("usuaris.txt");
        llistaUsuaris.llegirUsuaris("usuaris.txt", nLineasUsuaris);
        numTreballs = llistaTreballs.comptarTreballs("treballs.dat");
        llistaTreballs.llegirTreballs("treballs.dat", numTreballs);
        } catch (EOFException | ClassNotFoundException | IOException e) {
        e.printStackTrace();
    }
    }
/**
 * Mètode per mostrar el menu d'opcions 
 */
    public static void mostrarMenu (){
        System.out.println("Escull una opcio:");
        System.out.println("1. Data i hora del dia d'avui");
        System.out.println("2. Mostrar dades de les llistes");
        System.out.println("3. Afegir una nova impressora 3D de filament");
        System.out.println("4. Afegir una nova impressora 3D de resina");
        System.out.println("5. Afegir una nova talladora làser");
        System.out.println("6. Mostrar el detall d'una màquina");
        System.out.println("7. Mostrar el detall d'un usuari");
        System.out.println("8. Enviar un treball a una màquina");
        System.out.println("9. Cancelar un treball");
        System.out.println("10. Iniciar el següent treball d'una màquina");
        System.out.println("11. Finalitzar el treball en curs d'una màquina");
        System.out.println("12. Mostrar el treball pendent de tot el taller");
        System.out.println("13. Calcular la factura mensual d'un usuari");
        System.out.println("14. Mostrar recaptació del taller entre dues dates");
        System.out.println("15. Mostrar hores d'ús de cada màquina entre dues dates");
        System.out.println("16. Calcular usuari d'un cert tipus amb més hores d'ús de màquina");
        System.out.println("17. Sortir del programa");
    }

/**
 * Mètode per escollir l'opcio del menú
 * 
 * @return opcio escollida per l'usuari
 */
    public static int escollirOpcio (){
        int opcio = teclat.nextInt();

        return opcio;
    }

/**
 * Mètode per mostrar la data i l'hora actuals
 */
    // Falta acabar la funcion por si se quiere guardar la data en una variable
    public static void dataIHoraAvui (){
        LocalDateTime dataHora = LocalDateTime.now();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println(dataHora.format(format));
    }

/**
 * Mètode per mostar les dades de la llista escollida
 */ 
    public static void mostrarDadesLlista (){
        System.out.println("Indica de quina llista es vol mostrar la informació");
        System.out.println("1. Maquines; 2. Usuaris; 3. Treballs");
        int opcio = teclat.nextInt();

        if (opcio == 1 || opcio == 2){
            System.out.println("Indica si es vol mostrar tots o un tipus");
            System.out.println("1. Tots; 2. Un tipus");
            int opcioformat = teclat.nextInt();
            String text = "";
            if (opcioformat == 2){
                if (opcio == 1){
                    escollirTipusMaquina();
                } else {
                    escollirTipusUsuari();
                }
            } else if (opcioformat == 1 && opcio == 1){
                text = mostrarTaulaCompleta();
                System.out.println(text);
            } else if (opcioformat == 1 && opcio == 2){
                // cridar a la funció per mostrar tota la taula d'usuaris
                System.out.println(text);
            } else {
                System.out.println("Indica una opció vàlida");
            }
            
        } else if (opcio == 3) {
            // Cridar a la funcio per mostrar la llista de treballs
        } else {
            System.out.println("Indica una opció vàlida");
        }
    }

/**
 * Mètode auxiliar per escollir el tipus de màquina a mostrar
 */
    public static void escollirTipusMaquina (){
        System.out.println("Indica quin tipus vols mostrar");
        System.out.println("1. Filament; 2. Resina; 3. Làser");
        int opcio = teclat.nextInt();
        String text = "";
        if(opcio <= 0 || opcio > 3){
            System.out.println("Opcio incorrecte");
        } else {
            switch (opcio) {
            case 1:
                text = mostrarTaulaTipus("Filament");
                break;
            case 2: 
                text = mostrarTaulaTipus("ImpresoraResina");
                break;
            case 3: 
                text = mostrarTaulaTipus("TalladoraLaser");
                break;
            default:
                break;
        }
        System.out.println(text);
        }
        
    }

/**
 * Mètode auxiliar per esocollir el tipus d'usuari a mostrar
 */
    public static void escollirTipusUsuari (){
        System.out.println("Indica quin tipus vols mostrar");
        System.out.println(""); // Indicar els tipus d'usuaris i les opcions
        int opcio = teclat.nextInt();
        switch (opcio) {    // Completar el switch 
            case 1:
                mostrarUsuaris(llistaUsuaris.filtrarPerTipus("Estudiant"));
                break;
            case 2:
                mostrarUsuaris(llistaUsuaris.filtrarPerTipus("Investigadors"));
                break;
        case 3:
                mostrarUsuaris(llistaUsuaris.filtrarPerTipus("EmpresaExterna")); 
                break;
        default:
                System.out.println("Indica una opció vàlida");
            break;
        }
    }
    /**
 * Mostra per consola tots els usuaris d'una llista.
 *
 * @param llista llista d'usuaris a mostrar
 */
    public static void mostrarUsuaris(LlistaUsuaris llista){
    if (llista.getNumUsuaris() == 0){
        System.out.println("No hi ha usuaris per mostrar");
    } else {
        for (int i = 0; i < llista.getNumUsuaris(); i++){
            System.out.println(llista.getUsuari(i));
        }
    }
    }

/**
 * Mètode per afegir una impresora de filament
 */
    public static void afegirImpresoraFil (){
        System.out.println("Indica el codi que l'identifica");
        int codi = teclat.nextInt();
        System.out.println("Indica el model");
        String model = teclat.nextLine();
        System.out.println("Indica el laboratori on es troba");
        int lab = teclat.nextInt();
        System.out.println("Indica amplada");
        double amplada = teclat.nextDouble();
        System.out.println("Indica la profunditat");
        double prof = teclat.nextDouble();
        System.out.println("Indica l'alçada");
        double alçada = teclat.nextDouble();
        System.out.println("Indica el diàmetre");
        double diametre = teclat.nextDouble();
        Filament nova = new Filament(lab, model, codi, false, amplada, prof, alçada, diametre);
        // Cridar a la funció per guardar la impresora a la llista
    }

/**
 * Mètode per afegir una impresora de resina
 */    
    public static void afegirImpresoraResina (){
        System.out.println("Indica el codi que l'identifica");
        int codi = teclat.nextInt();
        System.out.println("Indica el model");
        String model = teclat.nextLine();
        System.out.println("Indica el laboratori on es troba");
        int lab = teclat.nextInt();
        System.out.println("Indica la capacitat");
        double capacitat = teclat.nextDouble();
        System.out.println("Indica la resolució");
        double resolucio = teclat.nextDouble();
        ImpresoraResina nova = new ImpresoraResina(lab, model, codi, false, capacitat, resolucio);
        // Cridar a la funció per guardar la impresora a la llista
    }

/**
 * Mètode per afegir una talladora làser
 */
    public static void afegirTalladoraLaser (){
        System.out.println("Indica el codi que l'identifica");
        int codi = teclat.nextInt();
        System.out.println("Indica el model");
        String model = teclat.nextLine();
        System.out.println("Indica el laboratori on es troba");
        int lab = teclat.nextInt();
        System.out.println("Indica la potència");
        double potencia = teclat.nextDouble();
        System.out.println("Indica amplada");
        double amplada = teclat.nextDouble();
        System.out.println("Indica la profunditat");
        double prof = teclat.nextDouble();
        TalladoraLaser nova = new TalladoraLaser(lab, model, codi, false, potencia, amplada, prof);
        // Cridar a la funció per guardar la impresora a la llista
    }

/**
 * Mètode per mostrar el detall d'una màquina a partir del seu codi
 */
    public static void mostrarMaquina (){
        System.out.println("Indica el codi de la maquina");
        int codi = teclat.nextInt();
        String textDades = dadesMaquina(codi);
        if(textDades != null){
            // Cridar a la funció que mostra els detalls del treball en curs...
            System.out.println(textDades);
        } else {
            System.out.println("No existeix cap maquina amb el codi indicat anteriorment");
        }
    }

/**
 * Mètode per mostrar el detall d'un usuari a partir del seu àlies
 */
    public static void mostrarUsuari (){
        System.out.println("Indica l'àlies de l'usuari");
        String alies = teclat.nextLine();
        Usuari usuari = cercar(alies);
        if(usuari != null){
            System.out.println(usuari.toString());
        }
        // Cridar a la funció per saber els seus treballs pendents
    }

/**
 * Mètode per enviar un treball a una màquina
 */
    public static void enviarTreball (){
       System.out.println("Indica l'àlies de l'usuari");
       String alies = teclat.nextLine();
       if(cercar(alies) != null){
            demanarInfoUsuari();
       } 
       if(/**No maxim treballs */ && )
    }

    public static void treballCorrecte (){
        
    }

/**
 * Mètode auxiliar per demanar la informació d'un usuari
 */
    public static void demanarInfoUsuari (){
        System.out.println("Indica el seu alies");
        String alies = teclat.nextLine();
        System.out.println("Indica el seu nom");
        String nom = teclat.nextLine();
        System.out.println("Indica el seu correu");
        String correu = teclat.nextLine();
        System.out.println("Indica una opcio: 1. Estudiant; 2. Investigador; 3. Empresa Externa");
        int opcio = teclat.nextInt();
        if(opcio <= 0 || opcio > 3){
            System.out.println("Opcio no vàlida");
        } else {
            switch (opcio) {
            case 1:
                System.out.println("Indica l'ensenyament");
                String ensenyament = teclat.nextLine();
                System.out.println("Indica l'any d'inici");
                int any = teclat.nextInt();
                String textEst = "Estudiant;" + alies + ";" + nom + ";" + correu + ";" + ensenyament + ";" + any;
                Estudiant nouEst = liniaUsuaris(textEst);
                // Funció per afegir la instància a la llista
                
                break;

            case 2: 
                System.out.println("Indica el departament");
                String departament = teclat.nextLine();
                System.out.println("Indica el codi del projecte");
                String codiProjecte = teclat.nextLine();
                String textInv = "Investigador;" + alies + ";" + nom + ";" + correu + ";" + departament + ";" + codiProjecte;
                Investigadors nouInv = lineaUsuaris(textInv);
                //// Funció per afegir la instància a la llista
                break;
            
            case 3: 
                System.out.println("Indica el cif");
                String cif = teclat.nextLine();
                System.out.println("Indica la persona de contacte");
                String personaContacte = teclat.nextLine();
                String textEmpresa = "EmpresaExterna;" + alies + ";" + nom + ";" + correu + ";" + cif + ";" + personaContacte;
                Investigadors novaEmpresa = lineaUsuaris(textEmpresa);
                //// Funció per afegir la instància a la llista
        
            default:
                break;
            }
        }
        
    }
    
/**
 * Mètode per cancel.lar un treball
 */
    public static void cancelarTreball (){

    }

/**
 * Mètode per iniciar el següent treball d'una maquina
 */
    public static void iniciarSegTreball (){
        
    }

/**
 * Mètode per finalitzar el treball en curs d'una màquina
 */
    public static void finalitzarTreball (){

    }

/**
 * Mètode per mostrarels treballs pendents de tot el taller
 */
    public static void mostrarTreballsTaller (){

    }

/**
 * Mètode per calcular la factura mensual d'un usuari
 */
    public static void facturaMensual (){
        System.out.println("Indica el mes a consultar");
        Date data = 
    }


/**
 * Mètode per mostrar els treballs pendents de tot el taller
 */
    public static void recaptacioTaller (){

    }


/**
 * Mètode per mostrar les hores d'ús per cada maquina entre dues dates
 */
    public static void horesUsMaquina (){

    }


/**
 * Mètode per calcular l’usuari d’un cert tipus que ha fet servir més hores de màquina
 */
    public static void mesHoresUsuari (){

    }

// MAIN

    public static void main(String[] args) {
        int opcio = 0;

        while(opcio != 17) {
            mostrarMenu();
            opcio = escollirOpcio();
            if(opcio > 17 || opcio == 0){
                System.out.println("Opció no correcta");
            } else {
                switch (opcio) {
                case 1:
                    dataIHoraAvui();
                    break;

                case 2:
                    mostrarDadesLlista();
                    break;
                
                case 3:
                    afegirImpresoraFil();
                    break;
                
                case 4:
                    afegirImpresoraResina();
                    break;
                
                case 5:
                    afegirTalladoraLaser();
                    break;
                
                case 6:
                    mostrarMaquina();
                    break;
                
                case 7:
                    mostrarUsuari();
                    break;
                
                case 8:
                    enviarTreball();
                    break;
                
                case 9:
                    cancelarTreball();
                    break;

                case 10:
                    iniciarSegTreball();
                    break;
                
                case 11:
                    finalitzarTreball();
                    break;

                case 12:
                    mostrarTreballsTaller();
                    break;

                case 13:
                    facturaMensual();
                    break;

                case 14:
                    recaptacioTaller();
                    break;

                case 15:
                    horesUsMaquina();
                    break;

                case 16:
                    mesHoresUsuari();
                    break;
            
                default:
                    break;
                }  
            }
            
         }
    }

}
