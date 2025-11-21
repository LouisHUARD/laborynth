package modele.generationLabyrinthe;

import modele.generationLabyrinthe.Generators.MazeGenerator;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;

/**
 * Classe abstraite de factory à instances de LabyrintheGenerique.
 * Les sous classes à celle-ci doivent implémenter la logique de génération d'un labyrinthe via la présence de la méthode makeMaze
 * {@code makeMaze} méthode.
 */
public abstract class MazeFactory {
    public abstract LabyrintheGenerique makeMaze(int height, int width, Difficulty difficulty, MazeGenerator generator);
}
