package modele.gestionPartie;

import modele.gestionJoueur.Medal;
import vue.VueLabyrinthe;
import vue.VueLabyrintheGenerique;

import java.util.Observer;

public interface LabyrintheGenerique {

    /**
     *
     * @param d Direction : UP,DOWN,LEFT ou RIGHT
     * @return False si le mouvement n'est pas passe (mur, case inexistante), true sinon
     */
    public boolean movePlayer(Direction d);

    /**
     * Determine si le labyrinthe est termine
     * @return True si le labyrinthe est fini, false sinon
     */
    public boolean mazeOver();


    /**
     * Verifie si la case est un mur
     * @param x Ligne de la case
     * @param y Colonne de la case
     * @return True si mur, false sinon
     */
    public boolean isWall(int x, int y);

    public boolean setWall(int x, int y);

    /**
     * Réinitialise la structure du labyrinthe, affectant toutes ses cases à une valeur de booléen donnée.
     * @param value la valeur du booleen à affecter à toute case
     */
    public void flushMaze(boolean value);
    /**
     * Verifie si la case est la sortie
     * @param x Ligne de la case
     * @param y Colonne de la case
     * @return True si existe, false sinon
     */
    public boolean isExit(int x, int y);

    /**
     * Verifie si la case existe reellement
     * @param x Ligne de la case
     * @param y Colonne de la case
     * @return True si existe, false sinon
     */
    public boolean isWithinMaze(int x, int y);

    /**
     * Récupère la position du joueur sous la forme d'un couple de coordonnees (Case)
     * @return Case du joueur
     */
    public Case getPlayer();

    public Case getEntrance();
    public Case getExit();

    public Difficulty getDifficulty();
    public Medal getMedal();

    public int getWidth();
    public int getHeight();

    public void flushMaze();
    public int getSteps();

    /**
     * Utilise pour le MVC : permet de notifier l'interface graphique
     */
    boolean addObserver(VueLabyrintheGenerique o);
    boolean removeObserver(VueLabyrintheGenerique o);
    void notifyObserversMove(int x,int y);
    void notifyObserversWin();
}
