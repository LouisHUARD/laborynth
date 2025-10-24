package modele.generationLabyrinthe;

import modele.generationLabyrinthe.Generators.MazeGenerator;
import modele.gestionPartie.Case;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.LabyrintheGenerique;

public abstract class MazeFactory {

    public abstract LabyrintheGenerique makeMaze(int height, int width, Difficulty difficulty, MazeGenerator generator, LabyrintheType labyrintheType);
    public abstract LabyrintheGenerique makeMaze(int height, int width, Case depart, Difficulty difficulty, MazeGenerator generator, LabyrintheType labyrintheType);

}
