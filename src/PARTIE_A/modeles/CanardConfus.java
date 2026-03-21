package PARTIE_A.modeles; 

import java.util.Random;

public class CanardConfus extends CanardEau {
    private boolean enrage = false;
    private final Random random = new Random();

    public CanardConfus(String surnom) {
        super(surnom);
    }

    @Override
    public String toString() {
        return super.toString() + " [Confus]";
    }

    public void migraine() {
        System.out.println(this.getSurnom() + " se tient la tête... COIN. COIN.");
        this.enrage = true;
    }

    @Override
    public int getAtk() {

        return this.enrage ? super.getAtk() * 2 : super.getAtk();
    }

    @Override
    public void attaquer(CanardDeCombat cible) {

        if (random.nextInt(4) == 0) {
            System.out.println(this.getSurnom() + " est confus ! Il se cogne la tête... Coin coin ?");

            super.attaquer(this);
        } else {

            super.attaquer(cible);
        }

        if (this.enrage) {
            this.enrage = false;
        }
    }
}