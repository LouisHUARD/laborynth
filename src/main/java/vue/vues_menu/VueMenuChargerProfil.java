package vue.vues_menu;

import controleur.menu.ChargementJoueursController;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import vue.IVue;
import vue.style.StyleEffects;

public class VueMenuChargerProfil implements IVue {
    private Scene scene;
    private ChargementJoueursController controller;

    public VueMenuChargerProfil() {
        this.controller = new ChargementJoueursController();
        VBox conteneur = creerVueMenuProfil();
        this.scene = new Scene(conteneur, 400, 500);
        StyleEffects.applyCSS(this,scene,"/style.css");


    }

    public VBox creerVueMenuProfil() {
        VBox container = new VBox(20);
        container.setAlignment(Pos.CENTER);
        container.setStyle("-fx-padding: 20;");

        Label titre = new Label("Gestion des profils");
        titre.setFont(new Font("Arial", 22));

        Label label = new Label("Sélectionnez un profil :");

        controller.chargerProfils(); // Charge les profils au lancement


        Button btnRafraichir = new Button("Rafraîchir");
        btnRafraichir.setOnAction(e -> controller.chargerProfils());


        Button btnCharger = new Button("Charger le profil");
        btnCharger.setOnAction(e -> controller.chargerProfilSelectionne());


        Button btnSupprimer = new Button("Supprimer le profil");
        btnSupprimer.setOnAction(e -> controller.supprimerProfilSelectionne());


        Button btnRetour = new Button("Retour");
        btnRetour.setOnAction(e -> controller.activateQuitButton());

        // Organisation des boutons
        VBox boutons = new VBox(10, btnCharger, btnSupprimer, btnRafraichir, btnRetour);
        boutons.setAlignment(Pos.CENTER);

        container.getChildren().addAll(titre, label, controller.getListFichiers(), boutons);
        return container;
    }

    public Scene getScene() {
        return scene;
    }
}
