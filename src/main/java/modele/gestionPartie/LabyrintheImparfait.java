package modele.gestionPartie;

//import modele.generationLabyrinthe.algoGene.FullAleaLabyrinthe;
//import modele.generationLabyrinthe.algoGene.GenLabyrinthe;
import modele.gestionJoueur.Medal;
import vue.VueLabyrintheGenerique;

import java.util.*;

public class LabyrintheImparfait extends LabyrintheGenerique {
    private boolean[][] maze;

    /**
     *
     * @param maze Structure du labyrinthe : un true equivaut a un mur
     * @param ENTRANCE Case de depart
     * @param EXIT Case d'arrivee
     * @param player Case initiale du joueur, donc l'entree
     * @param difficulty Difficulte du labyrinthe
     */
    public LabyrintheImparfait(boolean[][] maze, Case ENTRANCE, Case EXIT, Case player, Difficulty difficulty) {
        super(maze[0].length,maze.length,ENTRANCE,EXIT,player,difficulty);
        this.maze = maze;
    }

    /**
     * Constructeur basique qui fournit un labyrinthe sans murs
     * @param height Hauteur du labyrinthe, soit le nombre de lignes.
     * @param width Largeur du labyrinthe, soit le nombre de colonnes.
     * @param xEnt Ligne de l'entrÃ©e
     * @param yEnt Colonne de l'entrÃ©e
     * @param xExi Ligne de la sortie
     * @param yExi Colonne de la sortie
     * @param difficulty DifficultÃ© du labyrinthe
     */
    public LabyrintheImparfait(int height, int width, int xEnt, int yEnt, int xExi, int yExi, Difficulty difficulty){
        super(width,height,new Case(xEnt,yEnt),new Case(xExi,yExi),new Case(xExi,yExi),difficulty);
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
    public LabyrintheImparfait(int height, int width, Case depart, Difficulty difficulty){
        this(height, width,depart.getX(),depart.getY(),Case.pickOtherRandomCase(depart,height,width).getX(),Case.pickOtherRandomCase(depart,height,width).getY(),difficulty);
    }





    public boolean[][] getMaze() {
        return this.maze;
    }

    @Override
    public boolean isWall(int x1, int y1, int x2, int y2) {
        return maze[y2][x2];
    }

    @Override
    public boolean setWall(int x1, int y1, int x2, int y2) {
        return maze[y2][x2] = true;
    }

    @Override
    public void flushMaze(boolean value){
        for(boolean[] row : maze){
            Arrays.fill(row,value);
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
                    if(player.getX()==x && player.getY()==y){
                        res+='P';
                    }else if(EXIT.getX()==x && EXIT.getY()==y){
                        res+='A';
                    }else if(ENTRANCE.getX()==x && ENTRANCE.getY()==y){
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

    /**
     *
     * @param x Ligne de la cellule
     * @param y Colonne de la cellule
     * @return Si la cellule est un mur, alors return true
     */
    public boolean isWall(int x, int y){
        return this.maze[x][y];
    }

    public boolean setWall(int x, int y) {
        if(!this.maze[x][y]) {
            this.maze[x][y] = true;
            return true;
        }else {
            return false;
        }
    }

    public void setMaze(boolean[][] maze) {
        this.maze = maze;
    }

}