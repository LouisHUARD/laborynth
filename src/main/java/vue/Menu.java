package vue;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import modele.gestionJoueur.Joueur;
import modele.gestionPartie.Labyrinthe;

public class Menu {
    private Scene scene;
    private ListView<Joueur> lists;
    // private StageManager stageManager;

    public Menu() {
        VBox conteneur = vueMenu();
        this.scene = new Scene(conteneur, 400, 400);
    }
    public VBox vueMenu() {
        VBox contentment = new VBox(20);
        HBox name = new HBox(10);
        HBox list = new HBox(10);
        Label label = new Label("NOM");
        name.setAlignment(Pos.CENTER_LEFT);
        lists = new ListView<>();
        contentment.getChildren().addAll(name, list);
        name.getChildren().add(label);
        list.getChildren().add(lists);
        return contentment;
    }

    public Scene getScene() {
        return scene;
    }
}
