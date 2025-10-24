package vue;

import game.StageManager;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import modele.gestionJoueur.Joueur;
import modele.gestionJoueur.Progression;

import java.io.File;
import java.util.Arrays;

public class VueCreationJoueur {
    private Scene scene;
    private Joueur joueur;

    public VueCreationJoueur() {
        joueur = new Joueur("");
        VBox conteneur = creerVueCreationJoueur();
        scene = new Scene(conteneur, 400, 400);
    }

    private VBox creerVueCreationJoueur() {
        VBox container = new VBox(20);
        VBox dataFields = new VBox(20);
        HBox formButtons = new HBox(20);

        TextField nomJoueur = new TextField();
        nomJoueur.setPromptText("Nom du joueur");

        Button confirm = new Button("Confirmer");
        Button cancel = new Button("Effacer");
        Button exit = new Button("Annuler");

        confirm.setOnAction(e -> confirmCreationJoueur(nomJoueur.getText().trim()));
        cancel.setOnAction(e -> nomJoueur.clear());
        exit.setOnAction(e -> StageManager.getInstance().changeScene(new MenuPrincipal().getScene()));

        dataFields.getChildren().addAll(nomJoueur);
        formButtons.getChildren().addAll(confirm, cancel);
        container.getChildren().addAll(dataFields, formButtons, exit);

        return container;
    }

    public Scene getScene() {
        return scene;
    }

    /**
     * Crée le joueur et initialise sa progression à la première étape
     */
    public void creationJoueur(String nomJoueur) {
        // Crée le joueur avec une progression initiale (par exemple étape 1)
        this.joueur = new Joueur(nomJoueur, "", new Progression(3));
        joueur.save(); // Sauvegarde du joueur dans /saves/<nom>

        popAlert(Alert.AlertType.INFORMATION, "Création réussie", null,
                "Le joueur \"" + nomJoueur + "\" a été créé avec succès !");
    }

    /**
     * Vérifie la validité du nom, l’unicité, et crée le joueur si OK
     */
    public void confirmCreationJoueur(String nomJoueur) {
        if (nomJoueur.isEmpty()) {
            popAlert(Alert.AlertType.WARNING, "Nom vide", null, "Veuillez entrer un nom de joueur.");
            return;
        }

        if (nomJoueur.length() >= 20) {
            popAlert(Alert.AlertType.WARNING, "Nom trop long", null, "Le nom doit faire moins de 20 caractères.");
            return;
        }

        File dossier = new File(Joueur.getPath());
        if (!dossier.exists()) {
            dossier.mkdirs();
        }

        String[] existingPlayers = dossier.list();
        if (existingPlayers != null && Arrays.asList(existingPlayers).contains(nomJoueur)) {
            popAlert(Alert.AlertType.ERROR, "Joueur existant", null,
                    "Le nom de joueur \"" + nomJoueur + "\" est déjà réservé.\nVeuillez en choisir un autre.");
            return;
        }


        creationJoueur(nomJoueur);
        StageManager.getInstance().changeScene(new MenuPrincipal().getScene());
    }

    public void popAlert(Alert.AlertType type, String title, String headerText, String contentText) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(headerText);
        alert.setContentText(contentText);
        alert.showAndWait();
    }
}
