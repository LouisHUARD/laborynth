package modele.generationLabyrinthe;

import modele.gestionPartie.Case;

public abstract class GenLabyrinthe {
    boolean[][] resultGen;
    private Case depart,arrivee;
    private int bestSteps;
    protected int lengthX,lengthY;
    public boolean[][] getResult(){return this.resultGen;}
    public void initialize(){
        this.resultGen= new boolean[lengthX+2][lengthY+2];
        for(boolean[] lig: resultGen){
            for(boolean col : lig){col=false;}
        }
    }

    public abstract boolean isValid();

    public Case getDepart(){return depart;}
    public Case getArrivee(){return arrivee;}
    public abstract boolean[][] generateMaze(int lengthX,int lengthY, Case depart, Case arrivee, double p);
    public int getBestSteps(){return this.bestSteps;}
}
