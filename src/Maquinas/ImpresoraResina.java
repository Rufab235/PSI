package Maquinas;

public class ImpresoraResina extends Maquina {
    private double capacitat;
    private double resolucio;
    private static final double PREU = 2.50;
    private static final double PREUPERML = 0.15;
    private static final int MAXHORES = 12;

// Constructor

<<<<<<< HEAD
    public ImpresoraResina (int id, String model, int laboratori, boolean usant, double capacitat, double resolucio){
=======
    public ImpresoraResina (int laboratori, String model, int id, boolean usant, double capacitat, double resolucio){
>>>>>>> Luis_G
        
        super(id, model, laboratori, usant);
        this.capacitat = capacitat;
        this.resolucio = resolucio;
    }

// Getters

    public double getCapacitat (){
        return capacitat;
    }

    public double getResolucio (){
        return resolucio;
    }

// Mètodes

    public double calcularCost(double hores, double quantMaterial){
        if (hores > MAXHORES || quantMaterial > capacitat){
            return -1;
        } else {
            return (hores * PREU) + (quantMaterial * PREUPERML);
        }
    }
}