package ProgramaPrincipal;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.io.*;

import Maquinas.*;
import Usuaris.*;
import Treballs.*;
import TractamentFitxers.*;



public class ProgramaPrincipal {  

    static Scanner teclat = new Scanner(System.in);
    private static TractamentFitxers fitxers;
    private static LlistaUsuaris usuaris;
    private static LlistaMaquina maquines;
    private static LlistaTreballs treballs;
    private static LocalDateTime dataHoraActual = LocalDateTime.now();

/**
*  Mètode per carregar les dades dels fitxers
*/    
    public static void carregarDades(){ 
        try {
            fitxers = new TractamentFitxers("src/Documents/usuaris_exemple.txt", "src/Documents/maquines_impressio.txt", "src/Documents/treballs.dat");
            usuaris = fitxers.getLlistaU();
            maquines = fitxers.getLlistaM();
            treballs = fitxers.getLlistaT();
        } catch (Exception e){
            System.out.println("Error en carregar les dades: " + e.getMessage());
        }
    }

/**
 * Mètode per guardades les dades als fitxers 
*/    
    public static void guardarDades(){
        System.out.println("Vols guardar les dades modificades?");
        System.out.println("1. SI; 2. NO");
        int opcio = teclat.nextInt();
        teclat.nextLine();
        if(opcio == 1){
            try{
                fitxers.guardarDocuments("src/Documents/usuaris_exemple.txt", "src/Documents/maquines_impressio.txt", "src/Documents/treballs.dat");
                System.out.println("Dades guardades correctament");
            } catch (IOException e){
                System.out.println("Error en guardar les dades: " + e.getMessage());
            }
        }
    }
/**
 * Mètode per mostrar el menu d'opcions 
 */
    public static void mostrarMenu (){
        System.out.println("\nEscull una opcio:");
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
        int opcio = 0;

        while (opcio < 1 || opcio>17) {
            if(teclat.hasNextInt()){
                opcio = teclat.nextInt();
            }
            teclat.nextLine();

            if(opcio < 1 ||opcio > 17){
                System.out.println("Opció no vàlida, torna a introduir");
            }
        }

        return opcio;
    }

/**
 * Mètode per mostrar la data i l'hora actuals
 */
    public static void dataIHoraAvui (){
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        System.out.println("La data i hora actual és: " + dataHoraActual.format(format));

        System.out.println("Vols modificar la data i hora?");
        System.out.println("1. SÍ; 2. NO");
        int opcio = teclat.nextInt();
        teclat.nextLine();

        if(opcio == 1){
            System.out.println("Introdueix la nova data (dd/MM/yyyy):");
            String data = teclat.nextLine();

            System.out.println("Introdueix la nova hora (HH:mm):");
            String hora = teclat.nextLine();

             DateTimeFormatter formatEntrada = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
             dataHoraActual = LocalDateTime.parse(data + " " + hora, formatEntrada);
             System.out.println("Data i hora modificades correctament.");
        }
    }

/**
 * Mètode per mostar les dades de la llista escollida
 */ 
    public static void mostrarDadesLlista (){
        System.out.println("Indica de quina llista es vol mostrar la informació");
        System.out.println("1. Maquines; 2. Usuaris; 3. Treballs");
        int opcio = teclat.nextInt();
        String text = "";

        if (opcio == 1 || opcio == 2){
            System.out.println("Indica si es vol mostrar tots o un tipus");
            System.out.println("1. Tots; 2. Un tipus");
            int opcioformat = teclat.nextInt();
            if (opcioformat == 2){
                if (opcio == 1){
                    escollirTipusMaquina();
                } else {
                    escollirTipusUsuari();
                }
            } else if (opcioformat == 1 && opcio == 1){
                text = maquines.mostrarTaulaCompletaMaquines(); 
                System.out.println(text);
            } else if (opcioformat == 1 && opcio == 2){
                text = usuaris.mostrarTaulaCompletaUsuaris(); 
                System.out.println(text);
            } else {
                System.out.println("Indica una opció vàlida");
            }
            
        } else if (opcio == 3) {
            text = treballs.mostrarTaulaCompletaTreballs();
            System.out.println(text);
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
                text = maquines.mostrarTaulaTipusMaquina("Filament"); 
                break;
            case 2: 
                text = maquines.mostrarTaulaTipusMaquina("ImpresoraResina"); 
                break;
            case 3: 
                text = maquines.mostrarTaulaTipusMaquina("TalladoraLaser"); 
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
        System.out.println("1. Estudiant; 2. Investigador; 3. Empresa Externa"); 
        int opcio = teclat.nextInt();
        String text = "";
        if(opcio <= 0 || opcio > 3){
            System.out.println("Opcio incorrecte");
        } else {
            switch (opcio) {     
            case 1:
                text = usuaris.mostrarTaulaTipusUsuari("Estudiant");
                break;
            case 2: 
                text = usuaris.mostrarTaulaTipusUsuari("Investigador");
                break;
            case 3: 
                text = usuaris.mostrarTaulaTipusUsuari("EmpresaExterna");
                break;
        default:
            break;
        }
        System.out.println(text);
        }
    }

/**
 * Mètode per afegir una impresora de filament
 */
    public static void afegirImpresoraFil (){
        System.out.println("Indica el codi que l'identifica");
        int codi = teclat.nextInt();
        teclat.nextLine();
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
        try {
        Filament nova = new Filament(lab, model, codi, false, amplada, prof, alçada, diametre);
        maquines.afegirMaquina(nova);
        System.out.println("Impressora afegida correctament.");

        } catch (IllegalArgumentException e) {
            System.out.println("Dades incorrectes: " + e.getMessage());
        }
    }

/**
 * Mètode per afegir una impresora de resina
 */    
    public static void afegirImpresoraResina (){
        System.out.println("Indica el codi que l'identifica");
        int codi = teclat.nextInt();
        teclat.nextLine();
        System.out.println("Indica el model");
        String model = teclat.nextLine();
        System.out.println("Indica el laboratori on es troba");
        int lab = teclat.nextInt();
        System.out.println("Indica la capacitat");
        double capacitat = teclat.nextDouble();
        System.out.println("Indica la resolució");
        double resolucio = teclat.nextDouble();
        try {
            ImpresoraResina nova = new ImpresoraResina(lab, model, codi, false, capacitat, resolucio);
            maquines.afegirMaquina(nova);
            System.out.println("Impressora afegida correctament.");

        } catch (IllegalArgumentException e) {
            System.out.println("Dades incorrectes: " + e.getMessage());
        }
    }

/**
 * Mètode per afegir una talladora làser
 */
    public static void afegirTalladoraLaser (){
        System.out.println("Indica el codi que l'identifica");
        int codi = teclat.nextInt();
        teclat.nextLine();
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
        try {
            TalladoraLaser nova = new TalladoraLaser(lab, model, codi, false, potencia, amplada, prof);
            maquines.afegirMaquina(nova);
            System.out.println("Talladora làser afegida correctament.");

        } catch (IllegalArgumentException e) {
            System.out.println("Dades incorrectes: " + e.getMessage());
        }
    }

/**
 * Mètode per mostrar el detall d'una màquina a partir del seu codi
 */
    public static void mostrarMaquina (){
        System.out.println("Indica el codi de la maquina");
        int codi = teclat.nextInt();
        String textDades = maquines.dadesMaquina(codi);
        if(textDades != null){
            System.out.println(textDades);
            double horesEspera = 0;
            Treballs enCurs = treballs.treballEnCurs(codi);

            if(enCurs != null){
                System.out.println("Treball en curs: " + enCurs);
                horesEspera += enCurs.getDurada();
            } else {
                System.out.println("La màquina està lliure");
            }

            LlistaTreballs pendents = treballs.pendentsMaquina(codi);
            for(int i = 0; i < pendents.getNelem(); i++){
                Treballs treball = pendents.getTreball(i);

                System.out.println("Treball pendent: " + treball);
                System.out.println("Hores d'espera: " + horesEspera);

                horesEspera += treball.getDurada();
            }
        } else {
            System.out.println("No existeix cap maquina amb el codi indicat.");
        }
    }

/**
 * Mètode per mostrar el detall d'un usuari a partir del seu àlies
 */
    public static void mostrarUsuari (){
        System.out.println("Indica l'àlies de l'usuari");
        String alies = teclat.nextLine();
        String treballsPendents;
        treballsPendents = treballs.treballsPendentsUsuari(alies); 
        Usuari usuari = usuaris.cercar(alies);
        if(usuari != null){
            System.out.println(usuari.toString());
            System.out.println(treballsPendents);
        } else {
            System.out.println("No s'ha trobat cap usuari");
        }
    }

/**
 * Mètode per enviar un treball a una màquina
 */
    public static void enviarTreball (){
       System.out.println("Indica l'àlies de l'usuari");
       String alies = teclat.nextLine();
       if(usuaris.cercar(alies) == null){ 
            demanarInfoUsuari(alies);
            if(usuaris.cercar(alies) == null){
                System.out.println("No s'ha pogut registrar el nou usuari");
                return;
            }
       }
       System.out.println("Introdueix el codi del treball");
       int codiTreball = teclat.nextInt();
       if(treballs.existeixTreball(codiTreball)){
        System.out.println("El treball ja existeix");
        return ;
       }
       System.out.println("Introdueix el codi de la maquina");
       int codiMaquina = teclat.nextInt();
       System.out.println("Introdueix el material de la maquina");
       System.out.println("1. Filament; 2. Resina; 3. Laser");
       int opcio = teclat.nextInt();
       System.out.println("Introdueix la durada del treball");
       double durada = teclat.nextDouble();
       String material = "";
       double quantitatMaterial = -1;
       double diametre = -1;
       double quantitatValidacio = 0;
       switch (opcio) {
        case 1:
            material = "filament";
            System.out.println("Introdueix el volum de la peça en mm cubics");
            quantitatValidacio = teclat.nextDouble();
            System.out.println("Introdueix la quantitat de g material");
            quantitatMaterial = teclat.nextDouble();
            if(!(quantitatMaterial > 0 && Double.isFinite(quantitatMaterial))){
                System.out.println("Quantitat no valida");
                return;
            }
            System.out.println("Introdueix el diametre del filament");
            diametre = teclat.nextDouble();
            break;
        case 2:
            material = "resina";
            System.out.println("Introdueix la quantitat de ml material");
            quantitatMaterial = teclat.nextDouble();
            if(!(quantitatMaterial > 0 && Double.isFinite(quantitatMaterial))){
                System.out.println("Quantitat no valida");
                return;
            }
            quantitatValidacio = quantitatMaterial;
            break;
        case 3: 
            material = "cap";
            System.out.println("Introdueix la superficie del treball");
            quantitatValidacio = teclat.nextDouble();
            quantitatMaterial = 0;
            break;

        default:
            break;
       }
       if(maquines.obtenirMaquina(codiMaquina) != null){
            Usuari usuari = usuaris.cercar(alies);
            if(!treballs.superaTreballsMax(usuari) && maquines.maquinaCompatible(codiMaquina, material) && maquines.duradaMaterialCorrectes(codiMaquina, durada, quantitatValidacio, diametre)){
                try {
                    double tempsEspera = treballs.tempsEspera(codiMaquina);
                    Treballs treball = new Treballs(codiTreball, codiMaquina, alies, material, dataHoraActual, durada, quantitatMaterial);
                    double importTreball = treball.costTreball(maquines, usuaris);
                    treballs.afegirTreball(treball);
                    if(treballs.existeixTreball(codiTreball)){
                        System.out.println("Temps d'espera:" + tempsEspera);
                        System.out.println("Import: " + importTreball);
                    }
                    else{
                        System.out.println("La taula de treballs està plena");
                        return;
                    }
                } catch (TreballNoValidException e) {
                    System.out.println("Error al enviar el treball" + e);
                } catch (IllegalArgumentException e){
                    System.out.println("Error en les dades del treball: " + e.getMessage());
                }
            } else if(treballs.superaTreballsMax(usuari)){
                System.out.println("L'usuari supera el nombre màxim de treballs pendents");
            } else if(!maquines.maquinaCompatible(codiMaquina, material)){
                System.out.println("El material no és compatible amb la màquina");
            } else if(!maquines.duradaMaterialCorrectes(codiMaquina, durada, quantitatValidacio, diametre)){
                System.out.println("La duració o el material superen els límits");
            }
       } else {
        System.out.println("No existeix cap màquina amb el codi indicat");
       }
        
    }

/**
 * Mètode auxiliar per demanar la informació d'un usuari
 */
    public static void demanarInfoUsuari (String alies){
        System.out.println("Indica el seu nom");
        String nom = teclat.nextLine();
        System.out.println("Indica el seu correu");
        String correu = teclat.nextLine();
        System.out.println("Indica una opcio: 1. Estudiant; 2. Investigador; 3. Empresa Externa");
        int opcio = teclat.nextInt();
        teclat.nextLine();
        if(opcio <= 0 || opcio > 3){
            System.out.println("Opcio no vàlida");
        } else {
            switch (opcio) {
            case 1:
                System.out.println("Indica l'ensenyament");
                String ensenyament = teclat.nextLine();
                System.out.println("Indica l'any d'inici");
                int any;
                try{
                    any = teclat.nextInt();
                }catch(InputMismatchException e){
                    System.out.println("Format no valid");
                    teclat.nextLine();
                    return;
                }
                String textEst = "Estudiant;" + alies + ";" + nom + ";" + correu + ";" + ensenyament + ";" + any;
                Estudiant nouEst = (Estudiant) usuaris.liniaUsuaris(textEst);
                usuaris.afegir(nouEst);
                
                break;

            case 2: 
                System.out.println("Indica el departament");
                String departament = teclat.nextLine();
                System.out.println("Indica el codi del projecte");
                String codiProjecte = teclat.nextLine();
                String textInv = "Investigadors;" + alies + ";" + nom + ";" + correu + ";" + departament + ";" + codiProjecte;
                Investigadors nouInv = (Investigadors) usuaris.liniaUsuaris(textInv);
                usuaris.afegir(nouInv);
                break;
            
            case 3: 
                System.out.println("Indica el cif");
                String cif = teclat.nextLine();
                System.out.println("Indica la persona de contacte");
                String personaContacte = teclat.nextLine();
                String textEmpresa = "EmpresaExterna;" + alies + ";" + nom + ";" + correu + ";" + cif + ";" + personaContacte;
                EmpresaExterna novaEmpresa =(EmpresaExterna) usuaris.liniaUsuaris(textEmpresa);
                usuaris.afegir(novaEmpresa);
                break;
        
            default:
                break;
            }
        }
        
    }
    
/**
 * Mètode per cancel.lar un treball
 */
    public static void cancelarTreball (){
        System.out.println("Indica el codi del treball");
        int codi = teclat.nextInt();
        if(treballs.eliminarTreball(codi) == true){ 
            System.out.println("Treball eliminat correctament");
        } else{
            System.out.println("No s'ha trobat cap treball pendent amb el codi indicat");
        }
    }

/**
 * Mètode per iniciar el següent treball d'una maquina
 */
    public static void iniciarSegTreball() {
    System.out.println("Indica el codi de la maquina");
    int codi = teclat.nextInt();

    if (maquines.existeixCodi(codi)) {
        if (maquines.maquinaDisponible(codi)) {

            Maquina maquina = maquines.obtenirMaquina(codi);

            if (treballs.iniciarSeguentTreballPendent(maquina)) {
                System.out.println("S'ha iniciat correctament");
            } else {
                System.out.println("La màquina no té cap treball pendent.");
            }

        } else {
            System.out.println("La màquina no es troba disponible.");
        }
    } else {
        System.out.println("No existeix cap màquina amb aquest codi");
    }
}

/**
 * Mètode per finalitzar el treball en curs d'una màquina
 */
    public static void finalitzarTreball (){
        System.out.println("Indica el codi de la maquina");
        int codi = teclat.nextInt();
        if(maquines.existeixCodi(codi)){
            if(!maquines.maquinaDisponible(codi)){ 
                Maquina maquina = maquines.obtenirMaquina(codi);
                if(treballs.finalitzarTreball(maquina, dataHoraActual)){
                    System.out.println("S'ha finalitzat correctament");
                } else {
                    System.out.println("No s'ha pogut finalitzar el treball.");
                }
                
            } else {
                System.out.println("La màquina no té cap treball en curs.");
            }  
        } else {
            System.out.println("No existeix cap màquina amb aquest codi");
        } 
        
    }

/**
 * Mètode per mostrar els treballs pendents de tot el taller
 */
    public static void mostrarTreballsTaller (){
        System.out.println(treballs.treballsPendents(dataHoraActual)); 
    }

/**
 * Mètode per calcular la factura mensual d'un usuari
 */
    public static void facturaMensual (){
        System.out.println("Indica l'alies de l'usuari");
        String alies = teclat.nextLine();
        System.out.println("Introdueix el mes que vols consultar (1-12):");
        int mes = teclat.nextInt();
        System.out.println("Introdueix l'any:");
        int any = teclat.nextInt();
        if(mes <= 0 || mes > 12){
            System.out.println("Introdueix un mes vàlid");
        } else {
            YearMonth dataIntroduida = YearMonth.of(any, mes);
            YearMonth dataActual = YearMonth.from(dataHoraActual);
            if(usuaris.cercar(alies) != null && !dataIntroduida.isAfter(dataActual)){
                System.out.println(treballs.facturaMensual(alies, mes, any, maquines, usuaris));
            } else if (usuaris.cercar(alies) == null) {
                System.out.println("No s'ha trobat a l'usuari");
            } else {
                System.out.println("Introdueix una data anterior a l'actual");
            }
        }
        
    }


/**
 * Mètode per mostrar la recaptacio del taller entre dues dates
 */
    public static void recaptacioTaller (){
        System.out.println("Indica la data mes antiga");
        System.out.println("Indica el dia");
        int dia1 = teclat.nextInt();
        System.out.println("Indica el mes");
        int mes1 = teclat.nextInt();
        System.out.println("Indica l'any");
        int any1 = teclat.nextInt();

        System.out.println("Indica la data posterior");
        System.out.println("Indica el dia");
        int dia2 = teclat.nextInt();
        System.out.println("Indica el mes");
        int mes2 = teclat.nextInt();
        System.out.println("Indica l'any");
        int any2 = teclat.nextInt();
        LocalDate dataAntiga = LocalDate.of(any1, mes1, dia1);
        LocalDateTime dataAntigaHora = dataAntiga.atStartOfDay();

        LocalDate dataPosterior = LocalDate.of(any2, mes2, dia2);
        LocalDateTime dataPosteriorHora = dataPosterior.plusDays(1).atStartOfDay();

        LocalDate dataActual = dataHoraActual.toLocalDate();
        if (dataAntiga.isAfter(dataPosterior)) {
            System.out.println("La primera data és anterior a la segona");
        } else if(dataPosterior.isAfter(dataActual)){
            System.out.println("La data posterior és superior a l'actual; Introdueix una data inferior a l'actual");
        } else {
            System.out.println(treballs.recaptacioTaller(dataAntigaHora, dataPosteriorHora, maquines, usuaris));
        }
        
    }


/**
 * Mètode per mostrar les hores d'ús per cada maquina entre dues dates
 */
    public static void horesUsMaquina (){
        System.out.println("Indica la data mes antiga");
        System.out.println("Indica el dia");
        int dia1 = teclat.nextInt();
        System.out.println("Indica el mes");
        int mes1 = teclat.nextInt();
        System.out.println("Indica l'any");
        int any1 = teclat.nextInt();
        System.out.println("Indica la data posterior");
        System.out.println("Indica el dia");
        int dia2 = teclat.nextInt();
        System.out.println("Indica el mes");
        int mes2 = teclat.nextInt();
        System.out.println("Indica l'any");
        int any2 = teclat.nextInt();
        LocalDateTime data1 = LocalDateTime.of(any1, mes1, dia1, 0, 0);
        LocalDateTime data2 = LocalDateTime.of(any2, mes2, dia2, 0, 0);
        LocalDateTime dataActual = dataHoraActual;
        if ((data1.isBefore(data2) && !data2.isAfter(dataActual)) || data1.isEqual(data2) ) {
            System.out.println(treballs.horesUsEntreDuesDates(data1, data2, maquines));
        } else {
            System.out.println("Les dates no són correctes");
        }

    }


/**
 * Mètode per calcular l’usuari d’un cert tipus que ha fet servir més hores de màquina
 */
    public static void mesHoresUsuari (){
        System.out.println("Indica el tipus d'usuari a consultar");
        System.out.println("1. Estudiants; 2. Investigadors; 3. Empreses externes");
        int opcio = teclat.nextInt();
        Usuari usuari = null;
        if(opcio < 1 || opcio > 3){
            System.out.println("Opció incorrecta");
        } else {
                switch (opcio) {
                case 1:
                    usuari = treballs.mesHoresUsuari("Estudiant", usuaris);
                    break;
                case 2:
                    usuari = treballs.mesHoresUsuari("Investigadors", usuaris);
                    break;
                case 3:
                    usuari = treballs.mesHoresUsuari("EmpresaExterna", usuaris);
                    break;
            
                default:
                    break;
            }
            if(usuari == null){
                System.out.println("No s'ha trobat cap usuari");
            } else {
                System.out.println(usuari.toString());
            }
            
        }
        
    }

// MAIN

    public static void main(String[] args) {
        int opcio = 0;

        carregarDades();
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
        guardarDades();
    }

}
