package modele.gestionPartie;

public class LabyrintheParfait extends LabyrintheGenerique{
    /**
     * ReprÃ©sente les murs horizontaux dans le labyrinthe
     */
    private boolean[][] horizontalWalls;
    /**
     * ReprÃ©sente les murs verticaux dans le labyrinthe
     */
    private boolean[][] verticalWalls;


    @Override
    public boolean isWall(int x1, int y1, int x2, int y2) {
        return false;
    }

    @Override
    public boolean setWall(int x1, int y1, int x2, int y2) {
        return false;
    }

    @Override
    public void flushMaze(boolean fill) {
        this.horizontalWalls=new boolean[super.getHeight()][super.getWidth()];
        this.verticalWalls=new boolean[super.getHeight()][super.getWidth()];
    }

    @Override
    public boolean isNull() {
        return false;
    }
}