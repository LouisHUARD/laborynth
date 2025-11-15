//package vue;
//
//import javafx.scene.Scene;
//import javafx.geometry.Pos;
//import javafx.scene.Scene;
//import javafx.scene.control.*;
//import javafx.scene.layout.*;
//import javafx.util.converter.IntegerStringConverter;
//import modele.gestionPartie.Difficulty;
//import vue.style.StyleEffects;
//
//import java.util.ArrayList;
//import java.util.List;
//
//
//public class VueOptions implements IVue{
//    private Scene scene;
//    private OptionController controller;
//
//    public VueOptions() {
//        VBox conteneur = creerVueMenuOptions();
//        this.scene = new Scene(conteneur, 500, 500);
//        this.controller= new OptionController();
//        //StyleEffects.applyCSS(this,scene,"/style.css");
//    }
//
//    public VBox creerVueMenuOptions() {
//        VBox container = new VBox();
//        Label options = new Label("OPTIONS");
//        VBox vboxPrinci = new VBox();
//        HBox hBoxImparfait = new HBox();
//        Label labelImparfait = new Label("Choix de l'algorithme du Labyrinthe Imparfait : ");
//        ChoiceBox<String> choiceImparfait = new ChoiceBox<String>();
//        HBox hBoxParfait = new HBox();
//        Label labelParfait = new Label("Choix de l'algorithme du Labyrinthe Parfait : ");
//        ChoiceBox<String> choiceParfait = new ChoiceBox<String>();
//        Button btnQuitter = new Button("Quitter");
//
//        choiceImparfait.getItems().addAll("Parcours Largeur", "Parcours Profondeur");
//        choiceParfait.getItems().addAll("Algo 1", "Algo 2");
//        hBoxImparfait.getChildren().addAll(labelImparfait, choiceImparfait);
//        hBoxParfait.getChildren().addAll(labelParfait, choiceParfait);
//        vboxPrinci.getChildren().addAll(hBoxImparfait, hBoxParfait);
//        container.getChildren().addAll(options, vboxPrinci, btnQuitter);
//        return container;
//    }
//
//
//    public Scene getScene() {
//        return scene;
//    }
//}
