package controleur.menu;

import game.GameManager;
import game.StageManager;
import modele.generationLabyrinthe.Generators.ImperfectGenerators.FullAleaGenerator;
import modele.generationLabyrinthe.Generators.ImperfectGenerators.MazeGeneratorPathFirstWallsLast;
import modele.generationLabyrinthe.Generators.PerfectGenerators.KruskalAlgorithm;
import modele.generationLabyrinthe.Generators.PerfectGenerators.PerfectWithDFS;
import modele.generationLabyrinthe.Generators.PerfectGenerators.RecursiveDivision;
import vue.vues_menu.VueMenuPrincipal;
import javafx.scene.control.Alert;

public class OptionController {

    public void activateQuitButton(){
        StageManager.getInstance().changeScene(new VueMenuPrincipal().getScene());
    }

    public void setOptions(String algoImparfait, String algoParfait) {
        GameManager gm = GameManager.getInstance();

        if ("Full Alea Generator".equals(algoImparfait)) {
            gm.setRandomGenerator(new FullAleaGenerator());
        } else {
            gm.setRandomGenerator(new MazeGeneratorPathFirstWallsLast());
        }

        switch (algoParfait) {
            case "Perfect With DFS":
                gm.setPerfectGenerator(new PerfectWithDFS());
                break;
            case "Recursive Division":
                gm.setPerfectGenerator(new RecursiveDivision());
                break;
            case "Kruskal":
            default:
                gm.setPerfectGenerator(new KruskalAlgorithm());
                break;
        }


        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Options");
        alert.setHeaderText(null);
        alert.setContentText("Options appliquées au jeu en cours !");
        alert.showAndWait();
        
        activateQuitButton();
    }
}