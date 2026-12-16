package fr.yandev.pulse;

public class Gpu extends Composants{

    private int pourcentage;

    public Gpu(String nom, int pourcentage){
        super(nom);
        this.pourcentage = pourcentage;
    }
    
    public double getPourcentage(){
        return this.pourcentage;
    }


}
