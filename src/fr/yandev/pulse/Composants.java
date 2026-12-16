package fr.yandev.pulse;

public abstract class Composants {
    public abstract double getPourcentage();

    private String nom;

    public Composants(String nom){
        this.nom = nom;
    }

    public String getNom(){
        return this.nom;
    }
}
