package vue;

import game.GameController;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.util.converter.IntegerStringConverter;
import modele.generationLabyrinthe.Generators.MazeGeneratorPathFirstWallsLast;
import modele.generationLabyrinthe.LabyrintheType;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.LabyrintheGenerique;
import org.apache.commons.lang3.builder.Diff;

import java.util.ArrayList;
import java.util.List;

public class MenuLibre {
         private Scene scene;

        private TextField largeur;
        private TextField longueur;

        // private game.StageManager stageManager;

        public MenuLibre(GameController gameController) {
        VBox conteneur = creerVueMenuLibre(gameController);
        this.scene = new Scene(conteneur, 400, 400);
    }

    public VBox creerVueMenuLibre( GameController gameController) {
            VBox container = new VBox(20);
            HBox buttons = new HBox(10);
            HBox conteneurLabel = new HBox(10);
            conteneurLabel.setAlignment(Pos.CENTER);
            Label labLargeur = new Label("Largeur");
            Label labLongueur = new Label("Longueur");
            TextField largeur = new TextField();
            largeur.setTextFormatter(new TextFormatter<>(new IntegerStringConverter()));
            this.largeur=largeur;
            TextField longueur = new TextField();
            longueur.setTextFormatter(new TextFormatter<>(new IntegerStringConverter()));
            this.longueur=longueur;
            labLargeur.setGraphic(largeur);
            labLongueur.setGraphic(longueur);
            labLargeur.setContentDisplay(ContentDisplay.BOTTOM);
            labLongueur.setContentDisplay(ContentDisplay.BOTTOM);

            buttons.getChildren().addAll(this.creerDifficutlyButtons(gameController));
            conteneurLabel.getChildren().addAll(labLargeur, labLongueur);
            container.getChildren().addAll(conteneurLabel, buttons);
            return container;
        }

        public List<Button> creerDifficutlyButtons(GameController gameController) {
            List<Button> buttons = new ArrayList<>();
            Difficulty d;
            for(String diff: new String[]{"Easy","Medium","Hard"}){
                Button button=new Button(diff);
                switch(diff){
                    case "Easy":
                        d=Difficulty.EASY;
                        break;
                    case "Medium":
                        d=Difficulty.MEDIUM;
                        break;
                    case "Hard":
                        d=Difficulty.HARD;
                        break;
                    default:
                        d=null;
                        break;
                }
                Difficulty copy=d;
                button.setOnAction((e)->{
                    LabyrintheGenerique lab=gameController.game().lancePartieLibre(Integer.valueOf(largeur.getText()),Integer.valueOf(longueur.getText()),copy,new MazeGeneratorPathFirstWallsLast());
                    gameController.view().changeScene(new VueLabyrintheTotale(lab,gameController).getMazeScene());
                });
                buttons.add(button);
            }
            return buttons;
        }

        public Scene getScene() {
        return scene;
        }
}