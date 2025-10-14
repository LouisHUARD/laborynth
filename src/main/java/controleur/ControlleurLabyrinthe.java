package controleur;

import modele.Direction;
import modele.ModeleLabyrinthe;
import vue.VueLabyrinthe;

public class ControlleurLabyrinthe {

    protected ModeleLabyrinthe modele;

    public ControlleurLabyrinthe
        (
            ModeleLabyrinthe modele
        ){
        this.modele=modele;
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
}
