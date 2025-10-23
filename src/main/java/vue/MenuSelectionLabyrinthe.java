package vue;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import modele.gestionJoueur.Joueur;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;

public class MenuSelectionLabyrinthe {
         private Scene scene;
        // private StageManager stageManager;

        public MenuSelectionLabyrinthe(Joueur joueur) {
            VBox conteneur = creerVueMenuSelectionLaby(joueur);
            this.scene = new Scene(conteneur, 400, 400);
     }

        public VBox creerVueMenuSelectionLaby(Joueur joueur) {
            VBox container = new VBox(15);
            HBox buttons = new HBox(10);
            for ( int i = 0; i < joueur.dispoEtape(); i++){
                Button btnEtape = new Button("Etape " + (i+1));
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
