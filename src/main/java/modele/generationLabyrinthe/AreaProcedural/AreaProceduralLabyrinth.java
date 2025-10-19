package modele.generationLabyrinthe.AreaProcedural;

import modele.generationLabyrinthe.GenLabyrinthe;
import modele.gestionPartie.Case;

public abstract class AreaProceduralLabyrinth extends GenLabyrinthe {
    protected boolean[][] spacesLeft;

    public AreaProceduralLabyrinth(int lengthX, int lengthY){
        this.lengthX=lengthX;
        this.lengthY=lengthY;
        initialize();
        while(hasSpaceLeft()){

        }
    }
    public AreaProceduralLabyrinth(boolean[][] gen, boolean[][] spaces){
        this.resultGen=gen;
        this.spacesLeft=spaces;
        if(hasSpaceLeft()){

        }
    }

    @Override
    public boolean[][] generateMaze(int lengthX, int lengthY, Case depart, Case arrivee, double p) {
        return new boolean[0][];
    }
    @Override
    public void initialize(){
        this.resultGen=new boolean[lengthX][lengthY];
        this.spacesLeft=new boolean[lengthX][lengthY];
        for(int i=0; i<lengthX;i++){
            for(int j=0;j<lengthY;j++){this.resultGen[i][j]=false;this.spacesLeft[i][j]=false;}
        }
    }

    public boolean hasSpaceLeft(){
        int i = 0;
        int j = 0;
        while(i<lengthX&&this.spacesLeft[i][j]){
            j=0;
            while(j<lengthY&&this.spacesLeft[i][j]){
                j++;
            }
            i++;
        }
        return !(i==lengthX && j==lengthY);
    }
    public boolean[][] getSpaces(){return this.spacesLeft;}
}
