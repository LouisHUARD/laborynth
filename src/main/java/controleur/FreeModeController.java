package controleur;

import game.GameManager;
import game.StageManager;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import modele.generationLabyrinthe.Generators.ImperfectGenerators.FullAleaGenerator;
import modele.generationLabyrinthe.Generators.ImperfectGenerators.MazeGeneratorPathFirstWallsLast;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;
import vue.VueMenuPrincipal;
import vue.VueLabyrintheTotale;

public class FreeModeController {
    
    public void activateQuitButton(){
        StageManager.getInstance().changeScene(new VueMenuPrincipal().getScene());
    }

    public void activateDiffButton(Difficulty copy, TextField largeur, TextField longueur){
            int width= Integer.parseInt(largeur.getText());
            int height= Integer.parseInt(longueur.getText());
            if(((width > 2) && height > 2)){
                    LabyrintheGenerique lab= GameManager.getInstance().lancePartieLibre(width,height,copy,new MazeGeneratorPathFirstWallsLast());
                    StageManager.getInstance().changeScene(new VueLabyrintheTotale(lab).getMazeScene());
            }else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erreur de paramètres");
                alert.setHeaderText("Paramètres impossibles !");
                alert.setContentText("La largeur et la hauteur doivent être supérieurs à 2 !");
                alert.showAndWait();
        }
    }
}
