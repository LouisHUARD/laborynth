package vue;

import game.GameController;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import modele.generationLabyrinthe.Generators.MazeGeneratorPathFirstWallsLast;
import modele.gestionPartie.LabyrintheGenerique;

import java.util.Objects;

public class SelectionEtape {
         private Scene scene;
        // private game.StageManager stageManager;

        public SelectionEtape(GameController gameController) {
            HBox conteneur = creerVueSelectionEtape(gameController);
            this.scene = new Scene(conteneur, 400, 400);
    }

    public HBox creerVueSelectionEtape(GameController gameController) {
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

            Button btnDifEasy = new Button("P1");
            btnDifEasy.setOnAction(e -> {
               gameController.game().setDefi(1);
               LabyrintheGenerique lab=gameController.game().lancerLabyrintheProgression(gameController.game().getEtape(),gameController.game().getDefi(),new MazeGeneratorPathFirstWallsLast());
               if(gameController.game().getEtape()<3){
                   gameController.view().changeScene(new VueLabyrintheTotale(lab,gameController).getMazeScene());
               }else{
                   gameController.view().changeScene(new VueLabyrintheTotale(lab,gameController).getMazeScene());
               }
            });

            Button btnDifMedium = new Button("P1");
            btnDifMedium.setOnAction(e -> {
                gameController.game().setDefi(2);
                LabyrintheGenerique lab=gameController.game().lancerLabyrintheProgression(gameController.game().getEtape(),gameController.game().getDefi(),new MazeGeneratorPathFirstWallsLast());
                if(gameController.game().getEtape()<3){
                    gameController.view().changeScene(new VueLabyrintheTotale(lab,gameController).getMazeScene());
                }else{
                    gameController.view().changeScene(new VueLabyrintheTotale(lab,gameController).getMazeScene());
                }
            });
            Button btnDifHard = new Button("P1");
            btnDifHard.setOnAction(e -> {
                gameController.game().setDefi(3);
                LabyrintheGenerique lab=gameController.game().lancerLabyrintheProgression(gameController.game().getEtape(),gameController.game().getDefi(),new MazeGeneratorPathFirstWallsLast());
                if(gameController.game().getEtape()<3){
                    gameController.view().changeScene(new VueLabyrintheTotale(lab,gameController).getMazeScene());
                }else{
                    gameController.view().changeScene(new VueLabyrintheTotale(lab,gameController).getMazeScene());
                }
            });


            ImageView imgstar = new ImageView();
            ImageView imgstar2 = new ImageView();
            ImageView imgstar3 = new ImageView();
            imgstar.setImage(img);
            imgstar2.setImage(img);
            imgstar3.setImage(img);
            easy.getChildren().addAll(labEasy, imgstar, btnDifEasy);
            medium.getChildren().addAll(labMedium, imgstar2, btnDifMedium);
            hard.getChildren().addAll(labHard,imgstar3, btnDifHard);
            container.getChildren().addAll(easy, medium, hard);
            return container;
        }

        public Scene getScene() {
        return scene;
        }
}