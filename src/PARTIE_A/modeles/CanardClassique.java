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
}