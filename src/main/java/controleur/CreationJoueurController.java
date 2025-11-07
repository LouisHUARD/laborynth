package controleur;

import game.StageManager;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import modele.gestionJoueur.Joueur;
import modele.gestionJoueur.Progression;
import vue.MenuPrincipal;

import java.io.File;
import java.util.Arrays;

public class CreationJoueurController extends ParentController{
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
            StageManager.getInstance().changeScene(new MenuPrincipal().getScene());
        }
        popAlert(alert);
    }
    public Joueur getJoueur(){return joueur;}
    /**
     * Vérifie la validité du nom, l’unicité, et crée le joueur si OK
     */
    public Alert isNameCorrect(String pseudo){
        Alert res=new Alert(Alert.AlertType.INFORMATION);

        if(pseudo.isEmpty()){
            return returnAlert(Alert.AlertType.WARNING, "Nom vide", null, "Veuillez entrer un nom de joueur.");
        }
        if (pseudo.length() >= 20) {
            return returnAlert(Alert.AlertType.WARNING, "Nom trop long", null, "Le nom doit faire moins de 20 caractères.");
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

    public Alert returnAlert(Alert.AlertType type,String title,String headerText,String contentText){
        Alert res=new Alert(type);
        res.setTitle(title);
        res.setHeaderText(headerText);
        res.setContentText(contentText);
        return res;
    }



}
