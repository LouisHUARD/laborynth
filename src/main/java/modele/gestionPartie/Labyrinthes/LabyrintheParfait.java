package modele.gestionPartie.Labyrinthes;

import modele.gestionPartie.Case;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;
import modele.gestionPartie.exceptions.MoveException;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;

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
        this.horizontalWalls=new boolean[height-1][width];
        this.verticalWalls=new boolean[height][width-1];
    }


    public LabyrintheParfait(int height, int width, Difficulty difficulty) {
        this(height,width,0,0,height-1,width-1,difficulty);
    }

    public LabyrintheParfait(boolean[][] verticalWalls, boolean[][] horizontalWalls) {
        this(horizontalWalls.length+1, verticalWalls.length, 0,0,2,2,Difficulty.EASY);
        this.observers=new ArrayList<>();
        this.player=new Case(0,0);
        this.pathTaken = new LinkedList<>();


        this.horizontalWalls=horizontalWalls;
        this.verticalWalls=verticalWalls;

        this.width=getWidth();
        this.height=getHeight();


        this.difficulty = Difficulty.EASY;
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

    public void setWall(int ligne1, int colonne1, int ligne2, int colonne2) {
            if(ligne1==ligne2){
                this.setVerticalWall(ligne1,colonne1,colonne2);
            }else if(colonne1==colonne2){
                this.setHorizontalWall(colonne1,ligne1,ligne2);
        }
    }

    public void setVerticalWall(int ligne,int colonne1,int colonne2){
        this.verticalWalls[ligne][Integer.min(colonne1,colonne2)]=true;
    }

    public void setHorizontalWall(int colonne,int ligne1,int ligne2){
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
    public void flushMaze() {
        this.horizontalWalls=new boolean[super.getHeight()-1][super.getWidth()];
        this.verticalWalls=new boolean[super.getHeight()][super.getWidth()-1];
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
        int H = getHeight();
        int W = getWidth();

        // Affichage bord supérieur
        sb.append("+");
        for (int col = 0; col < W; col++) {
            sb.append("---+");
        }
        sb.append("\n");

        for (int row = 0; row < H; row++) {
            // Affichage murs verticaux et contenu des cellules
            sb.append("|");  // Bord gauche toujours présent

            for (int col = 0; col < W; col++) {
                Case current = new Case(row, col);
                String content = "   ";
                if (current.equals(player)) content = " P ";
                else if (current.equals(getEntrance())) content = " E ";
                else if (current.equals(getExit())) content = " X ";
                sb.append(content);

                // Murs verticaux internes (entre col et col+1)
                if (col < W - 1) {
                    sb.append(verticalWalls[row][col] ? "|" : " ");
                } else {
                    sb.append("|"); // Bord droit
                }
            }
            sb.append("\n");

            // Affichage murs horizontaux (entre ligne row et row+1)
            if (row < H - 1) {
                sb.append("+");
                for (int col = 0; col < W; col++) {
                    sb.append(horizontalWalls[row][col] ? "---+" : "   +");
                }
                sb.append("\n");
            }
        }

        // Bord inférieur
        sb.append("+");
        for (int col = 0; col < W; col++) {
            sb.append("---+");
        }
        sb.append("\n");

        return sb.toString();
    }

}