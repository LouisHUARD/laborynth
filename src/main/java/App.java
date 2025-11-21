import game.StageManager;
import javafx.application.Application;
import javafx.stage.Stage;
import modele.generationLabyrinthe.Generators.PerfectGenerators.RecursiveDivision;
import modele.gestionJoueur.Joueur;
import vue.vues_menu.VueMenuPrincipal;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {

        StageManager.setStage(primaryStage);

        Joueur j=new Joueur("test");
        j.save();

        StageManager.getInstance().changeScene(new VueMenuPrincipal().getScene());

        primaryStage.show();

    }
}

