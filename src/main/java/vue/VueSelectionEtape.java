package vue;

import controleur.SelectionEtapeController;
import game.GameManager;
import game.StageManager;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import modele.gestionJoueur.Joueur;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import vue.style.StyleEffects;

public class VueSelectionEtape implements IVue {
        private Scene scene;
        private SelectionEtapeController controller;

        public VueSelectionEtape(Joueur joueur) {
            VBox conteneur = creerVueMenuSelectionLaby(joueur);
            this.scene = new Scene(conteneur, 400, 400);
            this.controller = new SelectionEtapeController();
            StyleEffects.applyCSS(this,scene,"/style.css");

        }

     public VBox creerVueMenuSelectionLaby(Joueur joueur) {
            controller = new SelectionEtapeController();
            controller.genererEtapesJoueur();

            VBox container = new VBox(15);
            HBox buttons = new HBox(10);

            buttons.getChildren().addAll(controller.genererEtapesJoueur());

            ScrollPane scroll = controller.genererScroll(buttons);

            HBox quitButtonBox=controller.genererBoutonQuitter();

            container.getChildren().addAll(buttons,scroll,quitButtonBox);

            return container;
        }

    public Scene getScene() {
        return scene;
    }
}
