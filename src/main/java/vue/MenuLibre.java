package vue;

import game.GameManager;
import game.StageManager;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.util.converter.IntegerStringConverter;
import modele.generationLabyrinthe.Generators.MazeGeneratorPathFirstWallsLast;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.LabyrintheGenerique;

import java.util.ArrayList;
import java.util.List;

public class MenuLibre implements IVue {
         private Scene scene;

        private TextField largeur;
        private TextField longueur;

        // private game.StageManager stageManager;

        public MenuLibre() {
        VBox conteneur = creerVueMenuLibre();
        this.scene = new Scene(conteneur, 400, 400);
    }

    public VBox creerVueMenuLibre() {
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

            buttons.getChildren().addAll(this.creerDifficutlyButtons());
            conteneurLabel.getChildren().addAll(labLargeur, labLongueur);

            HBox quitButtonBox=new HBox();
            quitButtonBox.setAlignment(Pos.CENTER);
            Button quitButton=new Button("Quitter");
            quitButton.setOnAction(e->{
                StageManager.getInstance().changeScene(new MenuPrincipal().getScene());
            });
            quitButtonBox.getChildren().add(quitButton);

            container.getChildren().addAll(conteneurLabel, buttons,quitButtonBox);

            return container;
        }

        public List<Button> creerDifficutlyButtons() {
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
                    int width= Integer.parseInt(largeur.getText());
                    int height= Integer.parseInt(longueur.getText());
                    if((width>0 && height>0)&&((width>1)||height>1)){
                            LabyrintheGenerique lab= GameManager.getInstance().lancePartieLibre(width,height,copy,new MazeGeneratorPathFirstWallsLast());
                            StageManager.getInstance().changeScene(new VueLabyrintheTotale(lab).getScene());
                    }else {
                        Alert alert = new Alert(Alert.AlertType.ERROR);
                        alert.setTitle("Erreur de paramètres");
                        alert.setHeaderText("Paramètres impossibles !");
                        alert.setContentText("Veuillez choisir des dimensions positives et avec au moins une supérieure à 1 !");
                        alert.showAndWait();
                }

                });
                buttons.add(button);
            }
            return buttons;
        }

        public Scene getScene() {
        return scene;
        }
}