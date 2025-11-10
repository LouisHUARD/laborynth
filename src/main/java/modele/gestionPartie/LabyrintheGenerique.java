package modele.gestionPartie;

import modele.generationLabyrinthe.parcours.ParcoursLargeur;
import modele.gestionJoueur.Medal;
import modele.gestionPartie.exceptions.MoveException;
import vue.VueLabyrintheGenerique;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public abstract class LabyrintheGenerique {

    /**
     * La largeur du labyrinthe, cond correspond au nombre de colonnes, le y
     */
    protected int width;
    /**
     * La hauteur du labyrinthe, donc correspond au nombre de lignes, le x
     */
    protected int height;
    /**
     * Les positions de l'entrÃ©e et de la sortie. Il faut atteindre la sortie pour finir le labyrinthe.
     */
    protected final Case ENTRANCE, EXIT;
    /**
     * CoordonnÃ©es de la position du joueur.
     */
    protected Case player;
    /**
     * La difficultÃ© du labyrinthe.
     */
    protected Difficulty difficulty;
    /**
     * Un des chemins optimaux existant pour le labyrinthe.
     */
    protected ArrayList<Case> oneBestPath;
    /**
     * CoordonnÃ©es des cases empruntÃ©es par le joueur.
     */
    protected Queue<Case> pathTaken;
    /**
     * La mÃ©daille obtenue par le joueur Ã  l'arrivÃ©e. Initialement mise Ã  GOLD.
     */
    protected Medal medal;
    /**
     * Ensemble des vues associÃ©es au labyrinthe
     */
    protected ArrayList<VueLabyrintheGenerique> observers;

    /**
     *
     * @param ENTRANCE Case de dÃ©part
     * @param EXIT Case d'arrivÃ©e
     * @param player Case initiale du joueur, souvent l'entrÃ©e.
     * @param difficulty La difficultÃ© du labyrinthe, qui permet d
     */
    protected LabyrintheGenerique(int width,int height,Case ENTRANCE, Case EXIT, Case player, Difficulty difficulty) {
        this.width = width;
        this.height = height;
        this.ENTRANCE = ENTRANCE;
        this.EXIT = EXIT;
        this.player = player;
        this.medal=Medal.GOLD;
        this.difficulty = difficulty;
        this.pathTaken = new LinkedList<>();
        this.observers = new ArrayList<>();
    }

    protected LabyrintheGenerique(){
        ENTRANCE = null;
        EXIT = null;
    }

    //Getters
    public Medal getMedal(){
        return this.medal;
    }
    public int getWidth(){
        return this.width;
    }
    public int getHeight(){
        return this.height;
    }
    public Case getPlayer(){
        return this.player;
    }
    public Case getEntrance(){
        return this.ENTRANCE;
    }
    public Case getExit(){
        return this.EXIT;
    }
    public Difficulty getDifficulty(){
        return this.difficulty;
    }

    public void figureOutBestSteps(){
        ParcoursLargeur pl =  new ParcoursLargeur(this,ENTRANCE);
        this.oneBestPath=pl.getPathFromStart(this.getExit());
    }

    public void attributeMedal(){
        if(mazeOver()){
            if(this.medal.equals(Medal.GOLD)) {
                this.figureOutBestSteps();
                if (this.pathTaken.size() > this.oneBestPath.size()) {
                    this.medal = Medal.SILVER;
                }

                Queue<Case> tracesLeft= new LinkedList<>(this.pathTaken);
                Case pickCase=tracesLeft.poll();
                Queue<Case> controlStepBack= new LinkedList<>();

                while(!tracesLeft.isEmpty()&&!controlStepBack.contains(pickCase)){
                    controlStepBack.add(pickCase);
                    pickCase=tracesLeft.poll();
                }
                if(!tracesLeft.isEmpty()){this.medal=Medal.BRONZE;}

            }
        }
    }

    /**
     * Modifie les coordonnes de la case du joueur, en s'assurant que la nouvelle case n'est pas un mur et existe.
     * @param oldX Colonne de la cellule
     * @param oldY Ligne de la cellule
     * @param newX Colonne de la destination
     * @param newY Ligne de la destination
     * @return True si le mouvement est passÃ©, false sinon
     */
    private boolean movePlayer(int oldX, int oldY, int newX, int newY) {
        try {
            this.checkMove(oldX,oldY,newX,newY);
            this.player.setCoords(newX,newY);
            this.pathTaken.add(new Case(newX,newY));
            this.notifyObserversMove(newX, newY);
            if(mazeOver()){
                this.attributeMedal();
                this.notifyObserversWin();
            }
            return true;
        }catch (MoveException e){
            System.out.println(e.getMessage());
            return false;

        }
    }

    /**
     * VÃ©rifie qu'une case soit : rÃ©elle, pas un mur, accessible (?)
     * @param oldX Ligne de l'ancienne case
     * @param oldY Colonne de l'ancienne case
     * @param newX
     * @param newY
     * @throws MoveException
     */
    public void checkMove(int oldX, int oldY, int newX, int newY) throws MoveException {
        if (!this.isWithinMaze(newX, newY)) {
            throw new MoveException("CoordonnÃ©es invalides");
        }
        if (this.isWall(oldX,oldY,newX,newY)) {
            throw new MoveException("DÃ©placement dans un mur");
        }
    }


    /**
     * DÃ©place uniquement selon la direction, pour Ã©viter d'avoir Ã  gerer un "saut" de cases
     * @param d Direction : UP,DOWN,LEFT,RIGHT
     * @return True si le mouvement est passÃ©, false sinon
     */
    public boolean movePlayer(Direction d) {
        int x=this.player.getX();
        int y=this.player.getY();

        switch(d){
            case UP:
                return this.movePlayer(x,y,x-1,y);
            case DOWN:
                return this.movePlayer(x,y,x+1,y);
            case LEFT:
                return this.movePlayer(x,y,x,y-1);
            case RIGHT:
                return this.movePlayer(x,y,x,y+1);
            default:
                return false;
        }
    }

    /**
     * Determine si le labyrinthe est termine
     * @return True si le labyrinthe est fini, false sinon
     */
    public boolean mazeOver(){
        return this.player.equals(this.EXIT);
    };


    /**
     * Verifie si la case est un mur
     * @param x1 Ligne de la case initiale
     * @param y1 Colonne de la case initiale
     * @param x2 Ligne de la case destination
     * @param y2 Colonne de la case destination
     * @return True si mur, false sinon
     */
    public abstract boolean isWall(int x1, int y1, int x2, int y2);

    public abstract boolean setWall(int x1, int y1, int x2, int y2);

    /**
     * RÃ©initialise la structure du labyrinthe, affectant toutes ses cases Ã  une valeur de boolÃ©en donnÃ©e.
     * @param fill true signifie que le tableau sera rempli de murs, false si on veut avoir un labyrinthe vide
     */
    public abstract void flushMaze(boolean fill);

    /**
     * Verifie si la case est la sortie
     * @param x Ligne de la case
     * @param y Colonne de la case
     * @return True si existe, false sinon
     */
    public boolean isExit(int x, int y){
        return this.EXIT.getX() == x && this.EXIT.getY() == y;
    }

    /**
     * Verifie si la case existe reellement
     * @param x Ligne de la case
     * @param y Colonne de la case
     * @return True si existe, false sinon
     */
    public boolean isWithinMaze(int x, int y){
        return (x>0 && x<this.height) && (y>0 && y<this.height);
    };

    /**
     * Retourne le nombre de "pas" faits par le joueur
     * @return Le nombre de pas
     */
    public int getSteps(){
        return this.pathTaken.size();
    }

    public int getBestSteps(){return this.oneBestPath.size();}

    /**
     * Utilise pour le MVC : permet de notifier l'interface graphique
     */
    public boolean addObserver(VueLabyrintheGenerique o){
        return this.observers.add(o);
    }
    public boolean removeObserver(VueLabyrintheGenerique o){
        return this.observers.remove(o);
    }

    public void notifyObserversMove(int x, int y) {
        for(VueLabyrintheGenerique v : observers){
            v.updateMove(x,y,this);
        }
    }
    public void notifyObserversWin() {
        for(VueLabyrintheGenerique v : observers){
            v.updateWin(this);
        }
    }

    public abstract boolean isNull();

}