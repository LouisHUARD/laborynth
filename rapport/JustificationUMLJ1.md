# SAE 3.3 (J3) : Labo-rynth

Pour cette S.A.E de développement, il nous a fallu faire de nombreux choix de conception. Ceux-ci sont représentés graphiquement par le diagramme de classes UML.
Cependant, le diagramme n'est qu'une représentation qui fournit une "photo" de l'architecture, mais sans les justifications complémentaires. Pour expliciter notre logique, nous utiliserons donc ce rapport.

## Jalon 1

### Le M.V.C   

Pour cette section, nous nous concentrerons uniquement sur la partie concernant les Labyrinthes et les fonctionnalités associées.

Au vu des conditions de la S.A.E (différents types d'affichage, évolution de la structure par jalons), le pattern MVC s'est imposé comme choix évident.
Grâce à lui, nous pouvons isoler les fonctionnalités de la partie graphique, ce qui permet d'avoir un code clair et facilement modulable.

Décorticons ses différentes composantes :

#### Le Modèle

Pour le modèle, nous avons 3 packages principaux :

##### gestionPartie

Dans ce package, on retrouve l'interface la plus importante : LabyrintheGenerique. Celle-ci permet de regrouper toutes les méthodes dont un labyrinthe pourrait avoir besoin, tout en faisant abstraction de sa structure potentielle. On y retrouve donc des questions posées aux Labyrinthes sur la nature des cases, le déplacement d'un joueur et la mise en place de mur (et les méthodes par rapport au MVC). 

Cette interface est notamment implémentée par Labyrinthe, qui va alors répondre à ces différentes questions. Sa structure est représentée par un tableau bidimensionnel de booléens (true=mur). Il contient aussi des cases spécifiques, comme la sortie, l'entrée et le joueur, un chemin optimal, le chemin pris par le joueur, ses caractéristiques...

La difficulté est représentée par une énumération enrichie qui associe un pourcentage de mur à chaque difficulté.

Pour la gestion du mouvement, nous avons opté pour un système de direction qui limite le joueur dans ses déplacements. Cela permet de s'assurer que le joueur ne saute pas de case ou ne se déplace en diagonale.

##### gestionJoueur

Dans ce package, on retrouve toutes les informations ayant trait au "Mode progression".

Ainsi, on retrouve le Joueur, sérialisable, identifié par son nom et sa dernière connexion. De plus, celui-ci contient sa progression, qui contient elle-même des étapes. Les étapes représentent des défis (niveaux). Chaque joueur en contient 3, et a besoin d'au moins finir un des défis (labyrinthes) pour avoir accès au suivant. Chaque étape contient donc trois labyrinthes, des défis, qui reprennent les trois difficultés. Ceux-ci sont associés à des médailles, qui représentent la performance du joueur. Or pour le chemin optimal, Argent s'il n'a jamais reculé et Bronze s'il a au moins fini le labyrinthe. 

À noter que le joueur est découplé des labyrinthes, on ne sauvegarde que son résultat. Ainsi, s'il veut améliorer sa médaille, il aura affaire à un labyrinthe différent.

##### generationLabyrinthe

Dans ce package, on retrouve les différentes classes nécessaires à la création/génération de labyrinthes.

Ainsi, on retrouve une Factory, SimpleMazeFactory (qui étend MazeFactory). Celle-ci permet de générer un labyrinthe à partir de largeur, hauteur, difficulté et d'un générateur (le LabyrintheType est un prototype).
Elle peut aussi retourner un LabyrintheNull en cas de problème.

Les Generators mentionnés précédemment sont des implémentations de MazeGenerator, qui permettent de "remplir" la structure du labyrinthe, c'est-à-dire poser ses murs.
Ils sont au nombre de deux : fullAlea place au hasard les murs selon la probabilité qu'une case en soit un, puis vérifie s'il existe un chemin. PathFirstWallLast quant à lui, utilise le parcours en profondeur pour fixer un chemin entre l'entrée et la sortie, puis place un nombre de murs qui équivaut au pourcentage fourni par la difficulté.

#### La Vue

Les vues labyrinthes sont des implémentations de VueLabyrintheGenerique. Ayant des points communs, elles étendent la même classe abstraite VueLabyrinthe, qui permet notamment de dessiner le labyrinthe fourni.

Il existe deux classes concrètes : VueLabyrintheTotale, qui représente le joueur  en temps réel au sein du labyrinthe, et VueLabyrinthePartielle (utilisée à l'étape 3), qui permet de créer une minimap avec les cases alentour au joueur. De plus, sa portée est modifiable.

MenuPrincipal permet de générer la vue concernant le menu principal, nous pouvons naviguer dans les différents menus grâce à cette vue.

MenuLibre permet la création du menu afin de créer le labyrinthe du mode de jeu Libre.

MenuSelectionLabyrinthe permet de créer la vue concernant la sélection de l'étape en fonction de la progression du Joueur + 1.

SelectionEtape permet de créer la vue concernant le choix du défi de l'étape en fonction de Facile, Moyen et Difficile.

VueCreationJoueur permet de créer la vue concernant la création d'un profil de Joueur.

VueMenuChargerProfil permet de créer la vue concernant le chargement d'un profil existant d'un Joueur créé auparavant.

#### Le Contrôleur

Le contrôleur gère le mouvement effectué depuis la vue en envoyant au modèle la position du joueur à chaque déplacement.

### Le reste de l'application

#### GameManager

GameManager est un singleton qui permet de centraliser les informations nécessaires à l'application (le Joueur, le LabyrintheActif, où on se situe dans la progression) et les méthodes qui les récupèrent/les utilisent. Il est appelé par les vues pour mettre à jour l'application.

#### StageManager et reste des vues

StageManager est aussi un Singleton, mais qui se concentre uniquement sur l'aspect visuel. Il permet notamment de changer de scène active ou de revenir en arrière. 
À noter que, bien souvent, les vues sont régénérées pour prendre en compte les éventuelles modifications de GameManager.