package PARTIE_A.modeles;

public class CanardPlante extends CanardDeCombat {

    public CanardPlante(String surnom, int pvMax, int atk) {
        super("Canard Végétal", pvMax, atk);
        this.setSurnom(surnom);
    }

    public CanardPlante(String surnom) {
        this(surnom, 120, 8);
    }

    @Override
    public String getType() {
        return "Plante";
    }

    public void regenerer() {
        int soin = (int) (this.getPvMax() * 0.10);
        this.soignerDe(soin);
        System.out.println(this.getSurnom() + " utilise Synthèse et récupère " + soin + " PV ! (PV: "
                + this.getPvActuels() + "/" + this.getPvMax() + ")");
    }

    @Override
    public String toString() {
        return super.toString();
    }
}