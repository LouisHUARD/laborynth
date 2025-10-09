package modele.generationLabyrinthe;

import modele.gestionPartie.Case;

import java.util.Random;

public class FullAleaLabyrinthe extends GenLabyrinthe{
    public FullAleaLabyrinthe(int lengthX, int lengthY, Case depart, Case arrivee, double p){
        Random rd=new Random();
        this.resultGen= new boolean[lengthX][lengthY];
        for(int x=0;x<lengthX;x++){
            for(int y=0;y<lengthY;y++){
                if(depart.coordsMatch(x,y)||arrivee.coordsMatch(x,y)){this.resultGen[x][y]=false;}
                else if(rd.nextInt()<p){this.resultGen[x][y]=true;}
                else{this.resultGen[x][y]=false;}
            }
        }
    }

    public boolean isValid(){

    }
}
