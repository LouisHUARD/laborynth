# Jeu de labyrinthes : Labo-rynthe

## Equipe et organisation du travail

### J3 :  

#### HOYLAERTS Noah  
A retranscris l'UML (V3) avec PlantUML  
A rédigé le rapport  
(Malade pendant le début du projet)
#### HUARD Louis  
A fait le diagramme de cas d'utilisation et les fiches descriptives "Afficher progression"/"Lancer mode progression"/"Déplacer joueur"   
A participé à la création du diagramme UML (V1) et à la correction de l'UML (V3)  
A participé à la rédaction du rapport  

#### LECLERCQ Enzo  
A fait la fiche descriptive "Charger profil"   
A participé à la création du diagramme UML (V2)  
A participé à la rédaction du rapport

#### SAUVE Jérôme  
A fait le prototype basse fidélité   
A participé à la création du diagramme UML. (V1,V2,V3)  


## Cas d’utilisation

### Diagramme de cas d'utilisation :

![Diagramme de classes](./img/DCU.PNG)

### Fiches descriptives et prototypes :

#### Charger profil 
##### fiche descriptive
Système : Jeu de labyrinthes Labo-rynth   
Cas d'utilisation : Charger profil

Acteur principal : Utilisateur  
Déclencheur :  
Autres acteurs: 

Préconditions:  
Garanties en cas de succès : Le profil et chargé et la progression est affichée.
Garanties minimales: Aucune profil n'est chargé

Scénario nominal :
1. L'utilisateur sélectionne "Charger profil"
2. Le système affiche la liste des profils, avec le nom
3. L'utilisateur sélectionne le profil qu'il veut charger
4. Le système charge le profil et apelle le cas "Afficher progression"

Scénario alternatifs :  

