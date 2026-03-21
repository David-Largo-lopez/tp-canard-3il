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
    public double etreAttaqueePar(CanardFeu attaquant) {
        return 0.5;
    }

    @Override
    public double etreAttaqueePar(CanardEau attaquant) {
        return 0.5;
    }

    @Override
    public double etreAttaqueePar(CanardPlante attaquant) {
        return 2.0;
    }

    
    @Override
    public void attaquer(CanardDeCombat cible) {
        double mult = cible.etreAttaqueePar(this);
        int degatsFinaux = (int) (this.getAtk() * mult);

        System.out.println("Jet d'eau(pression: " + this.pressionJet + ") sur " + cible.getSurnom()
                + " ! (Multiplicateur: x" + mult + ")");
        cible.subirDegats(degatsFinaux);
    }

    @Override
    public String toString() {
        return super.toString() + " [Pression: " + this.pressionJet + " bar]";
    }
}