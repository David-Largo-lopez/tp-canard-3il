package PARTIE_A.modeles;

import PARTIE_A.interfaces.Combattant;
import PARTIE_A.interfaces.Soignable;

public abstract class CanardDeCombat implements Soignable, Combattant {
    // Attributs privés d'instance
    private final String nom;
    private String surnom;
    private final int pvMax;
    private int pvActuels;
    private int atk;

    // Attributs statiques
    private static int nbCanardsCrees = 0;
    public static final int ATK_MIN = 1;

    // Constructeur
    public CanardDeCombat(String nom, int pvMax, int atk) {
        if (pvMax <= 0 || atk < ATK_MIN) {
            throw new IllegalArgumentException("Erreur : PV > 0 et ATK >= " + ATK_MIN);
        }
        this.nom = nom;
        this.surnom = nom;
        this.pvMax = pvMax;
        this.pvActuels = pvMax;
        this.atk = atk;
        nbCanardsCrees++;
    }

    // Méthodes d'action
    public boolean estKO() {
        return this.pvActuels <= 0;
    }

    public void subirDegats(int degats) {

        this.pvActuels = Math.max(0, this.pvActuels - degats);
        System.out.println(
                this.surnom + " subit " + degats + " dégâts ! (PV: " + this.pvActuels + "/" + this.pvMax + ")");
    }

    public void soigner() {
        this.pvActuels = this.pvMax;
    }

    @Override
    public String toString() {
        return "[" + this.getType() + "] " + this.nom + " «" + this.surnom + "» (PV: " + this.pvActuels + "/"
                + this.pvMax + " | ATK: " + this.atk + ")";
    }

    // Getters et Setter
    public String getNom() {
        return this.nom;
    }

    public String getSurnom() {
        return this.surnom;
    }

    public void setSurnom(String surnom) {
        this.surnom = surnom;
    }

    public int getPvMax() {
        return this.pvMax;
    }

    public int getPvActuels() {
        return this.pvActuels;
    }

    public int getAtk() {
        return this.atk;
    }

    public static int getNbCanardsCrees() {
        return nbCanardsCrees;
    }

    // Méthode abstraite
    public abstract String getType();

    // Méthode de combat
    public void attaquer(CanardDeCombat cible) {
        System.out.println(this.surnom + " attaque " + cible.getSurnom() + " !");
        cible.subirDegats(this.atk);
    }
    
    protected void soignerDe(int montant) {
        if (montant > 0) {
            this.pvActuels = Math.min(this.pvMax, this.pvActuels + montant);
        }
    }

    // Méthodes de double dispatch

    public double etreAttaqueePar(CanardFeu attaquant) {
        return 1.0;
    }

    public double etreAttaqueePar(CanardEau attaquant) {
        return 1.0;
    }

    public double etreAttaqueePar(CanardPlante attaquant) {
        return 1.0;
    }

    public double etreAttaqueePar(CanardClassique attaquant) {
        return 1.0;
    }

    
}