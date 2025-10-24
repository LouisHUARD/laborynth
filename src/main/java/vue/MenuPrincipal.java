package vue;

import game.GameManager;
import game.StageManager;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.layout.*;


import javafx.animation.*;
import javafx.util.Duration;

import java.util.Objects;


public class MenuPrincipal {
    public Scene getScene;
    private Scene scene;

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
        btnLibre.setOnAction(e -> {
            StageManager.getInstance().changeScene(new MenuLibre().getScene());
        });

        Button btnProgression = new Button("Lancer Partie : Progression");
        btnProgression.setOnAction(e -> {
            StageManager.getInstance().changeScene(new VueSelectionEtape(GameManager.getInstance().getJoueurActif()).getScene());
        });

        Label labelProfil = new Label();


        if(GameManager.getInstance().getJoueurActif()==null){
            btnProgression.setDisable(true);
            labelProfil.setText("Aucun profil chargé");
        }else {
            labelProfil.setText("Profil chargé : "+GameManager.getInstance().getJoueurActif().getName());
        }


        labelProfil.setGraphic(btnProgression);
        labelProfil.setContentDisplay(ContentDisplay.TOP);

        Button btnCharge = new Button("Charger Profil");
        btnCharge.setOnAction(e -> {
            StageManager.getInstance().changeScene(new VueMenuChargerProfil().getScene());
        });
        Button btnCreer = new Button("Créer Profil");
        btnCreer.setOnAction(e -> {
            StageManager.getInstance().changeScene(new VueCreationJoueur().getScene());
        });

        container.setAlignment(Pos.CENTER);
        container.getChildren().addAll(titre,btnLibre,btnProgression,labelProfil,btnCharge,btnCreer);

//        rendreBoutonNerveux(btnLibre);
//        rendreBoutonNerveux(btnProgression);
//        rendreBoutonNerveux(btnCharge);
//        rendreBoutonNerveux(btnCreer);

        HBox quitButtonBox=new HBox();
        quitButtonBox.setAlignment(Pos.CENTER);
        Button quitButton=new Button("Quitter");
        quitButton.setOnAction(e->{
            StageManager.getInstance().getPrimaryStage().close();
        });
        quitButtonBox.getChildren().add(quitButton);
        container.getChildren().add(quitButtonBox);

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