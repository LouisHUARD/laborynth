package controleur.menu;

import controleur.ParentController;
import game.GameManager;
import game.StageManager;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import modele.generationLabyrinthe.Generators.ImperfectGenerators.FullAleaGenerator;
import modele.generationLabyrinthe.Generators.MazeGenerator;
import modele.generationLabyrinthe.Generators.ImperfectGenerators.MazeGeneratorPathFirstWallsLast;
import modele.gestionJoueur.Medal;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;
import vue.TypeVue;
import vue.maze.maze_rectangle.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class SelectionDefiController extends ParentController {
    public SelectionDefiController(){

    }
    public List<Button> makeDiffButtons(){
        List<Button> diffButtons=new ArrayList<>();
        int cpt=0;
        for(Difficulty d: Difficulty.values()){
            Button diffButton=new Button(d.name());
            int nDefi=cpt;
            diffButton.setOnAction(e->{
                int etape= GameManager.getInstance().getEtape();

                GameManager.getInstance().setDefi(nDefi);


                    MazeGenerator generator;

                    /*
                        switch (etape){
                            case  0:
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
                        }*/



                if(etape < 3){
                    generator = GameManager.getRandomGenerator();
                }else {
                    generator = GameManager.getPerfectGenerator();
                }




                LabyrintheGenerique lab=GameManager.getInstance().lancerLabyrintheProgression(etape,nDefi,generator);

                switch (GameManager.getInstance().getEtape()){

                    case 3 : StageManager.getInstance().changeScene(new VueLabyrintheNormal(lab).getScene()); System.out.println("3"); break;

                    case 4 : StageManager.getInstance().changeScene(new VueLabyrintheDecouverte(lab).getScene()); System.out.println("4"); break;

                    case 5,6 : StageManager.getInstance().changeScene(new VueLabyrintheBrouillard(lab).getScene()); System.out.println("5"); break;

                    default : StageManager.getInstance().changeScene(new VueLabyrintheTotale(lab).getScene());

                }

            });
            diffButtons.add(diffButton);
            cpt++;
        }
        return diffButtons;
    }

    public HBox genererBoutonQuitter(){
        return genererBoutonQuitter(TypeVue.CHOIX_ETAPE);
    }
    public List<Label> genererLabels(){
        List<Label> labels=new ArrayList<>();
        for(int i=0;i<3;i++){
            Label label = new Label();
            Medal m=GameManager.getInstance().getJoueurActif().getMedal(GameManager.getInstance().getEtape(), i);
            if(m==null){
                label.setText("Aucune");
            }else {
                label.setText(m.toString());
            }
            labels.add(label);
        }
        return labels;
    }
}
