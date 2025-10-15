import javafx.application.Application;
import javafx.stage.Stage;
import modele.gestionPartie.Labyrinthe;
import vue.VueLabyrinthe;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        //VueLabyrinthe vue = new VueLabyrinthe(new Labyrinthe());
        //primaryStage.setScene(vue);
        primaryStage.show();
    }
}

