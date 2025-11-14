//package modele.gestionPartie;
//
//import java.util.ArrayList;
//
//public class LabyrintheParfait extends LabyrintheGenerique{
//    /**
//     * ReprÃ©sente les murs horizontaux dans le labyrinthe
//     */
//    private boolean[][] horizontalWalls;
//    /**
//     * ReprÃ©sente les murs verticaux dans le labyrinthe
//     */
//    private boolean[][] verticalWalls;
//
//    public LabyrintheParfait() {
//
//    }
//    public LabyrintheParfait(boolean[][] horizontalWalls, boolean[][] verticalWalls) {
//        this.horizontalWalls = horizontalWalls;
//        this.verticalWalls = verticalWalls;
//        observers= new ArrayList<>();
//        this.player= new Case(1,1);
//    }
//
//    public LabyrintheParfait(int height, int width){
//        super(height,width);
//    }
//    @Override
//    public boolean isWall(int ligne1, int colonne1, int ligne2, int colonne2) {
//        if (!adjacent(ligne1, colonne1, ligne2, colonne2))
//            throw new RuntimeException();
//
//        if (!isWithinMaze(ligne1, colonne1) || !isWithinMaze(ligne2, colonne2)) {
//            return true;
//        }
//
//        if (colonne1 == colonne2) {
//            return horizontalWalls[Math.min(ligne1,ligne2)][colonne1];
//        }
//        if (ligne1 == ligne2) {
//            return verticalWalls[Math.min(colonne1,colonne2)][ligne1];
//        }
//        return true;
//    }
//    }
//
//    public void enleverMur(int ligne1, int colonne1, int ligne2, int colonne2){
//        if(ligne1>height||ligne2>height||colonne1>width||colonne2>width){return;}
//        if(ligne2-ligne1==0){
//            enleverMurVertical(ligne1,colonne1,colonne2);
//        }else if(colonne2-colonne1==0){
//            enleverMurHorizontal(colonne1,ligne1,ligne2);
//        }
//    }
//
//    private void enleverMurHorizontal(int colonne, int ligne1, int ligne2){
//        if((ligne2-ligne1==1)||(ligne1-ligne2==1)){
//            this.horizontalWalls[Integer.min(ligne1,ligne2)][colonne]=false;
//        }
//    }
//    private void enleverMurVertical(int ligne, int colonne1, int colonne2){
//        if((colonne2-colonne1==1)||(colonne1-colonne2==1)){
//            this.verticalWalls[Integer.min(colonne1,colonne2)][ligne]=false;
//
//        }
//    }
//
//    @Override
//    public boolean setWall(int x1, int y1, int x2, int y2) {
//        return false;
//    }
//
//    @Override
//    public void flushMaze(boolean fill) {
//        this.horizontalWalls=new boolean[super.getHeight()][super.getWidth()];
//        this.verticalWalls=new boolean[super.getHeight()][super.getWidth()];
//    }
//
//
//
//    @Override
//    public boolean isNull() {
//        return false;
//    }
//
//    public boolean[][] getHorizontalWalls() {
//        return horizontalWalls;
//    }
//    public boolean[][] getVerticalWalls() {
//        return verticalWalls;
//    }
//
//
//
//
//
//
//}