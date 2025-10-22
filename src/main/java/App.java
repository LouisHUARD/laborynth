import javafx.application.Application;
import javafx.stage.Stage;
import modele.generationLabyrinthe.LabyrintheType;
import modele.generationLabyrinthe.MazeFactory;
import modele.generationLabyrinthe.SimpleMazeFactory;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Labyrinthe;
import modele.gestionPartie.LabyrintheGenerique;
import vue.VueLabyrintheBase;
import modele.generationLabyrinthe.MazeGeneratorPathFirstWallsLast;
import vue.menuLibree;
import vue.menuSelectionEtape;
import vue.selectionEtape;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
//        SimpleMazeFactory mazeFactory = new SimpleMazeFactory();
//        Labyrinthe lab= (Labyrinthe) mazeFactory.makeMaze(10,10,Difficulty.MEDIUM,new MazeGeneratorPathFirstWallsLast(), LabyrintheType.BASIQUE);
//        MazeGeneratorPathFirstWallsLast mg=new MazeGeneratorPathFirstWallsLast();
//        mg.fillMazeStructure(lab);
//        VueLabyrintheBase vue = new VueLabyrintheBase(lab);
//        lab.addObserver(vue);

        GameMaster gameMaster = new GameMaster();
        StageManager stageManager=StageManager.getInstance(primaryStage);

        primaryStage.show();
    }
}

