package vue;

import javafx.scene.Scene;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.util.converter.IntegerStringConverter;
import modele.gestionPartie.Difficulty;
import vue.style.StyleEffects;

import java.util.ArrayList;
import java.util.List;

import controleur.OptionController;

public class VueOptions implements IVue{
    private Scene scene;
    private OptionController controller;

    public VueOptions() {
        this.controller= new OptionController();
        VBox conteneur = creerVueMenuOptions();
        this.scene = new Scene(conteneur, 500, 500);
        //StyleEffects.applyCSS(this,scene,"/style.css");
    }

    public VBox creerVueMenuOptions() {
        VBox container = new VBox();
        Label options = new Label("OPTIONS");
        VBox vboxPrinci = new VBox();
        HBox hBoxImparfait = new HBox();
        Label labelImparfait = new Label("Choix de l'algorithme du Labyrinthe Imparfait : ");
        ChoiceBox<String> choiceImparfait = new ChoiceBox<String>();
        HBox hBoxParfait = new HBox(); 
        Label labelParfait = new Label("Choix de l'algorithme du Labyrinthe Parfait : ");
        ChoiceBox<String> choiceParfait = new ChoiceBox<String>();
        Button btnQuitter = new Button("Quitter sans sauvegarder");
        Button btnSauvegarder = new Button("Sauvegarder les options");
        btnQuitter.setOnAction(e -> controller.activateQuitButton());
        btnSauvegarder.setOnAction(e -> {
            controller.setParfaitChoice(choiceParfait.getValue());
            controller.setImparfaitChoice(choiceImparfait.getValue());
        });

        choiceImparfait.getItems().addAll("Parcours Largeur", "Parcours Profondeur");
        choiceParfait.getItems().addAll("Algo 1", "Algo 2");
        choiceImparfait.setValue("Parcours Largeur");
        choiceParfait.setValue("Algo 1");
        hBoxImparfait.getChildren().addAll(labelImparfait, choiceImparfait);
        hBoxParfait.getChildren().addAll(labelParfait, choiceParfait);
        vboxPrinci.getChildren().addAll(hBoxImparfait, hBoxParfait);
        container.getChildren().addAll(options, vboxPrinci,btnSauvegarder, btnQuitter);
        return container;
    }


    public Scene getScene() {
        return scene;
    }
}
