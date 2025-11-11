package controleur;

import game.StageManager;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import vue.*;

public abstract class ParentController {

    public void popAlert(Alert.AlertType type, String title, String headerText, String contentText) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(headerText);
        alert.setContentText(contentText);
        alert.showAndWait();
    }

    public void popAlert(Alert alert) {
        alert.showAndWait();
    }

    public Alert returnAlert(Alert.AlertType type,String title,String headerText,String contentText){
        Alert res=new Alert(type);
        res.setTitle(title);
        res.setHeaderText(headerText);
        res.setContentText(contentText);
        return res;
    }

    public void changeScene(TypeVue typeScene) {
        Scene newScene = switch (typeScene) {

            case CREER_JOUEUR -> new VueCreationJoueur().getScene();
            case CHARGER_PROFIL -> new VueMenuChargerProfil().getScene();
            case MENU_LIBRE -> new VueMenuLibre().getScene();
            //case CHOIX_ETAPE -> new VueSelectionEtape().getScene();
            case CHOIX_DEFI -> new VueSelectionDefi().getScene();
            //case PARTIE_LABYRINTHE -> new VueLabyrintheTotale().getMazeScene();
            default -> new VueMenuPrincipal().getScene();
        };
        StageManager.getInstance().changeScene(newScene);
    }
    public void closeApp(){
        StageManager.getInstance().getPrimaryStage().close();
    }

}
