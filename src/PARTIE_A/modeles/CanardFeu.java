package PARTIE_A.modeles;

public class CanardFeu extends CanardDeCombat {
    private double intensiteFlamme;

    public CanardFeu(String surnom, int pvMax, int atk, double intensiteFlamme) {
        super("Canard Flamme", pvMax, atk);
        this.setSurnom(surnom);

        if (intensiteFlamme < 0.8 || intensiteFlamme > 1.5) {
            throw new IllegalArgumentException("L'intensité doit être comprise entre 0.8 et 1.5");
        }
        this.intensiteFlamme = intensiteFlamme;
    }

    public CanardFeu(String surnom) {
        this(surnom, 80, 15, 1.2);
    }

    @Override
    public String getType() {
        return "Feu";
    }

    @Override
    public double etreAttaqueePar(CanardFeu attaquant) {
        return 0.5;
    }

    @Override
    public double etreAttaqueePar(CanardEau attaquant) {
        return 2.0;
    }

    @Override
    public double etreAttaqueePar(CanardPlante attaquant) {
        return 0.5;
    }

    @Override
    public void attaquer(CanardDeCombat cible) {
        double mult = cible.etreAttaqueePar(this);

        int degatsFinaux = (int) (this.getAtk() * this.intensiteFlamme * mult);

        System.out.println(this.getSurnom() + " attaque " + cible.getSurnom() + " avec ses flammes ! (Multiplicateur: x"
                + mult + ")");
        cible.subirDegats(degatsFinaux);
    }

    @Override
    public String toString() {
        return super.toString() + " [Intensité: " + this.intensiteFlamme + "]";
    }
}