package vue;

import game.GameManager;
import game.StageManager;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import modele.generationLabyrinthe.Generators.FullAleaGenerator;
import modele.generationLabyrinthe.Generators.MazeGenerator;
import modele.generationLabyrinthe.Generators.MazeGeneratorPathFirstWallsLast;
import modele.gestionJoueur.Medal;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.LabyrintheGenerique;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class VueSelectionDefi {
         private Scene scene;
        // private game.StageManager stageManager;

        public VueSelectionDefi() {
            VBox conteneur = creerVueSelectionDefi();
            this.scene = new Scene(conteneur, 400, 400);
    }

    public VBox creerVueSelectionDefi() {
        	Image img = new Image(Objects.requireNonNull(getClass().getResource("/Star.jpg")).toExternalForm());
            HBox container = new HBox(0);
            VBox easy = new VBox(10);
            VBox medium = new VBox(10); 
            VBox hard = new VBox(10);
            easy.setAlignment(Pos.CENTER);
            medium.setAlignment(Pos.CENTER);
            hard.setAlignment(Pos.CENTER);
            Label labEasy = new Label("Facile");
            Label labMedium = new Label("Moyen");
            Label labHard= new Label("Difficile");

            List<Button> buttons=this.makeDiffButtons();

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

//            ImageView imgstar = new ImageView();
//            ImageView imgstar2 = new ImageView();
//            ImageView imgstar3 = new ImageView();
//            imgstar.setImage(img);
//            imgstar2.setImage(img);
//            imgstar3.setImage(img);
            easy.getChildren().addAll(labEasy,labels.get(0),buttons.get(0));
            medium.getChildren().addAll(labMedium,labels.get(1), buttons.get(1));
            hard.getChildren().addAll(labHard,labels.get(2), buttons.get(2));
            container.getChildren().addAll(easy, medium, hard);
            VBox biggerContainer=new VBox();
            HBox quitButtonBox=new HBox();
            quitButtonBox.setAlignment(Pos.CENTER_RIGHT);
            Button quitButton=new Button("Quitter");
            quitButton.setOnAction(e->{
                StageManager.getInstance().changeScene(new VueSelectionEtape(GameManager.getInstance().getJoueurActif()).getScene());
            });
            quitButtonBox.getChildren().add(quitButton);
            biggerContainer.getChildren().addAll(container,quitButtonBox);

        return biggerContainer;
        }

        public Scene getScene() {
        return scene;
        }

        public List<Button> makeDiffButtons(){
            List<Button> diffButtons=new ArrayList<>();
            int cpt=0;
            for(Difficulty d: Difficulty.values()){
                Button diffButton=new Button(d.name());
                int nDefi=cpt;
                diffButton.setOnAction(e->{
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
                        System.out.println("Défi "+(nDefi+1));
                        System.out.println("Etape: "+(GameManager.getInstance().getEtape()+1));
                        System.out.println("Difficulté : "+lab.getDifficulty().name());
                        StageManager.getInstance().changeScene(new VueLabyrintheTotale(lab).getMazeScene());
                    }else {
                        StageManager.getInstance().changeScene(new VueLabyrinthePartielle(lab).getMazeScene());
                    }

                });
                diffButtons.add(diffButton);
                cpt++;
            }
            return diffButtons;
        }

}