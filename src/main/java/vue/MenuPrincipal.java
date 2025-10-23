package vue;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.layout.*;


public class MenuPrincipal {
    private Scene scene;
    // private StageManager stageManager;
    public MenuPrincipal() {
        VBox conteneur = creerVueMenuPrinci();
        this.scene = new Scene(conteneur, 400, 400);
    }

    public VBox creerVueMenuPrinci() {
        VBox container = new VBox(10);
        Label titre = new Label("Labo-Rynth");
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
        return container;
    }

    public Scene getScene() {
        return scene;
    }

}