import game.GameManager;
import game.StageManager;
import javafx.application.Application;
import javafx.stage.Stage;
import modele.generationLabyrinthe.Generators.MazeGeneratorPathFirstWallsLast;
import modele.generationLabyrinthe.LabyrintheType;
import modele.generationLabyrinthe.SimpleMazeFactory;
import modele.gestionJoueur.Joueur;
import modele.gestionPartie.Case;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Labyrinthe;
import modele.gestionPartie.LabyrintheGenerique;
import vue.MenuPrincipal;
import vue.VueLabyrintheGenerique;
import vue.VueLabyrinthePartielle;
import vue.VueLabyrintheTotale;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {

        StageManager.setStage(primaryStage);

        Joueur j=new Joueur("toto");
        j.save();

        GameManager.getInstance().loadJoueur("toto");

        StageManager.getInstance().changeScene(new MenuPrincipal().getScene());

        primaryStage.show();

    }
}

