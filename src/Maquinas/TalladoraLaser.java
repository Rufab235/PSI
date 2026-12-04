package Maquinas;

public class TalladoraLaser extends Maquina{
    private double potencia;
    private double amplada;
    private double profunditat;
    private final static double PREU_HORA = 15;
    private final static double MAX_HORA = 2;

    public TalladoraLaser(int laboratori, String model, int id, boolean usant, double potencia, 
                            double amplada, double profunditat){
        super(id, model, laboratori, usant);
        this.potencia = potencia;
        this.amplada = amplada;
        this.profunditat = profunditat;
    }
     
}
