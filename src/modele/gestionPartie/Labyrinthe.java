package modele.gestionPartie;

import modele.generationLabyrinthe.Difficulty;
import modele.generationLabyrinthe.FullAleaLabyrinthe;
import modele.generationLabyrinthe.GenLabyrinthe;

public class Labyrinthe {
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
}
