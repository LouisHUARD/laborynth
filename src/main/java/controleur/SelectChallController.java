package controleur;

import game.GameManager;
import game.StageManager;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import modele.generationLabyrinthe.Generators.ImperfectGenerators.FullAleaGenerator;
import modele.generationLabyrinthe.Generators.ImperfectGenerators.MazeGeneratorPathFirstWallsLast;
import modele.generationLabyrinthe.Generators.MazeGenerator;
import modele.gestionJoueur.Medal;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;
import vue.TypeVue;
import vue.VueLabyrinthePartielle;
import vue.VueLabyrintheTotale;
import vue.VueSelectionEtape;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SelectChallController extends ParentController{
    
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

    public HBox genererBoutonQuitter(){
        return genererBoutonQuitter(TypeVue.CHOIX_ETAPE);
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
                    StageManager.getInstance().changeScene(new VueLabyrintheTotale(lab).getScene());
                }else {
                    StageManager.getInstance().changeScene(new VueLabyrinthePartielle(lab).getScene());
                }

            });
            diffButtons.add(diffButton);
            cpt++;
        }
        return diffButtons;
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
