package vue;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import game.GameManager;
import game.StageManager;
import modele.gestionJoueur.Joueur;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileTime;
import java.time.Instant;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.stream.Collectors;

public class VueMenuChargerProfil {
    private Scene scene;
    private ListView<String> listFichiers;

    public VueMenuChargerProfil() {
        VBox conteneur = creerVueMenuProfil();
        this.scene = new Scene(conteneur, 400, 500);
    }

    public VBox creerVueMenuProfil() {
        VBox container = new VBox(20);
        container.setAlignment(Pos.CENTER);
        container.setStyle("-fx-padding: 20;");

        Label titre = new Label("Gestion des profils");
        titre.setFont(new Font("Arial", 22));

        Label label = new Label("Sélectionnez un profil :");

        listFichiers = new ListView<>();
        chargerProfils(); // Charge les profils au lancement


        Button btnRafraichir = new Button("Rafraîchir");
        btnRafraichir.setOnAction(e -> chargerProfils());


        Button btnCharger = new Button("Charger le profil");
        btnCharger.setOnAction(e -> chargerProfilSelectionne());


        Button btnSupprimer = new Button("Supprimer le profil");
        btnSupprimer.setOnAction(e -> supprimerProfilSelectionne());


        Button btnRetour = new Button("Retour");
        btnRetour.setOnAction(e -> StageManager.getInstance().changeScene(new MenuPrincipal().getScene()));

        // Organisation des boutons
        VBox boutons = new VBox(10, btnCharger, btnSupprimer, btnRafraichir, btnRetour);
        boutons.setAlignment(Pos.CENTER);

        container.getChildren().addAll(titre, label, listFichiers, boutons);
        return container;
    }

    private class PlayerProfile{
        private String name;
        private FileTime fileDate;
        public PlayerProfile(String pathfile) throws IOException {
            new PlayerProfile(new File(pathfile));
        }
        public PlayerProfile(File  file) throws IOException {
            name= file.getName();
            fileDate = Files.getLastModifiedTime(Path.of(file.getPath()), LinkOption.NOFOLLOW_LINKS);
        }
        public String toString(){
            return name+'\t'+fileDate;
        }

    }

    /**
     * Recharge la liste des profils depuis le dossier de sauvegarde réel
     */
    private void chargerProfils() {
        try {
            listFichiers.getItems().clear();

            Path dossierSaves = Paths.get(Joueur.getPath());
            if (Files.exists(dossierSaves)) {
                try{
                    listFichiers.getItems().addAll(
                                    Files.list(dossierSaves)
                                            .filter(Files::isRegularFile)
                                            .map(path -> {
                                                try {
                                                    return new PlayerProfile(path.toFile()).toString();
                                                } catch (IOException e) {
                                                    throw new RuntimeException(e);
                                                }
                                            })
                            .collect(Collectors.toList()));

                }catch(IOException e){}


            } else {
                System.err.println("Dossier saves introuvable : " + dossierSaves);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Charge le profil sélectionné
     */
    private void chargerProfilSelectionne() {
        String selection = listFichiers.getSelectionModel().getSelectedItem();

        if (selection == null) {
            afficherAlerte(Alert.AlertType.WARNING, "Aucun profil sélectionné", "Veuillez sélectionner un profil à charger.");
            return;
        }

        try {
            GameManager.getInstance().loadJoueur(selection);
            StageManager.getInstance().changeScene(new MenuPrincipal().getScene());
        } catch (Exception e) {
            e.printStackTrace();
            afficherAlerte(Alert.AlertType.ERROR, "Erreur", "Impossible de charger le profil : " + e.getMessage());
        }
    }

    /**
     * Supprime le profil sélectionné avec confirmation
     */
    private void supprimerProfilSelectionne() {
        String selection = listFichiers.getSelectionModel().getSelectedItem();

        if (selection == null) {
            afficherAlerte(Alert.AlertType.WARNING, "Aucun profil sélectionné", "Veuillez sélectionner un profil à supprimer.");
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Confirmation de suppression");
        confirmation.setHeaderText("Supprimer le profil \"" + selection + "\" ?");
        confirmation.setContentText("Cette action est irréversible !");
        ButtonType result = confirmation.showAndWait().orElse(ButtonType.CANCEL);

        if (result == ButtonType.OK) {
            try {
                Path fichier = Paths.get(Joueur.getPath(), selection);
                Files.deleteIfExists(fichier);
                afficherAlerte(Alert.AlertType.INFORMATION, "Suppression réussie", "Le profil \"" + selection + "\" a été supprimé.");
                chargerProfils();
            } catch (Exception e) {
                e.printStackTrace();
                afficherAlerte(Alert.AlertType.ERROR, "Erreur", "Impossible de supprimer le profil : " + e.getMessage());
            }
        }
    }

    /**
     * Utilitaire pour afficher une alerte
     */
    private void afficherAlerte(Alert.AlertType type, String titre, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(titre);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public Scene getScene() {
        return scene;
    }
}
