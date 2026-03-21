## Section 1 - Architecture Partie A
Diagramme UML

`tp-canard-3il\img_UML\UML_Partie_A.jpg`


Réponses aux reflexions

# Pourquoi CanardDeCombat est abstraite :
La classe CanardDeCombat est abstraite pour empêcher de créer un canard générique qui n'aurait pas d'élément. Dans notre jeu, un canard doit forcément être d'un type précis (Feu, Eau, etc.). En même temps, cela garanti que tous les canards auront toujours une base commune (des PV, une attaque, une méthode soigner) peu importe leur type.

# Réflexion R1 : Duplication des états
Il conviendra de séparer l'état extrinsèque (les données propres à l'individu : pvActuels, surnom) de l'état intrinsèque (les données partagées par l'espèce : nom, pvMax, atk). L'utilisation de la composition et des énumérations permettra de faire pointer tous les canards d'une même espèce vers une instance unique de leurs statistiques de base.

# Héritage et Spécialisation
L'architeture repose sur un polymorphisme d'héritage. La classe CanardDeCombat centralise la logique globale, l'encapsulation des PV, et la gestion de la santé via soignerDe. Les sous-classes se concentrent uniquement sur leurs spécificités.
L'extension de comportement : CanardFeu et CanardEau redéfinissent la méthode attaquer pour altérer la logique mathématique et l'affichage. L'ajout de comportement : CanardPlante introduit une méthode exclusive regenerer.
Principe DRY : L'utilisation stricte du chaînage de constructeurs via this couplée à l'appel de la classe mère via super garantit qu'aucune donnée d'initialisation n'est dupliquée.

# Réflexion R2 : Le piège de la résolution statique
L'approche consistant à surcharger getMultiplicateur dans la classe ataquante échoue à la compilation. Dans la méthode ataquer(CanardDeCombat cible), le type déclaré de la cible est CanardDeCombat. Lors de la compilation, Java utilise la résolution statique pour trouver la méthode correspondante, mais aucune méthode getMultiplicateur pour un CanardDeCombat générique n'existe.
Le compilateur ignore le type réel de l'objet à l'exécution. C'est ici que le polymorphisme est utile : il permet à la méthode attaquer de fonctionner en déléguant le calcul à la cible elle-même à l'exécution, sans que le compilateur ne bloque.

# Réflexion R3 : Le coût des méthodes
Pour gérer les multiplicateurs entre 4 types de canards, j'ai dû écrire 16 mthodes etreAttaqueePar. Si j'ajoute un 5ème type Électrique par exemple, il faudra modifier la classe mère et toutes les sous-classes existantes. Bien que cela supprime les if/else, cela crée un couplage fort. L'ajout d'un nouveau type est lourd et impacte trop le code existant.

# Réflexion R4 : L'utilité des Interfaces
Les interfaces Soignable et Combattant établissent des contrats déconnectés de l'héritage. Si l'arène doit un jour faire combattre un Robot ou un Dreseur qui ne sont pas des canards, ces entités n'auront qu'à implémenter l'interface Combattant. L'Arène pourra ainsi les faire interagir sans se soucier de leur nature profonde.

# Réflexion R5 : L'explosion combinatoire
Créer une classe CanardConfus qui herite de CanardEau montre une limite grave. Si le jeu possède 4 types élémentaires et 3 états anormaux (Confus, Enragé, Peureux), utiliser l'héritage forcerait la création de 12 classes (4x3), comme CanardFeuConfus ou CanardPlantePeureux. C'est l'explosion combinatoire.

# Réflexion R6 : Le danger de l'instanceof
L'utilisation de instancef dans l'Arène est une mauvaise pratique. Cela force l'Arène à connaître l'existence des classes spécifiques.
 Il faudrait donc que déclarer une methode finDeTour() vide par défaut dans la classe mère CanardDeCombat. L'Arène appellerait simplement canard.finDeTour() pour tous les combattants.
CanardPlante redéfinirait cette méthode pour appeler regenerer. Un eventuel CanardGlace la redéfinirait pour perdre des PV. L'avantage est que l'Arène devient aveugle aux types, et on peut ajouter de nouveaux canards sans jamais modifier le code de l'Arène.