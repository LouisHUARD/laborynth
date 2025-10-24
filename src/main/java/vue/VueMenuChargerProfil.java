package vue;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import game.GameManager;
import game.StageManager;

import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Collectors;

public class VueMenuChargerProfil {
    private Scene scene;
    private ListView<String> listFichiers;

    public VueMenuChargerProfil() {
        VBox conteneur = creerVueMenuProfil();
        this.scene = new Scene(conteneur, 400, 400);
    }

    public VBox creerVueMenuProfil() {
        VBox container = new VBox(20);
        container.setAlignment(Pos.CENTER);
        container.setStyle("-fx-padding: 20;");

        Label titre = new Label("Charger un profil");
        titre.setFont(new Font("Arial", 20));

        Label label = new Label("Sélectionnez une sauvegarde :");
        listFichiers = new ListView<>();

        try {
            // Récupère le dossier "saves" dans les ressources
            URL url = getClass().getResource("/saves");
            if (url != null) {
                Path dossierSaves = Paths.get(url.toURI());

                // Liste les fichiers du dossier (sans extension)
                listFichiers.getItems().addAll(
                        Files.list(dossierSaves)
                                .filter(Files::isRegularFile)
                                .map(path -> path.getFileName().toString())
                                .collect(Collectors.toList())
                );
            } else {
                System.err.println("Dossier /saves introuvable dans resources !");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Lorsqu’un fichier est sélectionné
        listFichiers.getSelectionModel().selectedItemProperty().addListener((obs, ancien, nouveau) -> {
            if (nouveau != null) {
                try {
                    System.out.println("Chargement du joueur : " + nouveau);


                    GameManager.getInstance().loadJoueur(nouveau);


                    StageManager.getInstance().changeScene(new MenuPrincipal().getScene());

                } catch (Exception e) {
                    System.err.println("Erreur lors du chargement du joueur : " + e.getMessage());
                    e.printStackTrace();
                }
            }
        });

        container.getChildren().addAll(titre, label, listFichiers);
        return container;
    }

    public Scene getScene() {
        return scene;
    }
}
