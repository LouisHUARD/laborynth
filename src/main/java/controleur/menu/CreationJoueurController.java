package controleur.menu;

import controleur.ParentController;
import game.StageManager;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import modele.gestionJoueur.Joueur;
import modele.gestionJoueur.Progression;
import vue.vues_menu.VueMenuPrincipal;
import vue.TypeVue;

import java.io.File;
import java.util.Arrays;

public class CreationJoueurController extends ParentController {
    private Joueur joueur;

    public CreationJoueurController(){
        this.joueur= new Joueur("");
    }
    /**
     * Crée le joueur et initialise sa progression à la première étape
     */
    public void createJoueur(TextField txtF){
        String pseudo = txtF.getText();
        Alert alert = isNameCorrect(pseudo);
        if(alert.getAlertType().equals(Alert.AlertType.INFORMATION)){
            this.joueur=new Joueur(pseudo,"",new Progression(3));
            joueur.save();
            changeScene(TypeVue.MENU_PRINCIPAL);
        }
        popAlert(alert);
    }
    public Joueur getJoueur(){return joueur;}
    /**
     * Vérifie la validité du nom, l’unicité, et crée le joueur si OK
     */
    public Alert isNameCorrect(String pseudo){
        if(pseudo.isEmpty()){
            return returnAlert(Alert.AlertType.WARNING, "Nom vide", null, "Veuillez entrer un nom de joueur.");
        }

        if (pseudo.length() >= 20) {
            return returnAlert(Alert.AlertType.WARNING, "Nom trop long", null, "Le nom doit faire moins de 20 caractères.");
        }

        if (pseudo.matches("(.*)/(.*)")) {
            return returnAlert(Alert.AlertType.WARNING, "Nom contenant des caractères non autorisée", null, "Le nom ne doit contenir que des caractères autorisées.");
        }


        File dossier = new File(Joueur.getPath());
        if (!dossier.exists()) {
            dossier.mkdirs();
        }

        String[] existingPlayers = dossier.list();

        if (existingPlayers != null && Arrays.asList(existingPlayers).contains(pseudo)) {
            return returnAlert(Alert.AlertType.ERROR, "Joueur existant", null,
                    "Le nom de joueur \"" + pseudo + "\" est déjà réservé.\nVeuillez en choisir un autre.");
        }

        return returnAlert(Alert.AlertType.INFORMATION, "Création réussie", null,
                "Le joueur \"" + pseudo + "\" a été créé avec succès !");

    }

    public void activateQuitButton(){
        StageManager.getInstance().changeScene(new VueMenuPrincipal().getScene());
    }

}
