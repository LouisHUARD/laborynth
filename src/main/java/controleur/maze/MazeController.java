package controleur.maze;

import controleur.ParentController;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import modele.gestionPartie.Direction;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;
import vue.TypeVue;
import vue.maze.maze_canva.ClassicPerfectMazeCanva;

public class MazeController extends ParentController {

    protected LabyrintheGenerique modele;
    protected Label stepCounter;

    public MazeController
        (
            LabyrintheGenerique modele
        ){
        this.modele=modele;
        this.stepCounter=makeStepCounter();
    }

    public Label getStepCounter(){
        return this.stepCounter;
    }

    public void movedUp(){
        this.modele.movePlayer(Direction.UP);
    }
    public void movedDown(){
        this.modele.movePlayer(Direction.DOWN);
    }
    public void movedLeft(){
        this.modele.movePlayer(Direction.LEFT);
    }
    public void movedRight(){
        this.modele.movePlayer(Direction.RIGHT);
    }

    public GridPane makeMoveButtons(){
        GridPane grid = new GridPane();

        Button up=new Button("Z");
        up.setOnAction((e)->movedUp());
        Button left=new Button("Q");
        left.setOnAction((e)->movedLeft());
        Button down=new Button("S");
        down.setOnAction((e)->movedDown());
        Button right=new Button("D");
        right.setOnAction((e)->movedRight());
        //Grid
        grid.add(up,1,0,1,1);
        grid.add(left,0,1,1,1);
        grid.add(down,1,1,1,1);
        grid.add(right,2,1,1,1);
        return grid;
    }

    public HBox makeQuitButton(){
        return this.genererBoutonQuitter(TypeVue.MENU_PRINCIPAL);
    }

    public Label makeStepCounter(){
        return new Label("0 pas.");
    }
    public void updateStepCount(){
        int oldStepCount = Integer.parseInt(stepCounter.getText().split(" ")[0]);
        stepCounter.setText(oldStepCount+1+" pas.");
    }


}
