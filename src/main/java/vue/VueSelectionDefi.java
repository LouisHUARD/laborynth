package vue;

import controleur.SelectionDefiController;
import game.GameManager;
import game.StageManager;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import modele.generationLabyrinthe.Generators.FullAleaGenerator;
import modele.generationLabyrinthe.Generators.MazeGenerator;
import modele.generationLabyrinthe.Generators.MazeGeneratorPathFirstWallsLast;
import modele.gestionJoueur.Medal;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.LabyrintheGenerique;
import vue.style.StyleEffects;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import controleur.SelectChallController;
public class VueSelectionDefi implements IVue{
        private Scene scene;
        private SelectChallController controller;


public class VueSelectionDefi implements IVue {
         private Scene scene;
        // private game.StageManager stageManager;
        private SelectChallController controlleur;

        public VueSelectionDefi() {
            VBox conteneur = creerVueSelectionDefi();
            this.scene = new Scene(conteneur, 400, 400);
            StyleEffects.applyCSS(this,scene,"/style.css");
            controlleur = new SelectChallController();
        }

    }

        public VBox creerVueSelectionDefi() {
        	Image img = new Image(Objects.requireNonNull(getClass().getResource("/Star.jpg")).toExternalForm());
            HBox container = new HBox(0);
            VBox easy = new VBox(10);
            VBox medium = new VBox(10); 
            VBox hard = new VBox(10);
            easy.setAlignment(Pos.CENTER);
            medium.setAlignment(Pos.CENTER);
            hard.setAlignment(Pos.CENTER);
            Label labEasy = new Label("Facile");
            Label labMedium = new Label("Moyen");
            Label labHard= new Label("Difficile");

            List<Button> buttons=this.controlleur.makeDiffButtons();

            List<Label> labels=controlleur.genererLabels();

//            ImageView imgstar = new ImageView();
//            ImageView imgstar2 = new ImageView();
//            ImageView imgstar3 = new ImageView();
//            imgstar.setImage(img);
//            imgstar2.setImage(img);
//            imgstar3.setImage(img);

            easy.getChildren().addAll(labEasy,labels.get(0),buttons.get(0));
            medium.getChildren().addAll(labMedium,labels.get(1), buttons.get(1));
            hard.getChildren().addAll(labHard,labels.get(2), buttons.get(2));
            container.getChildren().addAll(easy, medium, hard);

            VBox biggerContainer=new VBox();


            HBox quitButtonBox=controlleur.genererBoutonQuitter();
            biggerContainer.getChildren().addAll(container,quitButtonBox);

            return biggerContainer;
        }

        public Scene getScene() {
        return scene;
        }
}