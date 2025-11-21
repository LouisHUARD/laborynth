package game;

import javafx.scene.Scene;
import javafx.stage.Stage;
import modele.gestionJoueur.Joueur;
import modele.gestionJoueur.ScreenSize;

public class StageManager {
    private static StageManager stageManager;

    private Stage primaryStage;
    private Scene currentScene;
    private Scene formerScene;

    private static ScreenSize screenSize = ScreenSize.HALF_SCREEN;
    public void changeScene(Scene scene){
        this.formerScene=currentScene;
        this.currentScene=scene;
        this.primaryStage.setScene(currentScene);
        if(GameManager.getInstance().getJoueurActif()!=null){
            Joueur j= GameManager.getInstance().getJoueurActif();
            if(!this.screenSize.equals(j.getParametres().getScreenDim())){
                setScreenSize(j.getParametres().getScreenDim());
                primaryStage.setWidth(StageManager.screenSize.getWindowWidth());
                primaryStage.setHeight(StageManager.screenSize.getWindowHeight());
                primaryStage.setResizable(false);
            }
        }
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
    public Scene getFormerScene() {
        return formerScene;
    }

    public Stage getPrimaryStage() {
        return primaryStage;
    }

    public static void setStage(Stage primaryStage) {
        if(stageManager==null){
            stageManager=new StageManager();
        }
        stageManager.primaryStage=primaryStage;
    }
    public void setScreenSize(ScreenSize size){
        this.screenSize=size;
    }
    public static StageManager getInstance() {
        if(stageManager==null){
            throw new IllegalStateException("StageManager non initialise");
        }
        return stageManager;
    }

}
