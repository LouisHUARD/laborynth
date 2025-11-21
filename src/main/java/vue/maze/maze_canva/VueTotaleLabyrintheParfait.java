package vue.maze.maze_canva;

public class VueTotaleLabyrintheParfait extends VuePartieLabyrintheParfait{
    public VueTotaleLabyrintheParfait(){
        super();
        this.controller.getCanvas().setViewToTotalMaze();
    }
}
