package PARTIE_A.gestion;

import PARTIE_A.modeles.CanardDeCombat;
import PARTIE_A.modeles.CanardPlante;

public class Arene {

    public static void combattre(Equipe e1, Equipe e2) {
        System.out.println("\n DEBUT DU COMBAT ");

        CanardDeCombat c1 = e1.getPremierValide();
        CanardDeCombat c2 = e2.getPremierValide();
        int tour = 1;

        while (c1 != null && c2 != null) {
            System.out.println("\n- Tour " + tour + " ---");

            c1.attaquer(c2);

            if (c2.estKO()) {
                System.out.println(c2.getNom() + " «" + c2.getSurnom() + " est KO !");
                c2 = e2.getPremierValide();
                if (c2 != null) {
                    System.out.println(e2.getNomDresseur() + " envoie " + c2.getSurnom() + " !");
                }
            } else {

                c2.attaquer(c1);

                if (c1.estKO()) {
                    System.out.println(c1.getNom() + " «" + c1.getSurnom() + " est KO !");
                    c1 = e1.getPremierValide();
                    if (c1 != null) {
                        System.out.println(e1.getNomDresseur() + " envoie " + c1.getSurnom() + " !");
                    }
                }
            }

            if (c1 != null && c1 instanceof CanardPlante) {
                ((CanardPlante) c1).regenerer();
            }
            if (c2 != null && c2 instanceof CanardPlante) {
                ((CanardPlante) c2).regenerer();
            }

            tour++;
        }

        System.out.println("\n FIN DU COMBAT ");
        if (e1.touteKO()) {
            System.out.println(
                    "Victoire  de l equipe de " + e2.getNomDresseur() + " en " + (tour - 1) + " tours !");
            System.out.println("Survivants de " + e2.getNomDresseur() + " :");
            e2.afficher();
        } else {
            System.out.println(
                    "Victoire  de l equipe de " + e1.getNomDresseur() + " en " + (tour - 1) + " tours !");
            System.out.println("Survivants de " + e1.getNomDresseur() + " :");
            e1.afficher();
        }
    }
}