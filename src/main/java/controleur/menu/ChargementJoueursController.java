package controleur.menu;

import controleur.ParentController;
import game.GameManager;
import game.StageManager;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ListView;
import modele.gestionJoueur.Joueur;
import vue.vues_menu.VueMenuPrincipal;
import vue.TypeVue;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileTime;
import java.util.stream.Collectors;

public class ChargementJoueursController extends ParentController {
    private ListView<String> listFichiers;

    public ChargementJoueursController() {
        listFichiers = new ListView<>();
    }
    public ListView<String> getListFichiers() {
        return listFichiers;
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
            return name+'\t'+(fileDate+"").split("T")[0];
        }

    }
    /**
     * Recharge la liste des profils depuis le dossier de sauvegarde réel
     */
    public void chargerProfils(){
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
                    if (!listFichiers.getItems().isEmpty()) {
                    listFichiers.getSelectionModel().select(0);
                }

                }catch(IOException e){}


            } else {
                System.err.println("Dossier saves introuvable : " + dossierSaves);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Alert confirmationChargementProfil(String selection){
        if (selection == null) {
            return returnAlert(Alert.AlertType.WARNING, "Aucun profil sélectionné","", "Veuillez sélectionner un profil à charger.");
        }
        try {
            GameManager.getInstance().loadJoueur(selection);
            changeScene(TypeVue.MENU_PRINCIPAL);
        } catch (Exception e) {
            e.printStackTrace();
            returnAlert(Alert.AlertType.ERROR, "Erreur","", "Impossible de charger le profil : " + e.getMessage());
        }
        return returnAlert(Alert.AlertType.CONFIRMATION,"Succès","","Profil chargé avec succès");
    }
    /**
     * Charge le profil sélectionné
     */
    public void chargerProfilSelectionne(){
        String selection = getSelectedProfile();
        Alert alert = confirmationChargementProfil(selection);
        if(alert.getAlertType().equals(Alert.AlertType.CONFIRMATION)){
            GameManager.getInstance().loadJoueur(selection);
            changeScene(TypeVue.MENU_PRINCIPAL);
        }
        popAlert(alert);
    }
    /**
     * Supprime le profil sélectionné avec confirmation
     */
    public void supprimerProfilSelectionne(){
        String selection = getSelectedProfile();

        if (selection == null) {
            popAlert(Alert.AlertType.WARNING, "Aucun profil sélectionné","", "Veuillez sélectionner un profil à supprimer.");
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
                popAlert(Alert.AlertType.INFORMATION, "Suppression réussie","", "Le profil \"" + selection + "\" a été supprimé.");
                chargerProfils();
            } catch (Exception e) {
                e.printStackTrace();
                popAlert(Alert.AlertType.ERROR, "Erreur","", "Impossible de supprimer le profil : " + e.getMessage());
            }
        }
    }
    public String getSelectedProfile(){
        return this.listFichiers.getSelectionModel().getSelectedItem().split("\t")[0];
    }

    public void activateQuitButton(){
        StageManager.getInstance().changeScene(new VueMenuPrincipal().getScene());
    }

}
