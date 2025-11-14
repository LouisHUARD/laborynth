package modele.gestionPartie;

import java.util.ArrayList;

public class LabyrintheParfait extends LabyrintheGenerique{
    /**
     * ReprÃ©sente les murs horizontaux dans le labyrinthe
     */
    private boolean[][] horizontalWalls;
    /**
     * ReprÃ©sente les murs verticaux dans le labyrinthe
     */
    private boolean[][] verticalWalls;

    public LabyrintheParfait() {

    }
    public LabyrintheParfait(boolean[][] horizontalWalls, boolean[][] verticalWalls) {
        this.horizontalWalls = horizontalWalls;
        this.verticalWalls = verticalWalls;
        observers= new ArrayList<>();
        this.player= new Case(1,1);
    }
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

    public boolean[][] getHorizontalWalls() {
        return horizontalWalls;
    }
    public boolean[][] getVerticalWalls() {
        return verticalWalls;
    }

}