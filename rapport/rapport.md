# Jeu de labyrinthes : Labo-rynthe

## Equipe et organisation du travail

### J3 :  
HOAYLERTS Noah

HUARD Louis  
A fait le diagramme de cas d'utilisation et les fiches descriptives "Afficher progression"/"Lancer mode progression"/"Déplacer joueur"   
LECLERCQ Enzo
A fait la fiche descriptive "Charger profil"   
SAUVE Jérôme


## Cas d’utilisation

### Diagramme de cas d'utilisation :

### Fiches descriptives et prototypes :

#### Charger profil 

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


#### Afficher progression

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


#### Lancer mode progression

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
4. Le système génére le labyrinthe en fonction des paramètres correspondants et l'affiche.
Scénario alternatifs :  


#### Déplacer joueur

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

