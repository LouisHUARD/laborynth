package modele.gestionPartie.Labyrinthes;

import modele.gestionJoueur.Medal;
import modele.gestionPartie.Case;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Direction;
import modele.gestionPartie.exceptions.MoveException;
import vue.VueLabyrintheGenerique;

public class LabyrintheNull extends LabyrintheGenerique {
    public LabyrintheNull() {
        super();
    }

    @Override
    public void figureOutBestSteps() {}

    @Override
    public boolean checkMove(int oldLigne, int oldColonne, int newLigne, int newColonne) throws MoveException {
        return false;
    }

    @Override
    public boolean canMoveFromTo(int oldLigne, int oldColonne, int newLigne, int newColonne) {return false;}

    @Override
    public boolean movePlayer(Direction d) {
        return false;
    }

    @Override
    public boolean mazeOver() {
        return false;
    }

    @Override
    public void flushMaze() {

    }

    @Override
    public void fillMaze() {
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
    public Case getPlayer() {
        return null;
    }

    @Override
    public Case getEntrance() {
        return null;
    }

    @Override
    public Case getExit() {
        return null;
    }


    @Override
    public Difficulty getDifficulty() {
        return null;
    }
    @Override
    public Medal getMedal() {
        return null;
    }

    @Override
    public int getWidth() {
        return 0;
    }

    @Override
    public int getHeight() {
        return 0;
    }


    @Override
    public int getSteps() {
        return 0;
    }

    @Override
    public boolean addObserver(VueLabyrintheGenerique o) {
        return false;
    }

    @Override
    public boolean removeObserver(VueLabyrintheGenerique o) {
        return false;
    }

    @Override
    public void notifyObserversMove(int x, int y) {

    }


    @Override
    public void notifyObserversWin() {

    }

    @Override
    public boolean isNull() {
        return true;
    }


}
