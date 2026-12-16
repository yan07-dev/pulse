package fr.yandev.pulse;
public class Disk extends Composants{

    private int pourcentage;

    public Disk(String nom, int pourcentage){
        super(nom);
        this.pourcentage = pourcentage;
    }
    
    public double getPourcentage(){
        return this.pourcentage;
    }

}
