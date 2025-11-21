# Rapport de Développement efficace ( R2.02 ) concernant la SAE 3.02 

## Groupe : J3
Membre du groupe :
- Louis : 26%
- Noah : 24%
- Jérôme : 26%
- Enzo : 24%

## Structure de données utilisé pour les labyrinthes 

- Labyrinthe parfait : Les labyrinthes parfait sont générer comme en TP avec un double tableau de boolean avec deux différences notable. La prémière est que les murs sont représentés avec un tableau de coordonées ligne, colonne. La deuxieme différence est que pour la génération de la derniere ligne et la derniere colonne, on enleve la valeur restante.

- Labyrinthe imparfait : Les labyrinthes aléatoires sont contenue dans un tableau de booleans où true représente un mur et false, une case vide.

Localisation : Les classes relatif aux labyrinthes imparfait sont situé dans le package LabyrintheAleatoire. Celle relatif aux labyrinthe parfait sont situé dans le package LabyrintheParfait.

## Algorithme de génération

- Labyrinthe aléatoire : 

FULL ALEA GENERATEUR
```
Laby vide(haut, larg) :
    Pour chaque ligne, colonne 
    chaque case = coor
    SI case = depart, sortie:
        ignore
    SINON :
        random = float 
        random < pourcent mur dif
    FIN SI, SINON
    laby fin generation
    parcoursProfondeur
    TANT QUE parcoursProfondeur est null :
        laby = vide
        On regenere la 1ere partie
    FIN TANT QUE
```

- Labyrinthe parfait :

Nous avons trois algorithmes différents de génération de labyrinthes parfaits :

1 - Kruskal 

```
pathFusingAlgorithm(hauteur, largeur, difficulte){
    labyrinthe = nouveau labyrinthe parfait vide
    labyrinthe.remplir()

    ds = nouveau ensemble disjoint(hauteur*largeur)

    mursOuverts=0
    listeMurs=getWalls(hauteur,largeur)

    melange(listeMurs)

    indice=0

    tant que murOuverts<(largeur*hauteur)-1:
        murExamine = listeMurs.get(indice)
        incrémenter indice de 1

        case1 = murExamine.case1
        case2 = murExamine.case2

        si ds.parent(case1)!=ds.parent(case2) : 
            labyrinte.enlevermur(case1, case2)
            ds.union(case1,case2)
            incrémenter mursOuverts de 1
        fin si
    fin tant que

    retourne labyrinthe
}

getWalls(hauteur,largeur){
    murs = nouvelle liste PerfectWalls

    pour tout ligne< hauteur :
        pour tout colonne < largeur : 
            si ligne < hauteur-1 :
                murs.ajouter(murHorizontal)
            fin si

            si colonne < largeur-1 :
                murs.ajouter(murVertical)
            fin si
        fin pour tout
    fin pour tout

    retourne murs
}
```

Deux structures de données internes ont été crées pour cette classe : 
- DisjointSetDataStructure : elle représente une structure Union-Find, qui permet une gestion efficace de la fusion des chemins
- PerfectWall : caractérisé par les deux cases qui le composent, le mur est ainsi plus facile à mettre en  liste et à tire aléatoirement

2 - Division récursive

```
buildWithRecursiveDivision(hauteur, largeur, difficulte){
    labyrinthe = nouveau labyrinthe parfait vide

    recursiveDivision(nouvelle chambre (0,0,largeur, hauteur), labyrinthe)

    retourne labyrinthe
}

recursiveDivision(chambre, labyrinthe){
    si chambre.nePeutPlusEtreDivise : 
        arret récursion
    fin si

    chambres = nouveau tableau de chambres

    si chambre.hauteur > chambre.largeur :
        chambres = coupeVerticale(chambre, labyrinthe)
    sinon
    si chambre.hauteur < chambre.largeur :
        chambres = coupeHorizontale(chambre, labyrinthe)
    sinon
        coupeHorizontale ou verticale au hasard
    fin si

    pour toute chambre de chambres :
        recursiveDivision(chambre, labyrinthe)
    fin pour tout
}
```

Une structure de donnée interne a été crée pour cet algorithme :
- La chambre, défini par les coordonnées d'une case supérieure gauche, une largeur et une hauteur. Elle permet de faciliter la lisibilité de méthodes de la récursivité.

3 - Avec parcours en largeur

```
perfectWithDFSAlgorithm(hauteur, largeur, difficulte){
    labyrinthe = nouveau labyrinthe parfait
    labyrinthe.remplir()

    visités = nouveau tableau booleen[hauteur][largeur]

    pileCase = nouvelle pile

    case = caseAleatoireDuLabyrinthe
    pileCase.empiler(case)
    visiter(case)

    tant que pile case non vide :
        case = pilecase.apercu()
        listeVoisins = labyrinthe.getNeighbors(case)

        voisins.enlever(voisinsDejaVisites)

        si voisins non vide : 
            caseVoisine=voisins.get(aleatoire)
            labyrinthe.enleverMur(case,caseVoisine)
            visiter(caseVoisine)
            pileCase.empiler(caseVoisine)
        sinon : 
            pileCase.depiler()
        fin si
    fin tant que

    retourner labyrinthe

}
```

