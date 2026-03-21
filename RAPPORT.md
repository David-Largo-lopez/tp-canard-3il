 # Réflexion R1 : Duplication des états intrinsèques - Partie A.1

 Il conviendra de séparer l'état extrinsèque
les données propres à l'individu : pvActuels, surnom
de l'état intrinsèque tel que les données partagées par l'espèce : 
nom, pvMax, atk.
 L'utilisation du patron de conception  via la composition et les 
énumérations permettra de faire pointer tous les 
canards d'une même espèce vers une
 instance unique de leurs statistiques de base.

 
 
 ## Héritage et Spécialisation - Partie A.2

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


 ## Réflexion R2 : Partie A.3

L'approche consistant à surcharger `getMultiplicateur` dans la classe attaquante échoue à la compilation. 

Dans la méthode `attaquer(CanardDeCombat cible)`, le type déclaré de la cible est `CanardDeCombat`. apres  la phase de compilation, Java utilise la résolution statique pour trouver la méthode surchargée correspondante. mais, aucune méthode `getMultiplicateur(CanardDeCombat)` n'existe. 
Le compilateur ignore le type réel de l'objet à l'exécution résolution dynamique. 
La surcharge ou choix des paramètresse se fait à la compilation, mais à la redéfinition ou le choix de l'objet qui exécute la méthode, se fait à l'exécution.


##  Interfaces et Limites de l'Héritage Partie A.3

### Réflexion R3 :

Pour gérer les multiplicateurs entre 4 types de canards, j'ai dû d'écrire 16 méthodes `etreAttaqueePar` 4 de base + 12 redéfinitions. Si  j'ajoute un 5ème type Électrique par exemple, il faudra modifier la classe mère et toutes les sous classes existantes. Bien que le Double Dispatch supprime les `if/else`, il crée un couplage fort et viole le principe Ouvert/Fermé OCP. L'ajout d'un nouveau type est lourd et impacte le code existant.

### Réflexion R4 : L'utilité des Interfaces
Les interfaces `Soignable` et `Combattant` établise des contrats déconnectés de la hiérarchie des classes. Si l'arène doit un jour faire combattre un `Robot` ou un `Dresseur` qui ne sont pas des `CanardDeCombat`, ces entités n'auront qu'à implémenter l'interface `Combattant`. L'Arène pourra ainsi les faire interagir sans se soucier de leur nature profonde. C'est le principe de ségrégation des interfaces ISP.

### Réflexion R5 : L'explosion combinatoire
Créer une classe `CanardConfus` qui hérite de `CanardEau` montre une limite grave. Si le jeu possède 4 types élémentaires (Feu, Eau, Plante, Normal) et 3 états anormaux (Confus, Enragé, Peureux), l'utilisation exclusive de l'héritage forcerait la création de 12 classes (4x3), comme `CanardFeuConfus`, `CanardPlantePeureux`, etc. C'est ce que vous  appelle dans le sujet  l'explosion combinatoire. 