package modele.generationLabyrinthe;

import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Direction;
import modele.gestionPartie.LabyrintheGenerique;

public class LabyrintheNull implements LabyrintheGenerique {

    @Override
    public boolean movePlayer(Direction d) {
        return false;
    }

    @Override
    public boolean mazeOver() {
        return false;
    }

    @Override
    public boolean isWall(int x, int y) {
        return false;
    }

    @Override
    public boolean isExit(int x, int y) {
        return false;
    }

    @Override
    public boolean isWithinMaze(int x, int y) {
        return false;
    }

    @Override
    public int getPlayerX() {
        return 0;
    }

    @Override
    public int getPlayerY() {
        return 0;
    }

    @Override
    public int getExitX() {
        return 0;
    }

    @Override
    public int getExitY() {
        return 0;
    }

    @Override
    public int getEntranceX() {
        return 0;
    }

    @Override
    public int getEntranceY() {
        return 0;
    }

    @Override
    public Difficulty getDifficulty() {
        return null;
    }

    @Override
    public void notifyObserversMove() {

    }

    @Override
    public void notifyObserversWin() {

    }
}
