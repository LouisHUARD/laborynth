package modele;

public interface ModeleLabyrinthe {

    //public boolean movePlayer(int x,int y);
    public boolean movePlayer(Direction d);

    public boolean mazeOver();

    //Récupération d'infos
    public boolean[][] getMaze();
    public int getPlayerX();
    public int getPlayerY();

    void notifyObservers();
}
