package modele.generationLabyrinthe;

import modele.generationLabyrinthe.Generators.MazeGenerator;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.LabyrintheGenerique;

public abstract class MazeFactory {

    public abstract LabyrintheGenerique makeMaze(int widht, int height, Difficulty difficulty, MazeGenerator generator, LabyrintheType labyrintheType);
}
