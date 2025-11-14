package modele.generationLabyrinthe;

import modele.generationLabyrinthe.Generators.MazeGenerator;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;

public abstract class MazeFactory {
    public abstract LabyrintheGenerique makeMaze(int height, int width, Difficulty difficulty, MazeGenerator generator);
}
