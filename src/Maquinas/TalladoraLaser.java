package Maquinas;

public class TalladoraLaser extends Maquina{
    private double potencia;
    private double amplada;
    private double profunditat;
    private final static double PREU_HORA = 15;
    private final static double MAX_HORA = 2;

/**
 * Constructor de la classe TalladoraLaser
 * @param laboratori num laboratori
 * @param model model de la maquina
 * @param id codi identificador de la maquina
 * @param usant booleà que indica si s'està utilitzant o no la maquina
 * @param potencia potència en W de la màquina
 * @param amplada amplda de la mqaquina
 * @param profunditat profunditat de la maquina
 */    
    public TalladoraLaser(int laboratori, String model, int id, boolean usant, double potencia, 
                            double amplada, double profunditat){
        super(id, model, laboratori, usant);

        if (laboratori < 0 || id < 0 || potencia <= 0 || amplada <= 0 || profunditat <= 0) {
            throw new IllegalArgumentException("Les dades de la talladora làser no són vàlides.");
        }
        
        this.potencia = potencia;
        this.amplada = amplada;
        this.profunditat = profunditat;
    }

/**
 * Getter de potència
 * @return potencia
 */    
    public double getPotencia() {
        return potencia;
    }

/**
 * Getter d'amplada
 * @return amplada
 */    
    public double getAmplada() {
        return amplada;
    }

/**
 * Getter de profunditat
 * @return profunditat
 */    
    public double getProfunditat() {
        return profunditat;
    }
    
/**
* Funcio embolcall perquè no necessito el paràmetre quantMaterial en aquest cas 
* @param hores hores de treball
* @return el cost d'un treball
*/
    public double calcularCost(double hores){
        return calcularCost(hores, 0);
    }

/**(non-Javadoc)
 * Mètode per calcular el cost d'un treball
 * @see Maquinas.Maquina#calcularCost(double, double)
 */    
    public double calcularCost(double hores, double quantMaterial){
        if (hores <= 0 ) {
            throw new IllegalArgumentException("Les hores no poden ser negatives");
        }
        if(hores > MAX_HORA){
            throw new IllegalArgumentException("S'ha superat el nombre màxim d'hores");
        }
        if (quantMaterial < 0) {
            throw new IllegalArgumentException("La quantitat de material no pot ner negativa");
        }

        return hores * PREU_HORA;
    }

/**
 * Mètode per veure si es supera els límits d'un treball o no
 * @param durada durada en hores del treball
 * @param material dimensions del treball
 * @return un booleà que indica si s'ha superat o el límit
 */    
    public boolean superaLimits(double durada, double material){
         return material <= amplada * profunditat && durada <= MAX_HORA;
    }
     
    @Override
    public String toString() {
        return super.toString() + "\nPotencia: "+potencia
                                + "\nAmplada: "+amplada
                                + "\nProfunditat: "+profunditat;
    }
}
