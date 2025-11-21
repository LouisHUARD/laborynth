package controleur.maze;

import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;
import modele.gestionPartie.Labyrinthes.LabyrintheParfait;
import vue.maze.maze_canva.ClassicPerfectMazeCanva;

public class PerfectMazeController extends MazeController{

    private ClassicPerfectMazeCanva canva;
    private LabyrintheParfait modele;

    public PerfectMazeController(LabyrintheParfait modele) {
        super(modele);

        this.canva=new ClassicPerfectMazeCanva(modele);
    }
    public PerfectMazeController(LabyrintheParfait modele,int range){
        super(modele);
        canva=new ClassicPerfectMazeCanva(modele,range);
    }
    public ClassicPerfectMazeCanva getCanvas(){
        return this.canva;
    }
    public LabyrintheGenerique getModele(){
        return this.modele;
    }


}
