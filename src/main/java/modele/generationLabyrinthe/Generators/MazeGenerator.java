package modele.generationLabyrinthe.Generators;

import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;

public interface MazeGenerator {
    public LabyrintheGenerique generateMaze(int height, int width, Difficulty d);
}
