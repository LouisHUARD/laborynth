package vue.vues_menu;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.util.converter.IntegerStringConverter;
import modele.gestionPartie.Difficulty;
import vue.IVue;
import vue.style.StyleEffects;

import java.util.ArrayList;
import java.util.List;
import controleur.menu.FreeModeController;

public class VueMenuLibre implements IVue {

    private Scene scene;
    private TextField largeur;
    private TextField longueur;

    private FreeModeController controlleur;

    public VueMenuLibre() {
        this.controlleur = new FreeModeController();
        VBox conteneur = creerVueMenuLibre();
        this.scene = new Scene(conteneur, 400, 400);
        StyleEffects.applyCSS(this, scene, "/style.css");
    }

    public VBox creerVueMenuLibre() {

        VBox container = new VBox(20);
        container.setAlignment(Pos.CENTER);

        largeur = new TextField();
        largeur.setTextFormatter(new TextFormatter<>(new IntegerStringConverter()));

        longueur = new TextField();
        longueur.setTextFormatter(new TextFormatter<>(new IntegerStringConverter()));


        VBox blocLargeur = new VBox(5);
        blocLargeur.setAlignment(Pos.CENTER);
        blocLargeur.getChildren().addAll(new Label("Largeur"), largeur);


        VBox blocLongueur = new VBox(5);
        blocLongueur.setAlignment(Pos.CENTER);
        blocLongueur.getChildren().addAll(new Label("Longueur"), longueur);


        HBox conteneurLabel = new HBox(20);
        conteneurLabel.setAlignment(Pos.CENTER);
        conteneurLabel.getChildren().addAll(blocLargeur, blocLongueur);


        HBox difficultyBox = new HBox(10);
        difficultyBox.setAlignment(Pos.CENTER);

        List<Button> diffButtons = creerDifficultyButtons();

        // Rendre les boutons responsive
        for (Button b : diffButtons) {
            b.setMaxWidth(Double.MAX_VALUE);
            HBox.setHgrow(b, Priority.ALWAYS);
        }

        difficultyBox.getChildren().addAll(diffButtons);


        Button quitButton = new Button("Quitter");
        quitButton.setOnAction(e -> controlleur.activateQuitButton());

        HBox quitBox = new HBox(quitButton);
        quitBox.setAlignment(Pos.CENTER);


        container.getChildren().addAll(conteneurLabel, difficultyBox, quitBox);

        return container;
    }

    public List<Button> creerDifficultyButtons() {
        List<Button> buttons = new ArrayList<>();

        for (String diff : new String[]{"Easy", "Medium", "Hard"}) {
            Button b = new Button(diff);

            Difficulty d = switch (diff) {
                case "Easy" -> Difficulty.EASY;
                case "Medium" -> Difficulty.MEDIUM;
                case "Hard" -> Difficulty.HARD;
                default -> null;
            };

            Difficulty finalDiff = d;
            b.setOnAction(e -> controlleur.activateDiffButton(finalDiff, longueur, largeur));

            buttons.add(b);
        }

        return buttons;
    }

    public Scene getScene() {
        return scene;
    }
}
