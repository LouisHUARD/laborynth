package modele.generationLabyrinthe.AreaProcedural;

import java.util.ArrayList;

public abstract class Area {
    private final ArrayList<boolean[][]> coll;
    private final int DIM_X;
    private final int DIM_Y;
    private boolean[][] data;

    public Area(){

    }
    public int getDimX(){return this.DIM_X;}
    public int getDimY(){return this.DIM_Y;}
    public boolean[][] getData(){return this.data;}
}
