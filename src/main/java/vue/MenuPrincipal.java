package vue;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.layout.*;


import javafx.animation.*;
import javafx.scene.effect.Glow;
import javafx.util.Duration;

import java.util.Objects;


public class MenuPrincipal {
    private Scene scene;
    // private StageManager stageManager;
    public MenuPrincipal() {
        VBox conteneur = creerVueMenuPrinci();
        this.scene = new Scene(conteneur, 400, 400);
        scene.getStylesheets().add(
                Objects.requireNonNull(getClass().getResource("/style.css")).toExternalForm()
        );


    }

    public VBox creerVueMenuPrinci() {
        VBox container = new VBox(10);
        Label titre = new Label("Labo-Rynth");
        titre.getStyleClass().add("titre");

//        Image img = new Image(Objects.requireNonNull(getClass().getResource("/Star.jpg")).toExternalForm());
//        ImageView imgv = new ImageView(img);

        Button btnLibre = new Button("Lancer Partie : Libre");
        Button btnProgression = new Button("Lancer Partie : Progression");


        Label labelProfil = new Label("Aucun profil chargé");
        labelProfil.setGraphic(btnProgression);
        labelProfil.setContentDisplay(ContentDisplay.TOP);

        Button btnCharge = new Button("Charger Profil");
        Button btnCreer = new Button("Créer Profil");

        container.setAlignment(Pos.CENTER);
        container.getChildren().addAll(titre,btnLibre,btnProgression,labelProfil,btnCharge,btnCreer);

        rendreBoutonNerveux(btnLibre);
        rendreBoutonNerveux(btnProgression);
        rendreBoutonNerveux(btnCharge);
        rendreBoutonNerveux(btnCreer);


        return container;
    }

    private void rendreBoutonNerveux(Button bouton) {
        bouton.setOnMouseEntered(e -> {
            TranslateTransition t = new TranslateTransition(Duration.millis(40), bouton);
            t.setByX(5);
            t.setAutoReverse(true);
            t.setCycleCount(6);
            t.play();
        });
    }


    public Scene getScene() {
        return scene;
    }

}