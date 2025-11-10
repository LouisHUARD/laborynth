package controleur;

import game.GameManager;
import game.StageManager;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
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
            case MENU_LIBRE -> new MenuLibre().getScene();
            case CHOIX_ETAPE -> new VueSelectionEtape(GameManager.getInstance().getJoueurActif()).getScene();
            case CHOIX_DEFI -> new VueSelectionDefi().getScene();
            //case PARTIE_LABYRINTHE -> new VueLabyrintheTotale().getMazeScene();
            default -> new MenuPrincipal().getScene();
        };
        StageManager.getInstance().changeScene(newScene);
    }
    public HBox genererBoutonQuitter(TypeVue parentScene){
        HBox quitButtonBox = new HBox();
        quitButtonBox.setAlignment(Pos.CENTER_RIGHT);
        Button quitButton=new Button("Quitter");
        quitButton.setOnAction(e->{
            changeScene(parentScene);
        });
        quitButtonBox.getChildren().add(quitButton);
        return quitButtonBox;
    }
    public void closeApp(){
        StageManager.getInstance().getPrimaryStage().close();
    }

}
