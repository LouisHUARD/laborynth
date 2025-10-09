import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        DessinPixel modele = new DessinPixelModele(8,8);
        DessinPixelVue vue = new DessinPixelVue(modele);
        modele.add(vue);
    }
}

