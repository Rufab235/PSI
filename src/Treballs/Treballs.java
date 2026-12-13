
package Treballs;

import java.io.Serializable;
import java.time.LocalDateTime;

import Maquinas.LlistaMaquina;
import Usuaris.LlistaUsuaris;

/**
 * Classe que guarda les dades d'un treball.
 */
public class Treballs implements Serializable {

    static final long serialVersionUID = 1;

    private int codi;
    private int codiMaquina;
    private String aliesUsuari;
    private String material;
    private LocalDateTime dataSollicitud;
    private LocalDateTime dataFi;
    private double durada;
    private double quantitatMaterial;
    private EstatTreball estat;

    /**
     * Constructor d'un nou treball.
     * @param codi codi del treball
     * @param codiMaquina codi de la màquina
     * @param aliesUsuari alies de l'usuari
     * @param material tipus de material
     * @param dataSollicitud data de sol·licitud
     * @param durada durada en hores
     * @param quantitatMaterial quantitat de material
     * @throws TreballNoValidException si les dades no són vàlides
     */
    public Treballs(int codi, int codiMaquina, String aliesUsuari,
            String material, LocalDateTime dataSollicitud,
            double durada, double quantitatMaterial)
            throws TreballNoValidException {

        if (aliesUsuari == null || dataSollicitud == null
                || material == null) {
            throw new TreballNoValidException("Falten dades");
        }

        if (aliesUsuari.equals("")) {
            throw new TreballNoValidException("Falta l'alies");
        }

        if (!material.equals("filament") && !material.equals("resina")
                && !material.equals("cap")) {
            throw new TreballNoValidException("Material incorrecte");
        }

        if (durada <= 0 || quantitatMaterial < 0) {
            throw new TreballNoValidException("Valors incorrectes");
        }

        if (material.equals("cap") && quantitatMaterial != 0) {
            throw new TreballNoValidException("No es necessita material");
        }

        this.codi = codi;
        this.codiMaquina = codiMaquina;
        this.aliesUsuari = aliesUsuari;
        this.material = material;
        this.dataSollicitud = dataSollicitud;
        this.durada = durada;
        this.quantitatMaterial = quantitatMaterial;

        estat = EstatTreball.PENDENT;
        dataFi = null;
    }
    

    /** @return codi del treball */
    public int getCodi() {
        return codi;
    }

    /** @return codi de la màquina */
    public int getCodiMaquina() {
        return codiMaquina;
    }

    /** @return alies de l'usuari */
    public String getAliesUsuari() {
        return aliesUsuari;
    }

    /** @return material del treball */
    public String getMaterial() {
        return material;
    }

    /** @return data de sol·licitud */
    public LocalDateTime getDataSollicitud() {
        return dataSollicitud;
    }

    /** @return data de finalització */
    public LocalDateTime getDataFi() {
        return dataFi;
    }

    /** @return durada en hores */
    public double getDurada() {
        return durada;
    }

    /** @return quantitat de material */
    public double getQuantitatMaterial() {
        return quantitatMaterial;
    }

    /** @return estat del treball */
    public EstatTreball getEstat() {
        return estat;
    }

    /**
     * Comprovra si el treball encara no ha acabat.
     * @return true si esta pendent o en curs
     */
    public boolean esPendent() {
        return estat != EstatTreball.ACABAT;
    }

    /**
     * Inicia el treball.
     * @throws TreballNoValidException si no esta pendent
     */
    public void iniciar() throws TreballNoValidException {
        if (estat == EstatTreball.PENDENT) {
            estat = EstatTreball.EN_CURS;
        } else {
            throw new TreballNoValidException("El treball no està pendent");
        }
    }

    /**
     * Finalitza el treball.
     * @param data data de finalitzacio
     * @throws TreballNoValidException si no es pot finalitzar
     */
    public void finalitzar(LocalDateTime data)
            throws TreballNoValidException {

        if (estat != EstatTreball.EN_CURS) {
            throw new TreballNoValidException("El treball no està en curs");
        }

        if (data == null || data.isBefore(dataSollicitud)) {
            throw new TreballNoValidException("Data incorrecta");
        }

        estat = EstatTreball.ACABAT;
        dataFi = data;
    }

    public Treballs copia(){
        Treballs t;
        try{
            t = new Treballs(codi, codiMaquina, aliesUsuari, material, dataSollicitud, durada, quantitatMaterial);
            t.dataFi = dataFi;
            t.estat = estat;
        }
        catch(TreballNoValidException e){
            t = null;
        }
        return t;
        
    }

    /**
     * Métode per calcular el cost d'un trebaññ
     * @param llista_t llista amb les maquines disponibles
     * @return cost
     */
    public double costTreball(LlistaMaquina llistaM, LlistaUsuaris llistaU){
        return llistaU.cercar(aliesUsuari).calcularImport(llistaM.obtenirMaquina(codiMaquina).calcularCost(durada, quantitatMaterial));
    }
    
    /**
     * Retorna les dades del treball.
     * @return informació del treball
     */
    @Override
    public String toString() {
        return "Codi: " + codi
                + "\nMaquina: " + codiMaquina
                + "\nUsuari: " + aliesUsuari
                + "\nMaterial: " + material
                + "\nData sol·licitud: " + dataSollicitud
                + "\nDurada: " + durada
                + "\nQuantitat: " + quantitatMaterial
                + "\nEstat: " + estat
                + "\nData finalització: " + dataFi;
                
    }
}

