package controleur;

import modele.gestionPartie.Direction;
import modele.gestionPartie.LabyrintheGenerique;

public class ControlleurLabyrinthe {

    protected LabyrintheGenerique modele;

    public ControlleurLabyrinthe
        (
            LabyrintheGenerique modele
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
