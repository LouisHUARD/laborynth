import javafx.scene.Scene;
import javafx.stage.Stage;
import modele.gestionPartie.Labyrinthe;
import vue.VueLabyrintheBase;
import vue.menuPrincipal;

import java.util.HashMap;
import java.util.Map;

public class StageManager {
    private static StageManager stageManager;

    private Stage primaryStage;
    private Scene currentScene;
    private Scene formerScene;

    private StageManager(Stage primaryStage) {
        this.primaryStage=primaryStage;
        this.currentScene=new menuPrincipal().getScene();
        this.primaryStage.setScene(this.currentScene);
    }

    public void changeScene(Scene scene){
        this.formerScene=currentScene;
        this.currentScene=scene;
        this.primaryStage.setScene(currentScene);
    }


    public Scene createSceneForLabyrinthe(Labyrinthe labyrinthe) {
        return new VueLabyrintheBase(labyrinthe).getMazeScene();
    }

    public Scene getCurrentScene() {
        return currentScene;
    }
    public Stage getPrimaryStage() {
        return primaryStage;
    }

    public static StageManager getInstance(Stage primaryStage) {
        if(stageManager==null){
            stageManager=new StageManager(primaryStage);
        }
        return stageManager;
    }

}
