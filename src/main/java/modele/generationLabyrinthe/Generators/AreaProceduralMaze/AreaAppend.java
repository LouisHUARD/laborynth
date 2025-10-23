//package modele.generationLabyrinthe.AreaProceduralMaze;
//
//import modele.gestionPartie.Case;
//
//public abstract class AreaAppend extends AreaProceduralGenerator {
//    private AreaProceduralGenerator lab;
//
//    public AreaAppend(AreaProceduralGenerator lab, Area a, Case topLeftPoint){
//        super(lab.getResult(),lab.getSpaces());
//        this.insert(a,topLeftPoint);
//    }
//
//    private void insert(Area a, Case point){
//        for(int i = point.getX(); i<a.getDimX(); i++){
//            for(int j = point.getY(); j<a.getDimY(); j++ ){
//                this.getResult()[i][j]=a.getData()[i-point.getX()][j-point.getY()];
//                this.getSpaces()[i][j]=true;
//            }
//        }
//    }
//}
