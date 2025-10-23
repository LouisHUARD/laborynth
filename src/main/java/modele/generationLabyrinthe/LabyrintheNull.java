package modele.generationLabyrinthe;

import game.GameController;
import modele.gestionJoueur.Medal;
import modele.gestionPartie.Case;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Direction;
import modele.gestionPartie.LabyrintheGenerique;
import vue.VueLabyrinthe;
import vue.VueLabyrintheGenerique;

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
    public boolean setWall(int x, int y) {
        return false;
    }

    @Override
    public void flushMaze(boolean value) {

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
    public void flushMaze() {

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


}
