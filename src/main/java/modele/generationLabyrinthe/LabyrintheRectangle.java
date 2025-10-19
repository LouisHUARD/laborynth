package modele.generationLabyrinthe;

import modele.gestionPartie.Difficulty;
import modele.gestionPartie.LabyrintheGenerique;

public interface LabyrintheRectangle extends LabyrintheGenerique {
    public boolean[][] getMaze();

    public void setMaze(boolean[][] maze);
}
