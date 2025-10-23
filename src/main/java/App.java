import javafx.application.Application;
import javafx.stage.Stage;
import modele.generationLabyrinthe.LabyrintheType;
import modele.generationLabyrinthe.SimpleMazeFactory;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.LabyrintheGenerique;
import modele.generationLabyrinthe.Generators.*;
import vue.VueLabyrintheBase;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        SimpleMazeFactory mazeFactory = new SimpleMazeFactory();
        LabyrintheGenerique lab=  mazeFactory.makeMaze(30,30, Difficulty.MEDIUM,new FullAleaGenerator(), LabyrintheType.BASIQUE);

        VueLabyrintheBase vue = new VueLabyrintheBase(lab);
        lab.addObserver(vue);

        //GameMaster gameMaster = new GameMaster();
        //StageManager stageManager=StageManager.getInstance(primaryStage);
        primaryStage.setScene(vue.getMazeScene());
        primaryStage.show();
    }
}

