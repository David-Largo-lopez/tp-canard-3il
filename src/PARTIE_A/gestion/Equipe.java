package PARTIE_A.gestion;

import PARTIE_A.modeles.CanardDeCombat;

public class Equipe {
    private final String nomDresseur;
    private CanardDeCombat[] canards;
    private int nbCanardsActuels;
    private static int nbEquipesCrees = 0;

    public Equipe(String nomDresseur) {
        this.nomDresseur = nomDresseur;
        this.canards = new CanardDeCombat[6];
        this.nbCanardsActuels = 0;
        nbEquipesCrees++;
    }

    public boolean ajouter(CanardDeCombat c) {
        if (this.nbCanardsActuels < 6) {
            this.canards[this.nbCanardsActuels] = c;
            this.nbCanardsActuels++;
            return true;
        }
        System.out.println("L'equipe de " + this.nomDresseur + " est pleine !");
        return false;
    }

    public void retirer(String surnom) {
        for (int i = 0; i < this.nbCanardsActuels; i++) {
            if (this.canards[i].getSurnom().equals(surnom)) {
                for (int j = i; j < this.nbCanardsActuels - 1; j++) {
                    this.canards[j] = this.canards[j + 1];
                }
                this.canards[this.nbCanardsActuels - 1] = null;
                this.nbCanardsActuels--;
                break;
            }
        }
    }

    public CanardDeCombat getPremierValide() {
        for (int i = 0; i < this.nbCanardsActuels; i++) {
            if (!this.canards[i].estKO()) {
                return this.canards[i];
            }
        }
        return null;
    }

    public void soignerTous() {
        for (int i = 0; i < this.nbCanardsActuels; i++) {
            this.canards[i].soigner();
        }
    }

    public void afficher() {
        System.out.println("=== EQUIPE de " + this.nomDresseur + " ===");
        for (int i = 0; i < this.nbCanardsActuels; i++) {
            System.out.println(this.canards[i].toString());
        }
    }

    public boolean touteKO() {
        return this.getPremierValide() == null;
    }

    public String getNomDresseur() {
        return nomDresseur;
    }

    public static int getNbEquipesCrees() {
        return nbEquipesCrees;
    }
}