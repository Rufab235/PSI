package Maquinas;


public class Filament extends Maquina {
    private double amplada;     //mm
    private double profunditat; //mm
    private double altura;      //mm
    private double diamFil;     //mm
    private static final double PREU_HORA = 1.5;
    private static final double PREU_FIL = 0.05;
    private static final int MAX_HORA = 24;

/**
 * Constructor de la classe Filament
 * @param laboratori num de laboratori
 * @param model model de la maquina
 * @param id codi identificador de la maquina
 * @param usant booleà que indica si s'està utilitzant o no la maquina
 * @param amplada amplada de la maquina
 * @param profunditat profunditat de la maquina
 * @param altura altura de la maquina
 * @param diamFil diàmetre de la maquina
 */    
    public Filament(int laboratori, String model, int id, boolean usant, double amplada, 
                    double profunditat, double altura, double diamFil){
        super(id, model, laboratori, usant);
        if (laboratori < 0 || id < 0 || amplada <= 0 || profunditat <= 0
            || altura <= 0 || diamFil <= 0) {
        throw new IllegalArgumentException("Els paràmetres numèrics no poden ser negatius.");
    }
        
        this.amplada = amplada;
        this.profunditat = profunditat;
        this.altura = altura;
        this.diamFil = diamFil;                
    }

/**
 * Getter del volum max
 * @return volum max 
 */    
    public double volumMax(){
        return amplada*profunditat*altura;
    } 

/**
 * Getter de l'amplada
 * @return amplada
 */    
    public double getAmplada() {
        return amplada;
    }

/**
 * Getter de la profunditat
 * @return profunditat
 */    
    public double getProfunditat() {
        return profunditat;
    }

/**
 * Getter de l'altura
 * @return altura
 */    
    public double getAltura() {
        return altura;
    }

/**
 * Getter del diàmetre
 * @return diametre filament
 */    
    public double getDiamFil() {
        return diamFil;
    }

/**(non-Javadoc)
 * Mètode per calcular el cost d'un treball
 * @see Maquinas.Maquina#calcularCost(double, double)
 */    
    public double calcularCost(double hores, double material){
        if(hores <= 0){
            throw new IllegalArgumentException("Les hores no poden ser negatives");
        }
        if(hores > MAX_HORA){
            throw new IllegalArgumentException("S'ha superat el nombre màxim d'hora per treball");
        }
        if(material <= 0){
            throw new IllegalArgumentException("La quantitat de material no és vàlida.");
        }
         return hores * PREU_HORA + material * PREU_FIL;
    }

/**
 * Mètode per veure si un treball supera el límit
 * @param durada durada del treball en hores
 * @param material material a utilitzar
 * @param diametre2 diametre del treball
 * @return un booleà que indica si supera el límit o no
 */    
    public boolean superaLimits(double durada, double material, double diametre2){
        return material <= volumMax()
            && diametre2 <= getDiamFil()
            && durada <= MAX_HORA;
    }

    @Override
    public String toString() {
        return super.toString() + "\nAmplada: " + amplada 
                                + "\nProfunditat: " + profunditat
                                + "\nAltura: "+altura
                                + "\nDiametre del fil: "+diamFil;
    }

    
}
