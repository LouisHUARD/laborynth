package modele.generationLabyrinthe;

import modele.generationLabyrinthe.Generators.MazeGenerator;
import modele.gestionPartie.Case;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.LabyrintheImparfait;
import modele.gestionPartie.LabyrintheGenerique;

public class SimpleMazeFactory extends MazeFactory{
    @Override
    public LabyrintheGenerique makeMaze(int height, int width, Difficulty difficulty, MazeGenerator generator, LabyrintheType type) {

        switch (type) {
            case BASIQUE:
                LabyrintheImparfait lab=new LabyrintheImparfait(height,width,difficulty);
                generator.fillMazeStructure(lab);
                return lab;
            default:
                return new LabyrintheNull();
        }

    }

    @Override
    public LabyrintheGenerique makeMaze(int height, int width, Case depart, Difficulty difficulty, MazeGenerator generator, LabyrintheType type) {
        switch (type) {
            case BASIQUE:
                LabyrintheImparfait lab=new LabyrintheImparfait(height,width,depart,difficulty);
                generator.fillMazeStructure(lab);
                return lab;
            default:
                return new LabyrintheNull();
        }
    }
}
