package modele.gestionPartie.Labyrinthes;

import modele.generationLabyrinthe.parcours.ParcoursLargeur;
import modele.gestionJoueur.Medal;
import modele.gestionPartie.Case;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Direction;
import modele.gestionPartie.exceptions.MoveException;
import vue.VueLabyrintheGenerique;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public abstract class LabyrintheGenerique implements Serializable {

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
    protected Case ENTRANCE, EXIT;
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
     * @param oldLigne Colonne de la cellule
     * @param oldColonne Ligne de la cellule
     * @param newLigne Colonne de la destination
     * @param newColonne Ligne de la destination
     * @return True si le mouvement est passÃ©, false sinon
     */
    private boolean movePlayer(int oldLigne, int oldColonne, int newLigne, int newColonne) {
        try {
            this.checkMove(oldLigne,oldColonne,newLigne,newColonne);
            this.player.setCoords(newLigne,newColonne);
            this.pathTaken.add(new Case(newLigne,newColonne));
            this.notifyObserversMove(newLigne, newColonne);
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
     * Vérifie pour le déplacement qu'une case : existe, n'est pas un mur et est adjacente. Cette méthode permet, au mouvement du joueur, de savoir ce qui a empeché le mouvement
     * @param oldLigne Ligne de l'ancienne case
     * @param oldColonne Colonne de l'ancienne case
     * @param newLigne Ligne de la nouvelle case
     * @param newColonne Colonne de la nouvelle case
     * @throws MoveException Renseigne sur ce qui empêche le mouvement d'avoir lieu
     */
    public void checkMove(int oldLigne, int oldColonne, int newLigne, int newColonne) throws MoveException{
        if(!this.isWithinMaze(newLigne,newColonne)||!this.isWithinMaze(oldLigne,oldColonne)){
            throw new MoveException("Coordonnes invalides");
        }
        if(!this.isAdjacent(oldLigne,oldColonne,newLigne,newColonne)){
            throw new MoveException("Déplacement sur trop de cases");
        }
    };

    /**
     * Regarde simplement si le mouvement est possible, sans s'intéresser à la cause
     * @param oldLigne Ligne de l'ancienne case
     * @param oldColonne Colonne de l'ancienne case
     * @param newLigne Ligne de la nouvelle case
     * @param newColonne Colonne de la nouvelle case
     * @return True si le mouvement est possible
     */
    public boolean canMoveFromTo(int oldLigne, int oldColonne,int newLigne, int newColonne){
        try {
            checkMove(oldLigne,oldColonne,newLigne,newColonne);
            return true;
        }catch (MoveException e){
//            System.err.println(e.getMessage());
            return false;
        }
    };


    /**
     * DÃ©place uniquement selon la direction, pour Ã©viter d'avoir Ã  gerer un "saut" de cases
     * @param d Direction : UP,DOWN,LEFT,RIGHT
     * @return True si le mouvement est passÃ©, false sinon
     */
    public boolean movePlayer(Direction d) {
        int ligne=this.player.getLigne();
        int colonne=this.player.getColonne();

        switch(d){
            case UP:
                return this.movePlayer(ligne,colonne,ligne-1,colonne);
            case DOWN:
                return this.movePlayer(ligne,colonne,ligne+1,colonne);
            case LEFT:
                return this.movePlayer(ligne,colonne,ligne,colonne-1);
            case RIGHT:
                return this.movePlayer(ligne,colonne,ligne,colonne+1);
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
     * Vide le labyrinthe de ses murs
     */
    public abstract void flushMaze();

    /**
     * Remplis le labyrinthe de murs
     */
    public abstract void fillMaze();

    /**
     * Verifie si la case est la sortie
     * @param ligne Ligne de la case
     * @param colonne Colonne de la case
     * @return True si existe, false sinon
     */
    public boolean isExit(int ligne, int colonne){
        return this.EXIT.getLigne() == ligne && this.EXIT.getColonne() == colonne;
    }

    /**
     * Verifie si la case existe reellement
     * @param ligne Ligne de la case
     * @param colonne Colonne de la case
     * @return True si existe, false sinon
     */
    public boolean isWithinMaze(int ligne, int colonne){
        return (ligne>=0 && ligne<this.height) && (colonne>=0 && colonne<this.width);
    };

    public boolean isAdjacent(int ligne1, int colonne1, int ligne2, int colonne2){
        int decalage=Math.abs(ligne2-ligne1)+Math.abs(colonne2-colonne1);
        return (decalage == 1);
    }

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

    public void notifyObserversMove(int ligne, int colonne) {
        for(VueLabyrintheGenerique v : observers){
            v.updateMove(ligne,colonne,this);
        }
    }
    public void notifyObserversWin() {
        for(VueLabyrintheGenerique v : observers){
            v.updateWin(this);
        }
    }

    public abstract boolean isNull();

    public List<Case> getNeighbors(Case targetCell){
        int oldX=targetCell.getLigne();
        int oldY=targetCell.getColonne();
        int[][] coordVoisins={{oldX+1,oldY},{oldX-1,oldY},{oldX,oldY+1},{oldX,oldY-1}};
        List<Case> realNeighbors=new ArrayList<>();

        for (int[] coord:
                coordVoisins) {
            if(this.isWithinMaze(coord[0],coord[1])){
                realNeighbors.add(new Case(coord));
            }
        }
        return realNeighbors;
    }

    public List<Case> getEmptyNeighbors(Case targetCell){
        List<Case> realNeighbors=this.getNeighbors(targetCell);
        List<Case> notWallsNeigbors=new ArrayList<>();

        for (Case neighbor:
                realNeighbors) {
            if(this.canMoveFromTo(targetCell.getLigne(), targetCell.getColonne(), neighbor.getLigne(), neighbor.getColonne())){
                notWallsNeigbors.add(neighbor);
            }
        }
        return notWallsNeigbors;
    }

    public void setEXIT(Case EXIT) {
        this.EXIT = EXIT;
    }
}