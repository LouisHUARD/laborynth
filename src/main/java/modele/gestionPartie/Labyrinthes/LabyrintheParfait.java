package modele.gestionPartie.Labyrinthes;

import modele.gestionPartie.Case;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;
import modele.gestionPartie.exceptions.MoveException;

import java.util.ArrayList;
import java.util.Arrays;

public class LabyrintheParfait extends LabyrintheGenerique{

    /**
     * ReprÃ©sente les murs horizontaux dans le labyrinthe
     */
    private boolean[][] horizontalWalls;
    /**
     * ReprÃ©sente les murs verticaux dans le labyrinthe
     */
    private boolean[][] verticalWalls;


    public LabyrintheParfait(int height, int width, int ligneEnt, int colonneEnt, int ligneExi, int colonneExi, Difficulty difficulty){
        super(width,height,new Case(ligneEnt,colonneEnt),new Case(ligneExi,colonneExi),new Case(ligneEnt,colonneEnt),difficulty);
        this.verticalWalls=new boolean[height][width-1];
        this.horizontalWalls=new boolean[height-1][width];
    }


    public LabyrintheParfait(int height, int width, Difficulty difficulty) {
        this(height,width,0,0,height-1,width-1,difficulty);
    }


    public boolean isWall(int ligne1, int colonne1, int ligne2, int colonne2) {
        if (!super.isAdjacent(ligne1, colonne1, ligne2, colonne2)) throw new RuntimeException();

        if (!isWithinMaze(ligne1, colonne1) || !isWithinMaze(ligne2, colonne2)) {
            return true;
        }

        if (colonne1 == colonne2) {
            return horizontalWalls[Math.min(ligne1,ligne2)][colonne1];
        }
        if (ligne1 == ligne2) {
            return verticalWalls[ligne1][Math.min(colonne1,colonne2)];
        }
        return true;
    }
    //TODO isHorizontalWall(ligne,colonne,liogne,colonne) et isVerticalWall(ligne,colonne)


    public void enleverMur(int ligne1, int colonne1, int ligne2, int colonne2){
        if(!bothWithinMaze(ligne1,colonne1,ligne2,colonne2)){return;}

        if(ligne2==ligne1){
            enleverMurVertical(ligne1,colonne1,colonne2);
        }else if(colonne2==colonne1){
            enleverMurHorizontal(colonne1,ligne1,ligne2);
        }
    }

    private void enleverMurHorizontal(int colonne, int ligne1, int ligne2){
        this.horizontalWalls[Integer.min(ligne1,ligne2)][colonne]=false;
    }
    private void enleverMurVertical(int ligne, int colonne1, int colonne2){
        this.verticalWalls[ligne][Integer.min(colonne1,colonne2)]=false;
    }

//    public boolean setWall(int ligne1, int colonne1, int ligne2, int colonne2) {
//        if(!this.isWall(ligne1,colonne1,ligne2,colonne2)){
//            if(ligne1==ligne2){
//                this.setVerticalWalls(ligne1,colonne1,colonne2);
//            }else if(colonne1==colonne2){
//                this.setHorizontalWalls(colonne1,ligne1,ligne2);
//            }
//            return true;
//        }else {
//            return false;
//        }
//    }

    public void setVerticalWall(int ligne,int colonne1,int colonne2){
        this.verticalWalls[ligne][Integer.min(colonne1,colonne2)]=true;
    }

    public void setHorizontalWall(int ligne1,int ligne2, int colonne){
        this.horizontalWalls[Integer.min(ligne1,ligne2)][colonne]=true;
    }

    @Override
    public void checkMove(int oldLigne, int oldColonne, int newLigne, int newColonne) throws MoveException {
        super.checkMove(oldLigne,oldColonne,newLigne,newColonne);
        if(this.isWall(oldLigne,oldColonne,newLigne,newColonne)){
            throw new MoveException("Déplacement dans un mur");
        }
    }

    @Override
    public boolean canMoveFromTo(int oldLigne, int oldColonne, int newLigne, int newColonne) {
        boolean withinMaze=this.isWithinMaze(newLigne,newColonne);
        boolean wallBetween=this.isWall(oldLigne,oldColonne,newLigne,newColonne);
        boolean adjacent=this.isAdjacent(oldLigne,oldColonne,newLigne,newColonne);
        return withinMaze && !wallBetween && adjacent;
    }

    @Override
    public void flushMaze() {
        this.horizontalWalls=new boolean[super.getHeight()][super.getWidth()-1];
        this.verticalWalls=new boolean[super.getHeight()-1][super.getWidth()];
    }

    @Override
    public void fillMaze() {
        for(boolean[] row : this.horizontalWalls){
            Arrays.fill(row,true);
        }
        for(boolean[] row : this.verticalWalls){
            Arrays.fill(row,true);
        }
    }

    @Override
    public boolean isNull() {
        return false;
    }

    public boolean[][] getHorizontalWalls() {
        return horizontalWalls;
    }
    public boolean[][] getVerticalWalls() {
        return verticalWalls;
    }

    public boolean bothWithinMaze(int ligne1, int colonne1, int ligne2, int colonne2) {
        return this.isWithinMaze(ligne1,colonne1)&&this.isWithinMaze(ligne2,colonne2);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        int h = super.getHeight();
        int w = super.getWidth();

        // Première ligne : murs du haut
        sb.append(" ");
        for (int x = 0; x < w; x++) {
            sb.append(horizontalWalls[0][x] ? "──" : "  ");
        }
        sb.append("\n");

        for (int y = 0; y < h; y++) {

            // Ligne des cellules + murs verticaux
            for (int x = 0; x < w; x++) {
                sb.append(verticalWalls[y][Math.max(0, x-1)] ? "|" : " ");
                sb.append(" ");
            }
            // Dernier mur vertical (bord droit)
            sb.append("|\n");

            // Ligne des murs horizontaux
            if (y < h - 1) {
                sb.append(" ");
                for (int x = 0; x < w; x++) {
                    sb.append(horizontalWalls[y][x] ? "──" : "  ");
                }
                sb.append("\n");
            }
        }

        return sb.toString();
    }


}