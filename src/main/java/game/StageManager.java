package game;

import javafx.scene.Scene;
import javafx.stage.Stage;
import modele.gestionPartie.Labyrinthe;
import vue.MenuPrincipal;
import vue.VueLabyrintheTotale;

public class StageManager {
    private static StageManager stageManager;

    private Stage primaryStage;
    private Scene currentScene;
    private Scene formerScene;

    private StageManager(Stage primaryStage) {
        this.primaryStage=primaryStage;
    }

    public void changeScene(Scene scene){
        this.formerScene=currentScene;
        this.currentScene=scene;
        this.primaryStage.setScene(currentScene);
    }
    public void goBack(){
        if(this.formerScene!=null){
            this.changeScene(this.formerScene);
        }else{
            this.primaryStage.close();
        }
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
    public static StageManager getInstance() {
        if(stageManager==null){
            throw new IllegalStateException("StageManager non initialise");
        }
        return stageManager;
    }

}
