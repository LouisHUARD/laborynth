package controleur.menu;

import controleur.ParentController;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import modele.gestionPartie.Labyrinthes.SuperMazeMaker;
import vue.TypeVue;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.stream.Collectors;

public class MazeMakerMenuController extends ParentController {

    private final Path folder;
    private SuperMazeMaker current;

    public MazeMakerMenuController() {
        this.folder = Paths.get("src/main/resources/saves/labyrinthe");

        try {
            if (!Files.exists(folder)) {
                Files.createDirectories(folder);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public List<String> listSavedLabyrinths() {
        try {
            if (!Files.exists(folder)) return List.of();

            return Files.list(folder)
                    .filter(Files::isRegularFile)
                    .map(p -> p.getFileName().toString().replace(".labi", ""))
                    .collect(Collectors.toList());

        } catch (IOException e) {
            e.printStackTrace();
            return List.of();
        }
    }


    public void loadLabyrinth(String name) {
        if (name == null) {
            popAlert(Alert.AlertType.WARNING,
                    "Aucun fichier sélectionné",
                    "",
                    "Veuillez sélectionner un fichier.");
            return;
        }

        try {
            current = SuperMazeMaker.Load(name);
            popAlert(Alert.AlertType.INFORMATION, "Succès", "", "Labyrinthe chargé !");
            changeScene(TypeVue.MAZEMAKEREDITOR);

        } catch (Exception e) {
            e.printStackTrace();
            popAlert(Alert.AlertType.ERROR,
                    "Erreur",
                    "",
                    "Impossible de charger : " + e.getMessage());
        }
    }


    public void createNewLabyrinth() {

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Nouveau labyrinthe");
        confirm.setHeaderText("Créer un nouveau labyrinthe ?");

        if (confirm.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK)
            return;

        current = new SuperMazeMaker();

        popAlert(Alert.AlertType.INFORMATION, "Nouveau labyrinthe", "",
                "Labyrinthe vierge créé.");

        changeScene(TypeVue.MAZEMAKEREDITOR);
    }


    public void deleteLabyrinth(String name) {
        if (name == null) {
            popAlert(Alert.AlertType.WARNING,
                    "Aucun fichier sélectionné",
                    "",
                    "Veuillez sélectionner un fichier à supprimer.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Supprimer");
        confirm.setHeaderText("Supprimer le labyrinthe \"" + name + "\" ?");
        confirm.setContentText("Cette action est irréversible.");

        if (confirm.showAndWait().orElse(ButtonType.CANCEL) != ButtonType.OK)
            return;

        try {
            Files.deleteIfExists(folder.resolve(name + ".labi"));
            popAlert(Alert.AlertType.INFORMATION, "Supprimé", "",
                    "Le labyrinthe a été supprimé.");

        } catch (Exception e) {
            e.printStackTrace();
            popAlert(Alert.AlertType.ERROR,
                    "Erreur",
                    "",
                    "Impossible de supprimer : " + e.getMessage());
        }
    }


    public SuperMazeMaker getCurrent() {
        return current;
    }
}
