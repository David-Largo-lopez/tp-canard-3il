package PARTIE_A.modeles;

public class CanardEau extends CanardDeCombat {
    private int pressionJet;

    public CanardEau(String surnom, int pvMax, int atk, int pressionJet) {
        super("Canard Aquatique", pvMax, atk);
        this.setSurnom(surnom);
        this.pressionJet = pressionJet;
    }

    public CanardEau(String surnom) {
        this(surnom, 110, 12, 50); 
    }

    @Override
    public String getType() {
        return "Eau";
    }

    @Override
    public void attaquer(CanardDeCombat cible) {
        System.out.println("Jet d'eau(pression: " + this.pressionJet + ")!");
        cible.subirDegats(this.getAtk());
    }

    @Override
    public String toString() {
        return super.toString() + " [Pression: " + this.pressionJet + " bar]";
    }
}