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
    public void attaquer(CanardDeCombat cible) {
        int degatsFinaux = (int) (this.getAtk() * this.intensiteFlamme);
        System.out.println(this.getSurnom() + " attaque " + cible.getSurnom() + " avec ses flammes !");
        cible.subirDegats(degatsFinaux);
    }

    @Override
    public String toString() {
        return super.toString() + " [Intensité: " + this.intensiteFlamme + "]";
    }
}