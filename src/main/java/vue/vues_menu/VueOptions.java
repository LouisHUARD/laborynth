package vue.vues_menu;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import vue.IVue;
import vue.style.StyleEffects;
import controleur.menu.OptionController;

public class VueOptions implements IVue {
    private Scene scene;
    private OptionController controller;

    public VueOptions() {
        this.controller= new OptionController();
        VBox conteneur = creerVueMenuOptions();
        this.scene = new Scene(conteneur, 500, 500);
        StyleEffects.applyCSS(this,scene,"/style.css");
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
            controller.setOptions(choiceImparfait.getValue(), choiceParfait.getValue());
        });

        choiceImparfait.getItems().addAll("Full Alea Generator", "Maze Generator Path First Walls Last");
        choiceParfait.getItems().addAll("Kruskal", "Perfect With DFS", "Recursive Division");
        choiceImparfait.setValue("Full Alea Generator");
        choiceParfait.setValue("Kruskal");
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
