package vue;

import game.GameController;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import modele.gestionJoueur.Joueur;
import modele.gestionJoueur.Progression;

import java.io.File;

public class VueCreationJoueur {
    private Scene scene;
    private Joueur joueur;

    public VueCreationJoueur(GameController gameController) {
        joueur= new Joueur("");
        VBox conteneur = creerVueCreationJoueur(gameController);
        scene = new Scene(conteneur,400,400);
    }
    private VBox creerVueCreationJoueur(GameController gameController) {
        VBox container = new VBox(20);
        VBox dataFields = new VBox(20);
        HBox formButtons = new HBox(20);

        TextField nomJoueur =  new TextField();
        TextField passWordJoueur =  new TextField();
        Button confirm= new Button("Confirmer");
        Button cancel= new Button("Effacer");
        Button exit = new Button("Annuler");

        confirm.setOnAction(e -> {confirmCreationJoueur(nomJoueur.getCharacters().toString(),passWordJoueur.getCharacters().toString());});
        cancel.setOnAction(e -> {nomJoueur.setText("");
                                            passWordJoueur.setText("");});
        exit.setOnAction(e->{gameController.view().changeScene(new MenuPrincipal(gameController).getScene());});

        container.getChildren().addAll(dataFields,formButtons,exit);
        dataFields.getChildren().addAll(nomJoueur,passWordJoueur);
        formButtons.getChildren().addAll(confirm,cancel);

        return  container;
    }

    public Scene getScene(){ return scene; }

    public void creationJoueur(String nomJoueur, String passWordJoueur){
        this.joueur= new Joueur(nomJoueur,passWordJoueur,new Progression(5));
        joueur.save();
    }
    public void confirmCreationJoueur(String nomJoueur, String passWordJoueur, GameController gameController){
        if(nomJoueur.isEmpty() ||nomJoueur.length()>= 20){
            popAlert(Alert.AlertType.INFORMATION,"Nom de joueur vide","", "Veuillez laisser entrer un");
        }
        System.out.println(new File(Joueur.getPath()).getAbsolutePath());

            String[] existingPlayers = new File(Joueur.getPath()).list();
            int idx=0;
            while(idx<existingPlayers.length&&existingPlayers[idx].equals(nomJoueur)){
                System.out.println(existingPlayers[idx]);
                idx++;
            }
            if(idx==existingPlayers.length){
                popAlert(Alert.AlertType.ERROR,"Joueur Existant","Le nom de joueur est déjà resrvé.","Veuillez utiliser un autre nom.");
            }else{
                creationJoueur(nomJoueur,passWordJoueur);
            }
            gameController.view().changeScene(new MenuPrincipal(gameController).getScene());

        }
    public void popAlert(Alert.AlertType type, String title, String headerText, String contentText){
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(headerText);
        alert.setContentText(contentText);
        alert.showAndWait();

    }
}
