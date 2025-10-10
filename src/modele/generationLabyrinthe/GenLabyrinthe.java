package modele.generationLabyrinthe;

import modele.gestionPartie.Case;

public abstract class GenLabyrinthe {
    boolean[][] resultGen;
    private Case depart,arrivee;
    public boolean[][] getResult(){return this.resultGen;}
    public void initialize(){
        for(boolean[] lig: resultGen){
            for(boolean col : lig){col=false;}
        }
    }

    public abstract boolean isValid();

    public Case getDepart(){return depart;}
    public Case getArrivee(){return arrivee;}
    public abstract boolean[][] generateMaze(int lengthX,int lengthY, Case depart, Case arrivee, double p);
}
