package controleur;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import game.GameManager;
import game.StageManager;
import modele.generationLabyrinthe.Generators.ImperfectGenerators.FullAleaGenerator;
import modele.generationLabyrinthe.Generators.MazeGenerator;
import modele.generationLabyrinthe.Generators.ImperfectGenerators.MazeGeneratorPathFirstWallsLast;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;
import vue.VueLabyrinthePartielle;
import vue.VueLabyrintheTotale;
import vue.VueSelectionEtape;

public class SelectChallController {
    
    public void activateDiffButton(int nDefi) {
        int etape=GameManager.getInstance().getEtape();

        GameManager.getInstance().setDefi(nDefi);


        MazeGenerator generator;
        switch (etape){
            case 0:
                generator=new FullAleaGenerator();
                break;
            case 1:
                generator=new MazeGeneratorPathFirstWallsLast();
                break;
            default:
                List<MazeGenerator> generators=new ArrayList<>(List.of(new MazeGeneratorPathFirstWallsLast(),new FullAleaGenerator()));
                Collections.shuffle(generators);
                generator=generators.get(0);
                break;
        }
        LabyrintheGenerique lab=GameManager.getInstance().lancerLabyrintheProgression(etape,nDefi,generator);

        if(GameManager.getInstance().getEtape()<2){
            StageManager.getInstance().changeScene(new VueLabyrintheTotale(lab).getMazeScene());
        }else {
            StageManager.getInstance().changeScene(new VueLabyrinthePartielle(lab).getMazeScene());
        }

    }

    public void activateQuitButton() {
        StageManager.getInstance().changeScene(new VueSelectionEtape(GameManager.getInstance().getJoueurActif()).getScene());
    }
}
