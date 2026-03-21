package PARTIE_A.modeles;

public class CanardClassique extends CanardDeCombat {

    public CanardClassique(String surnom, int pvMax, int atk) {
        super("Canard Classique", pvMax, atk);
        this.setSurnom(surnom);
    }

    public CanardClassique(String surnom) {
        this(surnom, 100, 10);
    }

    @Override
    public String getType() {
        return "Normal";
    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    public void attaquer(CanardDeCombat cible) {
        double mult = cible.etreAttaqueePar(this);

        int degatsFinaux = (int) (this.getAtk() * mult);

        System.out.println(this.getSurnom() + " attaque " + cible.getSurnom() + " ! (Multiplicateur: x" + mult + ")");
        cible.subirDegats(degatsFinaux);
    }
}