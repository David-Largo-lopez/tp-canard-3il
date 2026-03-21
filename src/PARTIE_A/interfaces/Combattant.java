package PARTIE_A.interfaces;

import PARTIE_A.modeles.CanardDeCombat;

public interface Combattant {
    void attaquer(CanardDeCombat cible);

    boolean estKO();

    String getNom();
}