package vue.vues_menu;

import controleur.menu.CreationJoueurController;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import vue.IVue;
import vue.style.StyleEffects;

public class VueCreationJoueur implements IVue {
    private Scene scene;
    private CreationJoueurController controller;

    public VueCreationJoueur() {
        VBox conteneur = creerVueCreationJoueur();
        scene = new Scene(conteneur, 400, 400);
        controller =  new CreationJoueurController();
        StyleEffects.applyCSS(this,scene,"/style.css");
    }

    private VBox creerVueCreationJoueur() {
        VBox container = new VBox(20);
        VBox dataFields = new VBox(20);
        HBox formButtons = new HBox(20);

        Label name = new Label("Nom du Joueur : ");
        TextField nomJoueur = new TextField();
        nomJoueur.setPromptText("Entrer le nom du joueur");

        Button confirm = new Button("Confirmer");
        Button cancel = new Button("Effacer");
        Button exit = new Button("Annuler");

        confirm.setOnAction(e -> controller.createJoueur(nomJoueur));
        cancel.setOnAction(e -> nomJoueur.clear());
        exit.setOnAction(e -> controller.activateQuitButton());

        dataFields.getChildren().addAll(name, nomJoueur);
        formButtons.getChildren().addAll(confirm, cancel);
        container.getChildren().addAll(dataFields, formButtons, exit);

        return container;
    }

    public Scene getScene() {
        return scene;
    }

}