Pas de structure de données particulière, cette algorithme est celui du TP

Pour tout les algorithmes, nous avons géré le placement de la sortie de la manière suivante :

```
parcoursLargeur = nouveauParcoursLargeur(labyrinthe, labyrinthe.entree)
distanceMinimum = difficulte.pourcentageDistance*MAX(hauteur,largeur)
sortie = parcoursLargeur.recupererCaseDistance(distanceMinimum)
si sortie est null :
    Exception pas de chemin minimum
fin si

labyrinthe.mettreSortie(sortie)
```

## Efficacité

FullAlea

| n  | EASY (ms) | MEDIUM (ms) |
| -- | --------- | ----------- |
| 10 | 4.5233    | 6.937101    |
| 15 | 10.544    | 11.8303     |
| 20 | 12.8306   | 15.0472     |
| 25 | 15.744601 | 17.5784     |
| 30 | 20.331699 | 22.895199   |

Le test de la difficulté HARD, correspondant à 50% de murs, n'arrivait pas à produire un bon resultat pour toutes les valeurs. FullAlea est notre algorithme le moins efficace : le nombre de murs à placer étant fixé par un test de probabilité, il est possible d'avoir énormément de murs à placer. La chance pour qu'un chemin persiste est extrémement faible.

PathFirst

| n  | EASY (ms) | MEDIUM (ms) | HARD (ms) |
| -- | --------- | ----------- | --------- |
| 10 | 0.4653    | 0.856299    | 1.421799  |
| 15 | 1.938698  | 2.244198    | 2.682699  |
| 20 | 3.228899  | 4.415098    | 6.067999  |
| 25 | 7.384399  | 9.320899    | 10.081399 |
| 30 | 11.3573   | 12.362      | 13.3424   |
| 35 | 14.2888   | 16.5572     | 19.816799 |
| 40 | 24.922799 | 26.876699   | 29.780899 |
| 45 | 32.513199 | 35.49       | 37.226399 |
| 50 | 41.209999 | 45.878299   | 46.923099 |

L'algorithme PathFirst, bien que toujours aléatoire, est plutot robuste. Il tient bien la difficulté HARD(50% de murs), mais il peut boucler assez rapidement. Dans cet exemple, pour n=35 et difficulty=HARD, il lui a fallu trois essais.

Récursif

| n   | Temps (ms) |
| --- | ---------- |
| 10  | 2.943801   |
| 20  | 7.284502   |
| 30  | 16.826101  |
| 40  | 29.061101  |
| 50  | 43.599001  |
| 60  | 59.697001  |
| 70  | 79.103301  |
| 80  | 108.131    |
| 90  | 141.8718   |
| 100 | 181.9205   |

DFS

| n   | Temps (ms) |
| --- | ---------- |
| 10  | 1.3641     |
| 20  | 5.338      |
| 30  | 13.3426    |
| 40  | 26.4789    |
| 50  | 42.103499  |
| 60  | 58.735599  |
| 70  | 81.853999  |
| 80  | 115.212599 |
| 90  | 159.604799 |
| 100 | 202.022499 |

Kruskal

| n   | Temps (ms) |
| --- | ---------- |
| 10  | 1.6788     |
| 20  | 4.0224     |
| 30  | 8.9347     |
| 40  | 20.282899  |
| 50  | 33.464898  |
| 60  | 51.349098  |
| 70  | 76.762198  |
| 80  | 107.395499 |
| 90  | 142.963799 |
| 100 | 186.219399 |

L'algorithme du TP est DFS. Il est plus rapide que le récursif pour des tailles petites, mais plus n augmente, plus DFS se fait dépasser par ses concurrents. Kruskal est assez proche des valeurs de récursif, bien qu'il le batte au début.

Pour avoir une meilleur compréhension, il faudrait faire plus d'essais et prendre les valeurs moyennes.

## Complément 

* Nous avons essayé d'utiliser un maximum de structures internes pour faciliter le traitement des données.
* Nous avons aussi évalué la pertinence de certains choix, comme les murs en tableaux, face à des créations d'objets parfois coûteux pour peu d'utilité.
* Lorsque nous avions le temps, nous avons ré-évalué des parties de code pour utiliser des structures plus adaptées, comme fillWithWalls dans pathFirstWallsLast
* Enfin, nous avons voulu proposer différents algorithmes de génération pour donner des labyrinthes plus variés au joueur et trouver un équilibre entre temps de chargement et qualité de rendu.

### Bilan 

* Nous avons eu beaucoup de difficultés avec le travail commun : certains membre du groupe code de façon plus efficace que lisible et d'autres le contraire
* Nous n'avons pas eu le temps de mettre certains gardes-fou, comme pour fullAlea ou pathFirst qui ont du mal avec des labyrinthes difficiles trop grands.
* Les vues ont été très difficile à gérer pour ce jalon 2, et comporte donc bon nombre de défauts (efficacité, lisibilité, qualité de code). Si nous le pouvions, nous aimerions refaire entièrement le système.