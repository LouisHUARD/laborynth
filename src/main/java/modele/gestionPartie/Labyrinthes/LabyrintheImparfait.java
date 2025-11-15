package modele.gestionPartie.Labyrinthes;

//import modele.generationLabyrinthe.algoGene.FullAleaLabyrinthe;
//import modele.generationLabyrinthe.algoGene.GenLabyrinthe;

import modele.gestionPartie.Case;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.exceptions.MoveException;

import java.util.*;

public class LabyrintheImparfait extends LabyrintheGenerique {
    private boolean[][] maze;

    /**
     * Constructeur basique qui fournit un labyrinthe sans murs
     * @param height Hauteur du labyrinthe, soit le nombre de lignes.
     * @param width Largeur du labyrinthe, soit le nombre de colonnes.
     * @param ligneEnt Ligne de l'entrÃ©e
     * @param colonneEnt Colonne de l'entrÃ©e
     * @param ligneExi Ligne de la sortie
     * @param colonneExi Colonne de la sortie
     * @param difficulty DifficultÃ© du labyrinthe
     */
    public LabyrintheImparfait(int height, int width, int ligneEnt, int colonneEnt, int ligneExi, int colonneExi, Difficulty difficulty){
        super(width,height,new Case(ligneEnt,colonneEnt),new Case(ligneExi,colonneExi),new Case(ligneEnt,colonneEnt),difficulty);
        this.maze=new boolean[height][width];//Par dÃ©faut tout est Ã  false
    }


    /**
     * Fournit une instance de labyrinthe avec un labyrinthe.
     * @param height Hauteur du labyrinthe, soit le nombre de lignes.
     * @param width Largeur du labyrinthe, soit le nombre de colonnes.
     * @param difficulty DifficultÃ© du labyrinthe
     */
    public LabyrintheImparfait(int height, int width, Difficulty difficulty){
        this(height,width,0,0,height-1,width-1,difficulty);
    }

    public boolean[][] getMaze() {
        return this.maze;
    }

    /**
     *
     * @param ligne Ligne de la cellule
     * @param colonne Colonne de la cellule
     * @return Si la cellule est un mur, alors return true
     */
    public boolean isWall(int ligne, int colonne){
        return this.maze[ligne][colonne];
    }
    public boolean setWall(int ligne, int colonne) {
        if(!this.maze[ligne][colonne]) {
            this.maze[ligne][colonne] = true;
            return true;
        }else {
            return false;
        }
    }

    @Override
    public boolean checkMove(int oldLigne, int oldColonne, int newLigne, int newColonne) throws MoveException{
        if(!this.isWithinMaze(newLigne,newColonne)||!this.isWithinMaze(oldLigne,oldColonne)){
            throw new MoveException("Coordonnes invalides");
        }
        if(this.isWall(newLigne,newColonne)){
            throw new MoveException("Déplacement dans un mur");
        }
        if(!this.isAdjacent(oldLigne,oldColonne,newLigne,newColonne)){
            throw new MoveException("Déplacement sur trop de cases");
        }
        return true;
    }

    @Override
    public boolean canMoveFromTo(int oldLigne, int oldColonne, int newLigne, int newColonne) {
        boolean withinMaze=this.isWithinMaze(newLigne,newColonne);
        boolean oneWall=this.isWall(oldLigne,oldColonne)||this.isWall(newLigne,newColonne);
        boolean adjacent=this.isAdjacent(oldLigne,oldColonne,newLigne,newColonne);
        return withinMaze && !oneWall && adjacent;
    }


    @Override
    public void flushMaze(){
        this.maze=new boolean[height][width];
    }

    @Override
    public void fillMaze() {
        for(boolean[] row : maze){
            Arrays.fill(row,true);
        }
    }

    @Override
    public boolean isNull() {
        return false;
    }

    public String toStringTerminal(){
        String res="";
        for(int x=0; x<maze.length;x++){
            for(int y=0;y<maze[0].length;y++){
                if(!maze[x][y]){
                    if(player.getLigne()==x && player.getColonne()==y){
                        res+='P';
                    }else if(EXIT.getLigne()==x && EXIT.getColonne()==y){
                        res+='A';
                    }else if(ENTRANCE.getLigne()==x && ENTRANCE.getColonne()==y){
                        res+='D';
                    }else{
                        res+=" ";
                    }
                }else{
                    res+="X";
                }
            }res+='\n';
        }
        return res;
    }

    public void setMaze(boolean[][] maze) {
        this.maze = maze;
    }

}