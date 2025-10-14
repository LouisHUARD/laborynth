package modele.gestionPartie;

import modele.Direction;
import modele.ModeleLabyrinthe;
import modele.generationLabyrinthe.Difficulty;
import modele.generationLabyrinthe.FullAleaLabyrinthe;
import modele.generationLabyrinthe.GenLabyrinthe;

public class Labyrinthe implements ModeleLabyrinthe {
    private boolean[][] maze;
    private int bestSteps;
    private GenLabyrinthe generation;
    private final Case DEPART, ARRIVEE;
    private Case joueur;
    private Difficulty difficulty;

    public Labyrinthe(int lengthX,int lengthY, Case depart, Case arrivee, int type, Difficulty diff){
        switch(type){
            case 1 : this.generation=new FullAleaLabyrinthe(lengthX,lengthY,depart,arrivee,diff.getProbabilityWall());
        }
        this.maze = new boolean[lengthX][lengthY];
        this.DEPART=depart;
        this.joueur=depart;
        this.ARRIVEE=arrivee;

    }
    public void move(Case c){
        this.joueur.setCoords(c.getX(),c.getY());
    }


    public String toStringTerminal(){
        String res="";
        for(int x=0; x<maze.length;x++){
            for(int y=0;y<maze[0].length;y++){
                if(maze[x][y]==false){
                    if(joueur.getX()==x && joueur.getY()==y){
                        res+='P';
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

    //Louis
    @Override
    public boolean movePlayer(int x, int y) {
        if(maze[x][y]){
            return false;
        }else{
            this.joueur.setCoords(x,y);
            this.notifyObservers();
            return true;
        }
    }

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

    @Override
    public boolean mazeOver() {
        return false;
    }

    @Override
    public boolean[][] getMaze() {
        return new boolean[0][];
    }

    @Override
    public int getPlayerX() {
        return this.joueur.getX();
    }

    @Override
    public int getPlayerY() {
        return this.joueur.getY();
    }
}
