package vue;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import modele.gestionJoueur.Joueur;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import modele.gestionJoueur.Progression;
import modele.gestionPartie.Labyrinthe;

import java.util.Objects;

public class selectionEtape {
         private Scene scene;
        // private StageManager stageManager;

        public selectionEtape() {
            HBox conteneur = selectionEtapee();
            this.scene = new Scene(conteneur, 400, 400);
    }

    public HBox selectionEtapee() {
            Image img = new Image(Objects.requireNonNull(getClass().getResource("/Star.jpg")).toExternalForm());
            Image img2 = new Image(Objects.requireNonNull(getClass().getResource("/Star.jpg")).toExternalForm());
            Image img3 = new Image(Objects.requireNonNull(getClass().getResource("/Star.jpg")).toExternalForm());
           HBox contentment = new HBox(0);
            VBox easy = new VBox(10);
            VBox medium = new VBox(10); 
            VBox hard = new VBox(10);
            easy.setAlignment(Pos.CENTER);
            medium.setAlignment(Pos.CENTER);
            hard.setAlignment(Pos.CENTER);
            Label lab = new Label("Facile");
            Label lab2 = new Label("Moyen");
            Label lab3 = new Label("Difficile");
            Button btnDif = new Button("P1");
            Button btnDif2 = new Button("P1");
            Button btnDif3 = new Button("P1");
            ImageView imgstar = new ImageView();
            ImageView imgstar2 = new ImageView();
            ImageView imgstar3 = new ImageView();
            imgstar.setImage(img);
            imgstar2.setImage(img2);
            imgstar3.setImage(img3);
            easy.getChildren().addAll(lab, imgstar, btnDif);
            medium.getChildren().addAll(lab2, imgstar2, btnDif2);
            hard.getChildren().addAll(lab3,imgstar3, btnDif3);
            contentment.getChildren().addAll(easy, medium, hard);
            return contentment;
        }

        public Scene getScene() {
        return scene;
        }
}