##### Prototype
![Menu principal - l'utilisateur sélectionne "Charger profil"](./img/1-1.png)
![Menu sélection de profil - l'utilisateur sélectionne le profil souhaité et sélectionne "Afficher progression"](./img/1-2.png)
![Fenêtre Afficher Progression - l'utilisateur arrive sur une page mettant en forme la progression du profil choisi.](./img/1-3.png)

#### Afficher progression
##### Fiche descriptive
Système : Jeu de labyrinthes Labo-rynth   
Cas d'utilisation : Afficher progression

Acteur principal : Utilisateur  
Déclencheur :  
Autres acteurs: 

Préconditions: Un profil est sélectionné
Garanties en cas de succès: La progression du joueur est affichée, il peut alors "Lancer mode progression" en sélectionnant un labyrinthe.
Garanties minimales: L'affichage reste inchangé.

Scénario nominal :
1. L'utilisateur sélectionne "Afficher progression"
2. Le système lui montre sa progression triée par étape, puis par défi (dans l'ordre de difficulté, avec le score associé et une couleur si le défi a été validé).

##### Prototype
![Menu sélection de profil - l'utilisateur sélectionne le profil souhaité et sélectionne "Afficher progression"](./img/2-1.png)
![Fenêtre Afficher Progression - l'utilisateur sélectionne "Sélectionner Joueur".](./img/2-2.png)
![Menu Principal - l'utilisateur se retrouve au menu principal, avec l'option "Lancer partie : progression" accessible.](./img/2-3.png)

#### Lancer mode progression
##### Fiche descriptive
Système : Jeu de labyrinthes Labo-rynth   
Cas d'utilisation : Lancer mode progression

Acteur principal : Utilisateur  
Déclencheur :  
Autres acteurs: 

Préconditions: Un profil est sélectionné
Garanties en cas de succès: La partie est lancée et le labyrinthe correspondant est affiché.
Garanties minimales: Aucun labyrinthe n'est affiché et la partie est annulée.  

Scénario nominal :
1. L'utilisateur sélectionne "Lancer en mode progression"
2. Le système affiche la fenêtre de progression 
3. L'utilisateur sélectionne le niveau qu'il souhaite jouer
4. Le système génère le labyrinthe en fonction des paramètres correspondants et l'affiche.
Scénario alternatifs :  

##### Prototype
![Menu Principal - l'utilisateur sélectionne "Lancer partie : progression".](./img/3-1.png)
![Menu sélection étape - l'utilisateur sélectionne l'étape souhaitée et appuie sur "Sélectionner Étape".](./img/3-2.png)
![Menu sélection Difficulté - l'utilisateur peut sélectionner la difficulté d'étape souhaitée.](./img/3-3.png)
![Fenêtre Labyrinthe - l'utilisateur se retrouve dans une partie dans un labyrinthe généré selon les paramètres choisis.](./img/3-4.png)

#### Déplacer joueur
##### Fiche descriptive
Système : Jeu de labyrinthes Labo-rynth   
Cas d'utilisation : Déplacer joueur

Acteur principal : Utilisateur  
Déclencheur :  
Autres acteurs: 

Préconditions: Un défi d'étape (i.e un labyrinthe) est ouvert et en cours.    
Garanties en cas de succès: Le pion symbolisant le joueur dans le labyrinthe est déplacé (visuel) et sa position enregistrée.  
Garanties minimales: Le deplacement n'est pas effectué et rien n'est enregistré. 

Scénario nominal :
1. L'utilisateur choisit de déplacer son pion en appuyant sur une touche (flèches directionnelles) ou sur un bouton pointant vers une direction.
2. Le système vérifie que la case est innocupée et déplace le pion.

Scénario alternatifs :  
(A) : Déplacement dans un mur  
A l'étape 1, le joueur essaye de déplacer son pion dans une case occupée dans par un mur (soit un mur du labyrinthe, soit un des murs qui l'entourent)

2(A) : Le système fait vibrer le pion sur place ou émet un son. Retour à l'étape 1

(B): Le joueur se déplace dans la sortie

2(B) : Le système fait valider le défi et propose au joueur de soit passer au défi suivant de l'étape (si il existe), soit d'afficher sa progression. 

##### Prototype
![Fenêtre Labyrinthe - l'utilisateur sélectionne une flèche lui permettant de se déplacer sur la droite.](./img/4-1.png)
![Fenêtre Labyrinthe - l'utilisateur, s'étant déplacé à droite, sélectionne une flèche lui permettant de se déplacer vers le haut.](./img/4-2.png)
![Fenêtre Labyrinthe - la destination n'étant pas accessible, la position du joueur reste inchangée.](./img/4-3.png)
![Fenêtre Labyrinthe - à une case d'arriver à la sortie du labyrinthe, l'utilisateur fait la pas concluant son parcours.](./img/4-4.png)
![Fenêtre Labyrinthe - Le labyrinthe terminé, l'utilisateur se voit attribuer une médaille selon sa performance durant ce défi, et a la possibilité d'être rediriger vers la sélection d'étape.](./img/4-5.png)





### Diagrammes UML

#### Version 1
![Version 1 du diagramme rendue sur Moodle](./img/UML_V1.png)
#### Version 2
![Version 2 du diagramme révisée avant entretien avec la professeure](./img/UML_V2.png)

#### Version 3
![Version 3 du diagramme prenant en compte les recommandations de notre professeure](./img/UML_V3.png)

##### Commentaire UML
Lors de la présentation de notre version 2, notre UML souffrait de deux problèmes principaux : 
* La méthode de lancement d'une partie en mode progression n'était pas assez précise
dans ses paramètres. Il était difficile de comprendre que le joueur avait le choix entre revenir sur une étape validée (pour
  faire un défi non fait, améliorer un défi réussi, etc.), ou tenter une nouvelle étape. En effet, le choix de l'étape et du défi étaient manquants
* Le labyrinthe étant encapsulé par le joueur, il y avait un lien trop fort entre les deux classes. Une partie libre n'a
pas besoin d'un Joueur, et lors de la sérialisation du joueur, il ne faut absolument pas sérialiser un ou des labyrinthes.

Pour pallier à ces problèmes, nous avons effectué les modifications principales suivantes :
* Séparation complète du Joueur et du Labyrinthe. Ainsi, la sérialisation ne concerne que le Joueur et ses accomplissements de défis, et les Labyrinthes n'ont pas besoin d'un Joueur pour être réalisés.
* Modification de la signature de lancerPartieModeProgression pour y incorporer le choix d'étape et de défi. La validité du choix
sera gérée en interne.

Nous avons aussi apporté d'autres changements finaux :
* Ajout d'une énumération Direction. Nous avons réalisé que permettre à la case du Labyrinthe d'être déplacée
vers une case quelconque posait quelque peu problème : en effet, il était envisageable de "sauter" par-dessus des cases du tableau.
Avec l'ajout d'une Direction, nous pouvons nous assurer que le mouvement est contrôlé (au maximum à une case de distance, évidemment elle-même valide)
* Ajout de méthodes dans Labyrinthe pour mieux expliciter son comportement. Notamment, même si les cases posJoueur et CASE_ARRIVEE permettent de déterminer
si la partie était finie, l'explicitation de ce comportement reste bienvenue, d'où "estTermine()".
* Ventilation de la génération du labyrinthe dans une autre classe. Il paraît plus logique que le Labyrinthe ne se génère pas lui-même (de par la complexité de la création des murs) et que ce soit plutôt le résultat d'une autre classe.
* Nous avons aussi ajouté deux encapsulations allant de main vers Joueur et Labyrinthe. Elles permettent au main de se souvenir du choix actif.
