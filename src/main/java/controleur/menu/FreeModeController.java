package controleur.menu;

import game.GameManager;
import game.StageManager;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import modele.generationLabyrinthe.Generators.ImperfectGenerators.MazeGeneratorPathFirstWallsLast;
import modele.generationLabyrinthe.Generators.PerfectGenerators.KruskalAlgorithm;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;
import vue.vues_menu.VueMenuPrincipal;
import vue.maze.maze_rectangle.VueLabyrintheTotale;
import vue.maze.maze_rectangle.VueLabyrintheNormal;
import vue.maze.maze_rectangle.VueLabyrintheBrouillard;
import vue.maze.maze_rectangle.VueLabyrintheDecouverte;
import vue.maze.maze_rectangle.VueLabyrintheJoueur;

public class FreeModeController {
    
    public void activateQuitButton(){
        StageManager.getInstance().changeScene(new VueMenuPrincipal().getScene());
    }

    public void activateDiffButton(Difficulty copy, TextField largeur, TextField longueur){
            int width= Integer.parseInt(largeur.getText());
            int height= Integer.parseInt(longueur.getText());
            if(((width > 2) && height > 2)){
                LabyrintheGenerique lab = GameManager.getInstance().lancePartieLibre(width, height,copy, GameManager.getInstance().getRandomGenerator());            
                VueLabyrintheJoueur vue = new VueLabyrintheJoueur(lab);
                StageManager.getInstance().changeScene(vue.getScene());
                System.out.println("Algo choisie = " +  GameManager.getInstance().getRandomGenerator());
            }else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Erreur de paramètres");
                alert.setHeaderText("Paramètres impossibles !");
                alert.setContentText("La largeur et la hauteur doivent être supérieurs à 2 !");
                alert.showAndWait();
        }
    }
}
