package modele.gestionPartie;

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

    //Récupération d'infos

    /**
     * Verifie si la case est un mur
     * @param x Ligne de la case
     * @param y Colonne de la case
     * @return True si mur, false sinon
     */
    public boolean isWall(int x, int y);

    public boolean setWall(int x, int y);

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
     * Retourne la ligne du joueur
     * @return Ligne du joueur
     */
    public int getPlayerX();

    /**
     * Retourne la colonne du joueur
     * @return Colonne du joueur
     */
    public int getPlayerY();

    public void setExit(int x, int y);
    public void setEntrance(int x, int y);
    public int getExitX();
    public int getExitY();
    public int getEntranceX();
    public int getEntranceY();
    public Difficulty getDifficulty();

    public int getWidth();
    public int getHeight();

    /**
     * Utilise pour le MVC : permet de notifier l'interface graphique
     */
    void notifyObserversMove();
    void notifyObserversWin();
}
