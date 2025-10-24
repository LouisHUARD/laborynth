package vue;

import game.GameManager;
import game.StageManager;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import modele.gestionJoueur.Joueur;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;

public class VueSelectionEtape {
         private Scene scene;


        public VueSelectionEtape(Joueur joueur) {
            VBox conteneur = creerVueMenuSelectionLaby(joueur);
            this.scene = new Scene(conteneur, 400, 400);
     }

        public VBox creerVueMenuSelectionLaby(Joueur joueur) {
            VBox container = new VBox(15);
            HBox buttons = new HBox(10);
            System.out.println(joueur.dispoEtape()+" haha");
            for ( int i = 0; i < joueur.dispoEtape(); i++){
                Button btnEtape = new Button("Etape " + (i+1));

                int etape=i; //nécessaire car lambda
                btnEtape.setOnAction(e -> {
                    GameManager.getInstance().setEtape(etape);
                    StageManager.getInstance().changeScene(new VueSelectionDefi().getScene());
                });

                buttons.getChildren().add(btnEtape);
            }
            Button futureEtape=new Button("Etape "+(joueur.dispoEtape()+1));
            futureEtape.setDisable(true);
            buttons.getChildren().add(futureEtape);
            ScrollPane scroll = new ScrollPane();
            scroll.setContent(buttons);
            buttons.setSpacing(10);
            buttons.setAlignment(Pos.CENTER);

            HBox quitButtonBox=new HBox();
            quitButtonBox.setAlignment(Pos.CENTER_RIGHT);
            Button quitButton=new Button("Quitter");
            quitButton.setOnAction(e->{
                StageManager.getInstance().changeScene(new MenuPrincipal().getScene());
            });
            quitButtonBox.getChildren().add(quitButton);

            container.getChildren().addAll(scroll,quitButtonBox);

            return container;
        }

    public Scene getScene() {
        return scene;
    }
}
