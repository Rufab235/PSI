public class Filament extends Maquina {
    private double amplada;     //mm
    private double profunditat; //mm
    private double altura;      //mm
    private double diamFil;     //mm
    private static final double PREU_HORA = 1.5;
    private static final double PREU_FIL = 0.05;
    private static final int MAX_HORA = 24;

    public Filament(int laboratori, String model, int id, boolean usant, double amplada, 
                    double profunditat, double altura, double diamFil){
        super(laboratori, model, id, usant);
        this.amplada = amplada;
        this.profunditat = profunditat;
        this.altura = altura;
        this.diamFil = diamFil;                
    }

    
}
