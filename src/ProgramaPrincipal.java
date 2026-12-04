import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.*;

import Maquinas.*;
import Usuaris.*;
import Treballs.*;

public class ProgramaPrincipal {  

    Scanner teclat = new Scanner(System.in);
/**
 * Mètode per mostrar el menu d'opcions 
 */
    public void mostrarMenu (){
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
    public int escollirOpcio (){
        int opcio = teclat.nextInt();

        return opcio;
    }

/**
 * Mètode per mostrar la data i l'hora actuals
 */
    // Falta acabar la funcion por si se quiere guardar la data en una variable
    public void dataIHoraAvui (){
        LocalDateTime dataHora = LocalDateTime.now();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println(dataHora.format(format));
    }

/**
 * Mètode per mostar les dades de la llista escollida
 */ 
    public void mostrarDadesLlista (){
        System.out.println("Indica de quina llista es vol mostrar la informació");
        System.out.println("1. Maquines; 2. Usuaris; 3. Treballs");
        int opcio = teclat.nextInt();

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
                // cridar a la funció per mostrar tota la taula de màquines
            } else if (opcioformat == 1 && opcio == 2){
                // cridar a la funció per mostrar tota la taula d'usuaris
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
    public void escollirTipusMaquina (){
        System.out.println("Indica quin tipus vols mostrar");
        System.out.println("1. Filament; 2. Resina; 3. Làser");
        int opcio = teclat.nextInt();
        switch (opcio) {
            case 1:
                // Cridar a la funció amb el tipus "Filament"
                break;
            case 2: 
                // Cridar a la funció amb el tipus "Resina"
                break;
            case 3: 
                // Cridar a la funció amb el tipus "Làser"
                break;
            default:
                break;
        }
    }

/**
 * Mètode auxiliar per esocollir el tipus d'usuari a mostrar
 */
    public void escollirTipusUsuari (){
        System.out.println("Indica quin tipus vols mostrar");
        System.out.println(""); // Indicar els tipus d'usuaris i les opcions
        int opcio = teclat.nextInt();
        switch (opcio) {    // Completar el switch 
            case :
                
                break;
        
            default:
                break;
        }
    }

/**
 * Mètode per afegir una impresora de filament
 */
    public void afegirImpresoraFil (){
        System.out.println("Indica el codi que l'identifica");
        int codi = teclat.nextInt();
        System.out.println("Indica el model");
        String model = teclat.next();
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
        // Cridar al constructor de la impresora de filament
        // Cridar a la funció per guardar la impresora a la llista
    }

/**
 * Mètode per afegir una impresora de resina
 */    
    public void afegirImpresoraResina (){
        System.out.println("Indica el codi que l'identifica");
        int codi = teclat.nextInt();
        System.out.println("Indica el model");
        String model = teclat.next();
        System.out.println("Indica el laboratori on es troba");
        int lab = teclat.nextInt();
        System.out.println("Indica la capacitat");
        double capacitat = teclat.nextDouble();
        System.out.println("Indica la resolució");
        double resolucio = teclat.nextDouble();
        ImpresoraResina nova = new ImpresoraResina(codi, model, lab, false, capacitat, resolucio);
        // Cridar a la funció per guardar la impresora a la llista
    }

/**
 * Mètode per afegir una talladora làser
 */
    public void afegirTalladoraLaser (){
        System.out.println("Indica el codi que l'identifica");
        int codi = teclat.nextInt();
        System.out.println("Indica el model");
        String model = teclat.next();
        System.out.println("Indica el laboratori on es troba");
        int lab = teclat.nextInt();
        System.out.println("Indica la potència");
        double potencia = teclat.nextDouble();
        System.out.println("Indica amplada");
        double amplada = teclat.nextDouble();
        System.out.println("Indica la profunditat");
        // Cridar al constructor de Talladora Làser 
        // Cridar a la funció per guardar la impresora a la llista
    }

/**
 * Mètode per mostrar el detall d'una màquina a partir del seu codi
 */
    public void mostrarMaquina (){
        System.out.println("Indica el codi de la maquina");
        int codi = teclat.nextInt();
        // Completar funcio: String textDades = dadesMaquina(codi);
        // Cridar a la funció que mostra els detalls del treball en curs...
    }

/**
 * Mètode per mostrar el detall d'un usuari a partir del seu àlies
 */
    public void mostrarUsuari (){
        System.out.println("Indica l'àlies de l'usuari");
        String alies = teclat.next();
        // Cridar a la funció per saber les seves dades
        // Cridar a al funció per saber els seus treballs pendents
    }

    public void llegirFitUsuaris()
}
