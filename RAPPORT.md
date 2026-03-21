 # Réflexion R1 : Duplication des états intrinsèques - Partie A.1

 Il conviendra de séparer l'état extrinsèque
les données propres à l'individu : pvActuels, surnom
de l'état intrinsèque tel que les données partagées par l'espèce : 
nom, pvMax, atk.
 L'utilisation du patron de conception  via la composition et les 
énumérations permettra de faire pointer tous les 
canards d'une même espèce vers une
 instance unique de leurs statistiques de base.

 
 
 # Héritage et Spécialisation - Partie A.2

L'architecture repose sur un polymorphisme d'héritage.
 La classe `CanardDeCombat` centralise la logique global, l'encapsulation des PV, gestion de la santé via `soignerDe()`.
 Les sous-classes se concentrent uniquement sur leurs spécificités de comportement:

 L'extension de comportement : `CanardFeu` et `CanardEau` sont redefinit avec @Override
 la méthode attaquer() pour altérer  la logique mathématique  et l'affichage.

 L'ajout de comportement : `CanardPlante` introduit une méthode exclusive regenerer().
 Principe DRY :
 L'utilisation stricte du chaînage de constructeurs 
this() couplée à l'appel de la classe mère super() cela va garantir qu'aucune donnée d'initialisation
 n'est dupliquée entre les classes.