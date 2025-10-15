package modele.gestionPartie;

import modele.Direction;
import modele.ModeleLabyrinthe;
import modele.MoveException;
import modele.generationLabyrinthe.Difficulty;
import modele.generationLabyrinthe.FullAleaLabyrinthe;
import modele.generationLabyrinthe.GenLabyrinthe;
import vue.Vue;

import java.util.ArrayList;
import java.util.Random;

public class Labyrinthe implements ModeleLabyrinthe {
    private boolean[][] maze;
    private int bestSteps;
    private GenLabyrinthe generation;
    private Case DEPART, ARRIVEE;
    private Case joueur;
    private Difficulty difficulty;
    private ArrayList<Vue> observers;




    public Labyrinthe(int lengthX,int lengthY, Case depart, Case arrivee, int type, Difficulty diff){
        switch(type){
            case 1 : this.generation=new FullAleaLabyrinthe(lengthX,lengthY,depart,arrivee,diff.getProbabilityWall());
        }
        this.maze = new boolean[this.generation.getResult().length+2][this.generation.getResult()[0].length+2];
        for(int x=1; x<maze.length-1; x++){
            for(int y=1; y<maze[0].length-1;y++){
                    this.maze[x][y]=this.generation.getResult()[x-1][y-1];
            }
        }
        for(int x=0; x<this.maze.length;x++){
            this.maze[x][0]=true;
            this.maze[x][this.maze.length-1]=true;
        }
        for(int y=0; y<this.maze.length;y++){
            this.maze[0][y]=true;
            this.maze[this.maze[0].length-1][y]=true;
        }
        this.DEPART=depart;
        this.joueur=depart;
        this.ARRIVEE=arrivee;
        this.observers= new ArrayList<>();
        this.bestSteps=generation.getBestSteps();

    }
    public Labyrinthe(int lengthX, int lengthY, int type, Difficulty diff){
        Random rd = new Random();

        new Labyrinthe(lengthX,lengthY,new Case(rd.nextInt(lengthX),rd.nextInt(lengthY)),new Case(rd.nextInt(lengthX),rd.nextInt(lengthY)),type,diff);
    }
    public void move(Case c){
        this.joueur.setCoords(c.getX(),c.getY());
    }


    public String toStringTerminal(){
        String res="";
        for(int x=0; x<maze.length;x++){
            for(int y=0;y<maze[0].length;y++){
                if(!maze[x][y]){
                    if(DEPART.getX()==x && DEPART.getY()==y){
                        res+='D';
                    }else if(ARRIVEE.getX()==x && ARRIVEE.getY()==y){
                        res+='A';
                    }else if(joueur.getX()==x && joueur.getY()==y){
                    res+='P';
                    }else{
                        res+=" ";
                    }
                }else{
                    res+="■";
                }
            }res+='\n';
        }
        return res;
    }

    //Louis
    @Override
    public boolean movePlayer(int x, int y) {
        try {
            this.checkMove(x, y);
            this.joueur.setCoords(x,y);
            this.notifyObservers();
            return true;
        }catch (MoveException e){
            return false;
        }
    }

    /**
     * TODO
     * @param d
     * @return
     */
    @Override
    public boolean movePlayer(Direction d) {
        int x=this.joueur.getX();
        int y=this.joueur.getY();

        switch(d){
            case UP:
                return this.movePlayer(x+1,y);
            case DOWN:
                return this.movePlayer(x-1,y);
            case LEFT:
                return this.movePlayer(x,y-1);
            case RIGHT:
                return this.movePlayer(x,y+1);
            default:
                return false;
        }
    }

    //TODO : Voir si il est nécessaire de vérifier la proximité
    /**
     * Vérifie qu'une case soit : réelle, pas un mur, accessible (?)
//     * @param oldX Ligne de l'ancienne case
//     * @param oldY Colonne de l'ancienne case
     * @param newX
     * @param newY
     * @throws MoveException
     */
    public void checkMove(
//            int oldX, int oldY,
            int newX, int newY) throws MoveException {
        if(!this.validCoords(newX, newY)){
            throw new MoveException("Coordonnées invalides");
        }
        if(!this.isWall(newX, newY)){
            throw new MoveException("Déplacement dans un mur");
        }
//        if(
//        ( [ABS(oldX-newX>1]||[ABS(oldY-newY)>1] )
//        ){
//
//        }
    }

    public boolean validCoords(int x, int y){
        return x>=0 && x<maze.length && y>=0  && y<maze[0].length;
    }
    public boolean validCoords(int[] coords){
        return this.validCoords(coords[0],coords[1]);
    }

    @Override
    public boolean mazeOver() {
        return (this.getPlayerX()==this.ARRIVEE.getX()&&(this.getPlayerY()==this.ARRIVEE.getY()));
    }

    @Override
    public boolean[][] getMaze() {
        return this.maze;
    }

    @Override
    public int getPlayerX() {
        return this.joueur.getX();
    }

    @Override
    public int getPlayerY() {
        return this.joueur.getY();
    }

    public boolean isExit(int x, int y){
        return x==this.ARRIVEE.getX() && y==this.ARRIVEE.getY();
    }
    public boolean isExit(int[] coords){
        return this.isExit(coords[0],coords[1]);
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
    public boolean isWall(int[] coord){
        return this.maze[coord[0]][coord[1]];
    }

    public int[] getEntranceCoords(){
        return this.DEPART.getCoords();
    }
    public int[] getExitCoords(){
        return this.ARRIVEE.getCoords();
    }

    public void setMaze(boolean[][] maze) {
        this.maze = maze;
    }

    @Override
    public void notifyObservers() {
         for(Vue v : observers){
             v.update();
         }
    }
    public boolean addObserver(Vue v){
        return this.observers.add(v);
    }
    public boolean removeObserver(Vue v){
        return this.observers.remove(v);
    }
}
