package modele.generationLabyrinthe;

import modele.gestionPartie.Case;

import java.util.Random;

public class FullAleaLabyrinthe extends GenLabyrinthe{
    public FullAleaLabyrinthe(int lengthX, int lengthY, Case depart, Case arrivee, double p){
        ValidationPropagation vp= new ValidationPropagation(this);
        while(!vp.isValid()){
            Random rd=new Random();
            this.resultGen= new boolean[lengthX+2][lengthY+2];
            for(int x=0;x< resultGen.length;x++){
                for(int y=0;y<resultGen[0].length;y++){
                    if(x==0||y==0){this.resultGen[x][y]=true;}
                    if(depart.coordsMatch(x,y)||arrivee.coordsMatch(x,y)){this.resultGen[x][y]=false;}
                    else if(rd.nextInt()<p){this.resultGen[x][y]=true;}
                    else{this.resultGen[x][y]=false;}
                }
            }
        }

    }

    public boolean isValid(){
        return false;
    }

}
