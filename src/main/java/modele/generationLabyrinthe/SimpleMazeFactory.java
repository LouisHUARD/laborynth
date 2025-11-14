package modele.generationLabyrinthe;

import modele.generationLabyrinthe.Generators.MazeGenerator;
import modele.gestionPartie.*;

public class SimpleMazeFactory extends MazeFactory{
    @Override
    public LabyrintheGenerique makeMaze(int height, int width, Difficulty difficulty, MazeGenerator generator, LabyrintheType type) {

        switch (type) {
            case IMPARFAIT:
                LabyrintheImparfait lab=new LabyrintheImparfait(height,width,difficulty);
                generator.fillMazeStructure(lab);
                return lab;
            case PARFAIT:
                LabyrintheParfait labParf=new LabyrintheParfait(height,width,difficulty);
                generator.fillMazeStructure(lab);
                return labParf;
            default:
                return new LabyrintheNull();
        }

    }

    @Override
    public LabyrintheGenerique makeMaze(int height, int width, Case depart, Difficulty difficulty, MazeGenerator generator, LabyrintheType type) {
        switch (type) {
            case IMPARFAIT:
                LabyrintheImparfait lab=new LabyrintheImparfait(height,width,depart,difficulty);
                generator.fillMazeStructure(lab);
                return lab;
            default:
                return new LabyrintheNull();
        }
    }
}
