package Maquinas;

import Treballs.*;
import Usuaris.*; 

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
        super(id, model, laboratori, usant);
        this.amplada = amplada;
        this.profunditat = profunditat;
        this.altura = altura;
        this.diamFil = diamFil;                
    }

    public double volumMax(){
        return amplada*profunditat*altura;
    } 

    public double getAmplada() {
        return amplada;
    }

    public double getProfunditat() {
        return profunditat;
    }

    public double getAltura() {
        return altura;
    }

    public double getDiamFil() {
        return diamFil;
    }

    public double calcularCost(double hores, double material){
        double cost = 0;
        if(hores>0 && hores <= MAX_HORA){
            cost = hores*PREU_HORA + material*PREU_FIL; 
        }
        return cost;
    }

    public boolean superaLimits(double durada, double material, double diametre2){
        if(material > volumMax() || diametre2 > getDiamFil() || durada > MAX_HORA){
            return false;
        } else return true;
    }


    
}
