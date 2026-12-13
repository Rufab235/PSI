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

    public double getPotencia() {
        return potencia;
    }

    public double getAmplada() {
        return amplada;
    }

    public double getProfunditat() {
        return profunditat;
    }
    
    /**
     * Funcio embolcall perquè no necessito el paràmetre quantMaterial en aquest cas 
     * @param hores
     * @return
     */
    public double calcularCost(double hores){
        return calcularCost(hores, 0);
    }

    public double calcularCost(double hores, double quantMaterial){
        double cost = 0;
        if(hores>0 && hores<=MAX_HORA){
            cost = hores*PREU_HORA;
        }
        return cost;
    }

    public boolean superaLimits(double durada, double material){
        if(material > amplada*profunditat || durada > MAX_HORA){
            return false;
        } else return true;
    }
     
}
