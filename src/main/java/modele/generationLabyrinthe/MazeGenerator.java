package modele.generationLabyrinthe;

import modele.gestionPartie.Labyrinthe;
import modele.gestionPartie.LabyrintheGenerique;

public interface MazeGenerator {
    public void fillMazeStructure(LabyrintheGenerique labyrinthe);
}
