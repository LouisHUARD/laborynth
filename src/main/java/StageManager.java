//import javafx.scene.Scene;
//import javafx.stage.Stage;
//import modele.gestionPartie.Labyrinthe;
//import vue.SceneType;
//import vue.VueLabyrintheBase;
//
//import java.util.HashMap;
//import java.util.Map;
//
//public class StageManager {
//    private static StageManager stageManager;
//
//    private Stage primaryStage;
//    private Scene currentScene;
//    private Scene formerScene;
//    private Map<SceneType,Scene> scenes=new HashMap<>();
//
//    private StageManager(){
//        this.primaryStage=new Stage();
//        this.currentScene=scenes.get(SceneType.MENU);
//        this.primaryStage.setScene(this.currentScene);
//    }
//
//    public void changeScene(SceneType sceneType){
//        this.formerScene=currentScene;
//        this.currentScene=scenes.get(sceneType);
//        this.primaryStage.setScene(currentScene);
//    }
//
//    public static StageManager getInstance(){
//        if(stageManager==null){
//            stageManager=new StageManager();
//        }
//        return stageManager;
//    }
//
//    public Scene createSceneForLabyrinthe(Labyrinthe labyrinthe) {
//        scenes.put(SceneType.LABYRINTHE,new VueLabyrintheBase(labyrinthe));
//    }
//}
