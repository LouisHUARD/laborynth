package modele.generationLabyrinthe;

import modele.generationLabyrinthe.Generators.GenerationException;
import modele.generationLabyrinthe.Generators.MazeGenerator;
import modele.gestionPartie.*;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;
import modele.gestionPartie.Labyrinthes.LabyrintheNull;

public class SimpleMazeFactory extends MazeFactory{
    @Override
    public LabyrintheGenerique makeMaze(int height, int width, Difficulty difficulty, MazeGenerator generator) {
        try {
            return generator.generateMaze(height,width,difficulty);
        }catch (GenerationException e){
            return new LabyrintheNull();
        }
    }
}
