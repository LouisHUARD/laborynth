package modele.generationLabyrinthe;

import modele.generationLabyrinthe.Generators.MazeGenerator;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Labyrinthe;
import modele.gestionPartie.LabyrintheGenerique;

public class SimpleMazeFactory extends MazeFactory{
    @Override
    public LabyrintheGenerique makeMaze(int width, int height, Difficulty difficulty, MazeGenerator generator, LabyrintheType type) {

        switch (type) {
            case BASIQUE:
                Labyrinthe lab=new Labyrinthe(width,height,difficulty);
                generator.fillMazeStructure(lab);
                return lab;
            default:
                return new LabyrintheNull();
        }

    }
}
