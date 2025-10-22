package vue;

import java.util.Objects;

import javafx.scene.Scene;
import modele.gestionJoueur.Joueur;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import modele.gestionJoueur.Progression;


public class menuPrincipal {
    private Scene scene;
    // private StageManager stageManager;
    public menuPrincipal() {
        VBox conteneur = menuPrinci();
        this.scene = new Scene(conteneur, 400, 400);
    }

    public VBox menuPrinci() {
        VBox contentment = new VBox(0);
        Label labo = new Label("Labo-Rynth");
        Image img = new Image(Objects.requireNonNull(getClass().getResource("/Star.jpg")).toExternalForm());
        ImageView imgv = new ImageView(img);
        Button btnLibre = new Button("Lancer Partie : Libre");
        Button btnPro = new Button("Lancer Partie : Progression");
        Label profil = new Label("Aucun profil chargé");
        profil.setGraphic(btnPro);
        profil.setContentDisplay(ContentDisplay.TOP);
        Button btnCharge = new Button("Charger Profil");
        Button btnCreer = new Button("Créer Profil");
        contentment.getChildren().addAll(labo,imgv,btnLibre,btnPro,profil,btnCharge,btnCreer);
        return contentment;
    }

    public Scene getScene() {
        return scene;
    }

}