package vue;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.*;
import modele.gestionJoueur.Joueur;


public class VueMenuChargerProfil {
    private Scene scene;
    private ListView<Joueur> listJoueur;
    // private StageManager stageManager;

    public VueMenuChargerProfil() {
        VBox conteneur = creerVueMenuProfil();
        this.scene = new Scene(conteneur, 400, 400);
    }

    public VBox creerVueMenuProfil() {
        VBox container = new VBox(20);
        HBox name = new HBox(10);
        HBox boxListJoueur = new HBox(10);
        Label label = new Label("NOM");
        name.setAlignment(Pos.CENTER_LEFT);
        listJoueur = new ListView<>();
        container.getChildren().addAll(name, boxListJoueur);
        name.getChildren().add(label);
        boxListJoueur.getChildren().add(listJoueur);
        return container;
    }

    public Scene getScene() {
        return scene;
    }
}
