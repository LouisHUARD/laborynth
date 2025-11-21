package vue.maze;

import controleur.maze.MazeMaker.MazeMakerEditorController;
import javafx.scene.Scene;
import modele.gestionPartie.Labyrinthes.SuperMazeMaker;


public abstract class VueMazeEditor {
    protected Scene scene;
    protected SuperMazeMaker modele;
    protected MazeMakerEditorController controller;

    public abstract Scene getScene();
}

