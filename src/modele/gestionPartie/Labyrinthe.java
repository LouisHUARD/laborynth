package modele.gestionPartie;
public class Labyrinthe {
    private boolean[][] maze;
    private int bestSteps;

    private final Case DEPART, ARRIVEE;
    private Case joueur;

    public Labyrinthe(int lengthX,int lengthY, Case depart, Case arrivee){
        this.maze = new boolean[lengthX][lengthY];
        this.DEPART=depart;
        this.joueur=depart;
        this.ARRIVEE=arrivee;

    }
    public move(Case c){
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
