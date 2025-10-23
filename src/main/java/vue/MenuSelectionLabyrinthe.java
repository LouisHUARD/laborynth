package vue;

import game.GameController;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import modele.gestionJoueur.Joueur;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;

public class MenuSelectionLabyrinthe {
         private Scene scene;
        // private game.StageManager stageManager;

        public MenuSelectionLabyrinthe(Joueur joueur, GameController gameController) {
            VBox conteneur = creerVueMenuSelectionLaby(joueur,gameController);
            this.scene = new Scene(conteneur, 400, 400);
     }

        public VBox creerVueMenuSelectionLaby(Joueur joueur, GameController gameController) {
            VBox container = new VBox(15);
            HBox buttons = new HBox(10);
            for ( int i = 0; i < joueur.dispoEtape(); i++){
                Button btnEtape = new Button("Etape " + (i+1));

                int etape=i; //nécessaire car lambda
                btnEtape.setOnAction(e -> {
                    gameController.view().changeScene(new SelectionEtape(gameController).getScene());
                    gameController.game().setEtape(etape);
                });

                buttons.getChildren().add(btnEtape);
            }
            ScrollPane scroll = new ScrollPane();
            scroll.setContent(buttons);
            buttons.setSpacing(10);
            buttons.setAlignment(Pos.CENTER);
            container.getChildren().add(scroll);
            return container;
        }

    public Scene getScene() {
        return scene;
    }
}
