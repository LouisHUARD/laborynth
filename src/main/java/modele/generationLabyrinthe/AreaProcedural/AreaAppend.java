package modele.generationLabyrinthe.AreaProcedural;

import modele.generationLabyrinthe.AreaProceduralLabyrinth;
import modele.gestionPartie.Case;

public abstract class AreaAppend extends AreaProceduralLabyrinth{
    private AreaProceduralLabyrinth lab;

    public AreaAppend(AreaProceduralLabyrinth lab, Area a, Case topLeftPoint){
        super(lab.getResult(),lab.getSpaces());
        this.insert(a,topLeftPoint);
    }

    private void insert(Area a, Case point){
        for(int i = point.getX(); i<a.getDimX(); i++){
            for(int j = point.getY(); j<a.getDimY(); j++ ){
                this.getResult()[i][j]=a.getData()[i-point.getX()][j-point.getY()];
                this.getSpaces()[i][j]=true;
            }
        }
    }
}
