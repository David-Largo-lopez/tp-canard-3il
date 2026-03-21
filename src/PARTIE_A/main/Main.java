package PARTIE_A.main;

// Imports
import PARTIE_A.gestion.Arene;
import PARTIE_A.gestion.Equipe;
import PARTIE_A.modeles.CanardClassique;
import PARTIE_A.modeles.CanardConfus;
import PARTIE_A.modeles.CanardDeCombat;
import PARTIE_A.modeles.CanardEau;
import PARTIE_A.modeles.CanardFeu;
import PARTIE_A.modeles.CanardPlante;

public class Main {
    public static void main(String[] args) {
        //  Création de deux équipes
        Equipe equipeSacha = new Equipe("Sacha");
        equipeSacha.ajouter(new CanardFeu("Gerardo", 39, 52, 1.0));
        equipeSacha.ajouter(new CanardConfus("Coin-Coin"));
        equipeSacha.ajouter(new CanardPlante("Fernando", 45, 49));

        Equipe equipeOndine = new Equipe("Ondine");
        equipeOndine.ajouter(new CanardEau("Carlos", 44, 48, 50));
        equipeOndine.ajouter(new CanardClassique("Marcelo", 50, 45));
        equipeOndine.ajouter(new CanardFeu("Pedro", 42, 55, 1.2));

        //  Affichage des deux équipes
        equipeSacha.afficher();
        System.out.println();
        equipeOndine.afficher();

        //  Lancement du combat
        Arene.combattre(equipeSacha, equipeOndine);

        System.out.println("Nombre total de canards crees dans le jeu : " + CanardDeCombat.getNbCanardsCrees());
        System.out.println("Nombre d'equipes formees : " + Equipe.getNbEquipesCrees());
    }
}