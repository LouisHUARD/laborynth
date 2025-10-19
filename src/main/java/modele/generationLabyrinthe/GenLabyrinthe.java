package modele.generationLabyrinthe;

import modele.gestionPartie.Case;
import modele.gestionPartie.Labyrinthe;

public abstract class GenLabyrinthe {
    protected  boolean[][] resultGen;
    private Case depart,arrivee;
    private int bestSteps;
    protected int lengthX,lengthY;
    public boolean[][] getResult(){return this.resultGen;}
    public abstract void initialize();

    public Case getDepart(){return depart;}
    public Case getArrivee(){return arrivee;}
    public abstract boolean[][] generateMaze(int lengthX,int lengthY, Case depart, Case arrivee, double p);
    public int getBestSteps(){return this.bestSteps;}
    public void setBestSteps(int bestSteps){this.bestSteps=bestSteps;}

    public int getLengthX() {
        return this.lengthX;
    }
    public int getLengthY() {
        return this.lengthY;
    }
}
