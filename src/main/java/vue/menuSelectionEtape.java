package vue;

import javafx.scene.Scene;
import modele.gestionJoueur.Joueur;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import modele.gestionJoueur.Progression;
import modele.gestionPartie.Labyrinthe;

public class menuSelectionEtape {
         private Scene scene;
        // private StageManager stageManager;

        public menuSelectionEtape(Joueur joueur) {
        VBox conteneur = vueMenuLibre(joueur);
        this.scene = new Scene(conteneur, 400, 400);
     }

        public VBox vueMenuLibre(Joueur joueur) {
             VBox contentment = new VBox(0);
            HBox button = new HBox(10);
            for ( int i = 0; i < joueur.dispoEtape(); i++){
                Button btnEtape = new Button("Etape " + (i+1));
                button.getChildren().add(btnEtape);
            }
            ScrollPane scrol = new ScrollPane();
            scrol.setContent(button);
            
            contentment.getChildren().add(scrol);
            return contentment;
        }

    public Scene getScene() {
        return scene;
    }
}
