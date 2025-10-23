import javafx.application.Application;
import javafx.stage.Stage;
import modele.generationLabyrinthe.LabyrintheType;
import modele.generationLabyrinthe.MazeGeneratorPathFirstWallsLast;
import modele.generationLabyrinthe.SimpleMazeFactory;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Labyrinthe;
import vue.VueLabyrintheGenerique;
import vue.VueLabyrinthePartielle;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        SimpleMazeFactory mazeFactory = new SimpleMazeFactory();
        Labyrinthe lab= (Labyrinthe) mazeFactory.makeMaze(20,20, Difficulty.MEDIUM,new MazeGeneratorPathFirstWallsLast(), LabyrintheType.BASIQUE);
        MazeGeneratorPathFirstWallsLast mg=new MazeGeneratorPathFirstWallsLast();
        mg.fillMazeStructure(lab);
        VueLabyrintheGenerique vue = new VueLabyrinthePartielle(lab);
        lab.addObserver(vue);

//        GameMaster gameMaster = new GameMaster();
//        StageManager stageManager=StageManager.getInstance(primaryStage);
        primaryStage.setScene(vue.getMazeScene());
        primaryStage.show();
    }
}

