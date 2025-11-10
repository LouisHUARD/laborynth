package vue;

import controleur.CreationJoueurController;
import game.StageManager;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import modele.gestionJoueur.Joueur;
import modele.gestionJoueur.Progression;

import java.io.File;
import java.util.Arrays;

public class VueCreationJoueur implements IVue {
    private Scene scene;
    private CreationJoueurController controller;

    public VueCreationJoueur() {
        VBox conteneur = creerVueCreationJoueur();
        scene = new Scene(conteneur, 400, 400);
        controller =  new CreationJoueurController();
    }

    private VBox creerVueCreationJoueur() {
        VBox container = new VBox(20);
        VBox dataFields = new VBox(20);
        HBox formButtons = new HBox(20);

        TextField nomJoueur = new TextField();
        nomJoueur.setPromptText("Nom du joueur");

        Button confirm = new Button("Confirmer");
        Button cancel = new Button("Effacer");
        Button exit = new Button("Annuler");

        confirm.setOnAction(e -> controller.createJoueur(nomJoueur));
        cancel.setOnAction(e -> nomJoueur.clear());
        exit.setOnAction(e -> StageManager.getInstance().changeScene(new MenuPrincipal().getScene()));

        dataFields.getChildren().addAll(nomJoueur);
        formButtons.getChildren().addAll(confirm, cancel);
        container.getChildren().addAll(dataFields, formButtons, exit);

        return container;
    }

    public Scene getScene() {
        return scene;
    }

}
