import javafx.application.Application;
import javafx.stage.Stage;
import modele.generationLabyrinthe.Generators.MazeGeneratorPathFirstWallsLast;
import modele.generationLabyrinthe.LabyrintheType;
import modele.generationLabyrinthe.SimpleMazeFactory;
import modele.gestionPartie.Case;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Labyrinthe;
import modele.gestionPartie.LabyrintheGenerique;
import vue.VueLabyrintheGenerique;
import vue.VueLabyrinthePartielle;
import vue.VueLabyrintheTotale;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        SimpleMazeFactory mazeFactory = new SimpleMazeFactory();
        LabyrintheGenerique lab=  mazeFactory.makeMaze(20,30,new Case(2,2), Difficulty.HARD,new MazeGeneratorPathFirstWallsLast(), LabyrintheType.BASIQUE);
        VueLabyrintheTotale vue = new VueLabyrintheTotale(lab);
        lab.addObserver(vue);

//        GameMaster gameMaster = new GameMaster();
//        StageManager stageManager=StageManager.getInstance(primaryStage);
        primaryStage.setScene(vue.getMazeScene());
        primaryStage.show();
    }
}

