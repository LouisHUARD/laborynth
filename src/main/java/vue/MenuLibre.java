package vue;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;

public class MenuLibre {
         private Scene scene;
        // private StageManager stageManager;

        public MenuLibre() {
        VBox conteneur = creerVueMenuLibre();
        this.scene = new Scene(conteneur, 400, 400);
    }

    public VBox creerVueMenuLibre() {
            VBox container = new VBox(20);
            HBox buttons = new HBox(10);
            HBox conteneurLabel = new HBox(10);
            conteneurLabel.setAlignment(Pos.CENTER);
            Label labLargeur = new Label("Largeur");
            Label labLongueur = new Label("Longueur");
            TextField largeur = new TextField();
            TextField longueur = new TextField();
            labLargeur.setGraphic(largeur);
            labLongueur.setGraphic(longueur);
            labLargeur.setContentDisplay(ContentDisplay.BOTTOM);
            labLongueur.setContentDisplay(ContentDisplay.BOTTOM);
            Button btnDifE = new Button("E");
            Button btnDifM = new Button("M");
            Button btnDifH = new Button("H");
            buttons.getChildren().addAll(btnDifE, btnDifM, btnDifH);
            conteneurLabel.getChildren().addAll(labLargeur, labLongueur);
            container.getChildren().addAll(conteneurLabel, buttons);
            return container;
        }

        public Scene getScene() {
        return scene;
        }
}