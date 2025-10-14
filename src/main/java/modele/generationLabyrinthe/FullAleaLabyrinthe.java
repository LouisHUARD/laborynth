package modele.generationLabyrinthe;

import modele.gestionPartie.Case;

import java.util.Random;

public class FullAleaLabyrinthe extends GenLabyrinthe{
    public FullAleaLabyrinthe(int lengthX, int lengthY, Case depart, Case arrivee, double p){
        this.resultGen= generateMaze(lengthX,lengthY,depart,arrivee,p);
        ValidationPropagation vp= new ValidationPropagation(this);
        while(!vp.isValid()){
            this.resultGen= generateMaze(lengthX,lengthY,depart,arrivee,p);
        }
    }

    @Override
    public boolean[][] generateMaze(int lengthX,int lengthY, Case depart, Case arrivee, double p) {
        Random rd = new Random();

        boolean[][] gen =  new boolean[lengthX+2][lengthY+2];
        for(int x=0;x< resultGen.length;x++){
            for(int y=0;y<resultGen[0].length;y++){
                if(x==0||y==0){this.resultGen[x][y]=true;}
                if(depart.coordsMatch(x,y)||arrivee.coordsMatch(x,y)){this.resultGen[x][y]=false;}
                else if(rd.nextInt()<p){this.resultGen[x][y]=true;}
                else{this.resultGen[x][y]=false;}
            }
        }

        return gen;
    }

    public boolean isValid(){
        return false;
    }

}
