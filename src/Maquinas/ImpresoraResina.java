package Maquinas;

public class ImpresoraResina extends Maquina {
    private double capacitat;
    private double resolucio;
    private static final double PREU = 2.50;
    private static final double PREUPERML = 0.15;
    private static final int MAXHORES = 12;


/**
 * Constructor de la classe ImpresoraResina
 * @param laboratori num de laboratori
 * @param model model de la maquina
 * @param id codi identificador de la maquina
 * @param usant booleà que indica si s'està utilitzant o no la maquina
 * @param capacitat capacitat del tanc
 * @param resolucio resolució de la maquina
 */
    public ImpresoraResina (int laboratori, String model, int id, boolean usant, double capacitat, double resolucio){
        
        super(id, model, laboratori, usant);
        
        if (laboratori < 0 || id < 0 || capacitat <= 0 || resolucio <= 0) {
            throw new IllegalArgumentException("Les dades de la impressora no són vàlides.");
        }

        this.capacitat = capacitat;
        this.resolucio = resolucio;
    }

/**
 * Getter de capacitat
 * @return capacitat
 */
    public double getCapacitat (){
        return capacitat;
    }

/**
 * Getter de resolució
 * @return resolució
 */    
    public double getResolucio (){
        return resolucio;
    }


/**(non-Javadoc)
 * Mètode per calcular el cost d'un treball
 * @see Maquinas.Maquina#calcularCost(double, double)
 */
    public double calcularCost(double hores, double quantMaterial){
    if (hores <= 0) {
        throw new IllegalArgumentException("Les hores no poden ser negatives");
    }
    if(hores > MAXHORES){
        throw new IllegalArgumentException("S'ha superat el nombre màxim d'hores");
    }
    if (quantMaterial < 0 ) {
        throw new IllegalArgumentException("La quantitat de material no pot ser negativa");
    }
    if(quantMaterial > capacitat){
        throw new IllegalArgumentException("S'ha superat la capacitat del tanc");
    }

    return (hores * PREU) + (quantMaterial * PREUPERML);

    }

/**
 * Mètode per veure si es supera els límits de la maquina
 * @param durada durada del treball en hores
 * @param material capacitat del treball
 * @return un booleà que indica si es supera els límits o no
 */    
    public boolean superaLimits(double durada, double material){
        return material <= capacitat && durada <= MAXHORES;
    }

    @Override
    public String toString() {
        
        return super.toString() +"\nCapacitat: "+capacitat
                                +"\nResolucio: "+resolucio;
    }
}