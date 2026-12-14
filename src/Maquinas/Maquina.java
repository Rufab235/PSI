package Maquinas;

public abstract class Maquina {
    private int codi_indentificador;
    private String model;
    private int laboratori;
    private boolean usant;

/**
* Constructor de la classe pare Maquina
* 
* @param codi_indentificador   Codi identificador de la maquina
* @param model     Model de la maquina
* @param laboratori    Número de laboratori on es situa la maquina
*/

    public Maquina (int codi_indentificador, String model, int laboratori, boolean usant){
        this.codi_indentificador = codi_indentificador;
        this.model = model;
        this.laboratori = laboratori;
        this.usant = usant;
    }

/**
* Getter del codi identificador
* 
* @return Codi identificador de la maquina
*/
    public int getid (){
        return codi_indentificador;
    }

/**
* Getter del model
* 
* @return Model de la maquina
*/
    public String getModel (){
        return model;
    }   

/**
* Getter del numero de laboratori
* 
* @return Número de laboratori de la maquina
*/    
    public int getlaboratori (){
        return laboratori;
    }

/**
* Getter si la maquina està en ús
* 
* @return True/False si s'està utilizant o no la màquina
*/    
    public boolean getUsant (){
        return usant;
    }

/**
* Cambiar l'estat d'un treball
* @param usant
*/
    public void setUsant(boolean usant) {
        this.usant = usant;
    }
    
/**
* Mètode per calcular el cost de producció d'una maquina
* 
* @param hores     Hores de treball
* @param quantMaterial     Quantitat de material per fer el treball
* @return El cost de producció de la maquina
*/
    public abstract double calcularCost(double hores, double quantMaterial);

/**(non-Javadoc)
 * Mètode toString
 * @see java.lang.Object#toString()
 */    
    public String toString (){
        String text = "\n Codi identificador: " + codi_indentificador + "\n Model:" 
            + model + "\n Num laboratori:" + laboratori;
        if(usant) text += "\nEstat: Treballant";
        else text += "\nEstat: Lliure";
        text += "\n Tipus de maquina: ";
        if(this instanceof Filament) text += "Filament";
        else if(this instanceof ImpresoraResina) text += "Resina";
        else text += "Talladora Laser";
        return text;
    }

/**
 * Mètode per comprobar si supera els límits de la màquina
 * @param durada durada del treball
 * @param material material del treball
 * @return booleà indicant si supera els límits
 */    
    public boolean superaLimits(double durada, double material){
        return true;
    }

/**
 * Mètode per comprobar si supera els límits de la màquina
 * @param durada durada del treball
 * @param material material del treball
 * @param diametre2 diàmetre del treball
 * @return booleà que indica si supera els límits
 */    
    public boolean superaLimits(double durada, double material, double diametre2){
        return true;
    }



}