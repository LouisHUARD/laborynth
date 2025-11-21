package controleur.maze;

import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;
import modele.gestionPartie.Labyrinthes.LabyrintheParfait;
import vue.maze.maze_canva.ClassicPerfectMazeCanva;

public class PerfectMazeController extends MazeController{

    private ClassicPerfectMazeCanva canva;
    private LabyrintheParfait modele;

    public PerfectMazeController(LabyrintheParfait modele) {
        super(modele);

        this.canva=new ClassicPerfectMazeCanva(modele,600,600);
    }
    public ClassicPerfectMazeCanva getCanvas(){
        return this.canva;
    }
    public LabyrintheGenerique getModele(){
        return this.modele;
    }


}
