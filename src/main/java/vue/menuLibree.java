package vue;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import modele.gestionJoueur.Joueur;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import modele.gestionJoueur.Progression;
import modele.gestionPartie.Labyrinthe;

public class menuLibree {
         private Scene scene;
        // private StageManager stageManager;

        public menuLibree() {
        VBox conteneur = menuLibreee();
        this.scene = new Scene(conteneur, 400, 400);
    }

    public VBox menuLibreee() {
            VBox contentment = new VBox(0);
            HBox button = new HBox(10);
            HBox label = new HBox(10);
            label.setAlignment(Pos.CENTER);
            Label lab = new Label("Largeur");
            Label lab2 = new Label("Longueur");
            TextField largeur = new TextField();
            TextField longueur = new TextField();
            lab.setGraphic(largeur);
            lab2.setGraphic(longueur);
            lab.setContentDisplay(ContentDisplay.BOTTOM);
            lab2.setContentDisplay(ContentDisplay.BOTTOM);
            Button btnDif = new Button("E");
            Button btnDif2 = new Button("M");
            Button btnDif3 = new Button("H");
            button.getChildren().addAll(btnDif, btnDif2, btnDif3);
            label.getChildren().addAll(lab, lab2);
            contentment.getChildren().addAll(label, button);
            return contentment;
        }

        public Scene getScene() {
        return scene;
        }
}