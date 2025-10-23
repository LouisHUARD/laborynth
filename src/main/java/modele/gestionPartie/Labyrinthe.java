package modele.gestionPartie;

//import modele.generationLabyrinthe.algoGene.FullAleaLabyrinthe;
//import modele.generationLabyrinthe.algoGene.GenLabyrinthe;
import modele.generationLabyrinthe.LabyrintheRectangle;
import modele.generationLabyrinthe.parcours.ParcoursLargeur;
import modele.gestionJoueur.Medal;
import modele.gestionPartie.exceptions.MoveException;
import vue.VueLabyrinthe;
import vue.VueLabyrintheGenerique;

import java.util.*;

public class Labyrinthe implements LabyrintheGenerique {
    private boolean[][] maze;

//    private GenLabyrinthe generation;
    private final Case DEPART, ARRIVEE;
    private Case joueur;
    private Difficulty difficulty;
    private ArrayList<VueLabyrintheGenerique> observers;

    private ArrayList<Case> oneBestPath;
    private Queue<Case> pathTaken;
    private Medal medal;
    private int bestSteps; //à enlever lorsque getPathFromStart fonctionnera bien
    /**
     *
     * @param maze Structure du labyrinthe : un true equivaut a un mur
     * @param DEPART Case de depart
     * @param ARRIVEE Case d'arrivee
     * @param joueur Case initiale du joueur, donc l'entree
     * @param difficulty Difficulte du labyrinthe
     * @param observers Liste des vues abonnées au labyrinthe
     */
    public Labyrinthe(boolean[][] maze, Case DEPART, Case ARRIVEE, Case joueur, Difficulty difficulty, ArrayList<VueLabyrintheGenerique> observers) {
        this.maze = maze;
        this.DEPART = DEPART;
        this.ARRIVEE = ARRIVEE;
        this.joueur = joueur;
        this.difficulty = difficulty;
        this.observers = observers;
        this.medal=Medal.GOLD;
        this.pathTaken = new LinkedList<>();
//        ParcoursLargeur pl =  new ParcoursLargeur(this,DEPART);
//        this.bestSteps = pl.getDistance(ARRIVEE);
        //this.oneBestPath = pl.getPathFromStart(ARRIVEE);
    }

    /**
     * Constructeur basique qui fournit un labyrinthe sans murs
     * @param height Hauteur du labyrinthe, soit le nombre de lignes.
     * @param width Largeur du labyrinthe, soit le nombre de colonnes.
     * @param xEnt Ligne de l'entrée
     * @param yEnt Colonne de l'entrée
     * @param xExi Ligne de la sortie
     * @param yExi Colonne de la sortie
     * @param difficulty Difficulté du labyrinthe
     */
    public Labyrinthe(int height, int width, int xEnt, int yEnt, int xExi, int yExi, Difficulty difficulty){
        this.maze=new boolean[height][width];//Par défaut tout est à false

        this.DEPART=new Case(xEnt,yEnt);
        this.ARRIVEE=new Case(xExi,yExi);
        this.joueur=new Case(xEnt,yEnt);
        this.difficulty=difficulty;

        this.observers=new ArrayList<>();
        this.medal=Medal.GOLD;
        this.pathTaken = new LinkedList<>();
//        ParcoursLargeur pl =  new ParcoursLargeur(this,DEPART);
//        this.oneBestPath = pl.getPathFromStart(ARRIVEE);
    }


    /**
     * Fournit une instance de labyrinthe avec un labyrinthe.
     * @param height Hauteur du labyrinthe, soit le nombre de lignes.
     * @param width Largeur du labyrinthe, soit le nombre de colonnes.
     * @param difficulty Difficulté du labyrinthe
     */
    public Labyrinthe(int height, int width, Difficulty difficulty){
        this(new boolean[height][width],new Case(0,0),new Case(height-1,width-1),new Case(0,0),difficulty,new ArrayList<VueLabyrintheGenerique>());
    }
    public Labyrinthe(int height, int width, Case depart,Difficulty difficulty){
        this(height, width,depart.getX(),depart.getY(),Case.pickOtherRandomCase(depart,height,width).getX(),Case.pickOtherRandomCase(depart,height,width).getY(),difficulty);
    }


    public void figureOutBestSteps(){
        ParcoursLargeur pl =  new ParcoursLargeur(this,DEPART);
        this.oneBestPath=pl.getPathFromStart(this.getExit());
        this.bestSteps=this.oneBestPath.size();
    }



    public boolean[][] getMaze() {
        return this.maze;
    }
    @Override
    public void flushMaze(boolean value){
        for(boolean[] row : maze){
            Arrays.fill(row,value);
        }
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    @Override
    public int getWidth() {
        return this.maze[0].length;
    }

    @Override
    public int getHeight() {
        return this.maze.length;
    }

    public String toStringTerminal(){
        String res="";
        for(int x=0; x<maze.length;x++){
            for(int y=0;y<maze[0].length;y++){
                if(!maze[x][y]){
                    if(joueur.getX()==x && joueur.getY()==y){
                        res+='P';
                    }else if(ARRIVEE.getX()==x && ARRIVEE.getY()==y){
                        res+='A';
                    }else if(DEPART.getX()==x && DEPART.getY()==y){
                        res+='D';
                    }else{
                        res+=" ";
                    }
                }else{
                    res+="X";
                }
            }res+='\n';
        }
        return res;
    }

    public void move(Case c){
        this.joueur.setCoords(c.getX(),c.getY());
    }
    //Louis

    /**
     * Modifie les coordonnes de la case du joueur, en s'assurant que la nouvelle case n'est pas un mur et existe.
     * @param x Ligne de la cellule
     * @param y Colonne de la cellule
     * @return True si le mouvement est passé, false sinon
     */
    private boolean movePlayer(int x, int y) {
        try {
            this.checkMove(x, y);
            this.joueur.setCoords(x,y);
            Case target = new Case(x,y);
            if(this.medal.equals(Medal.GOLD)&&pathTaken.contains(target)){this.medal=Medal.BRONZE;}
            this.pathTaken.add(new Case(x,y));
            this.notifyObserversMove();
            if(mazeOver()){
                this.notifyObserversWin();
            }
            return true;
        }catch (MoveException e){
            System.out.println(e.getMessage());
            return false;

        }
    }

    /**
     * Déplace uniquement selon la direction, pour éviter d'avoir à gerer un "saut" de cases
     * @param d Direction : UP,DOWN,LEFT,RIGHT
     * @return True si le mouvement est passé, false sinon
     */
    @Override
    public boolean movePlayer(Direction d) {
        int x=this.joueur.getX();
        int y=this.joueur.getY();

        switch(d){
            case UP:
                return this.movePlayer(x-1,y);
            case DOWN:
                return this.movePlayer(x+1,y);
            case LEFT:
                return this.movePlayer(x,y-1);
            case RIGHT:
                return this.movePlayer(x,y+1);
            default:
                return false;
        }
    }

    /**
     * Vérifie qu'une case soit : réelle, pas un mur, accessible (?)
     //     * @param oldX Ligne de l'ancienne case
     //     * @param oldY Colonne de l'ancienne case
     * @param newX
     * @param newY
     * @throws MoveException
     */
    public void checkMove(
//            int oldX, int oldY,
            int newX, int newY) throws MoveException {
        if(!this.isWithinMaze(newX, newY)){
            throw new MoveException("Coordonnées invalides");
        }
        if(this.isWall(newX, newY)){
            throw new MoveException("Déplacement dans un mur");
        }
//        if(
//        ( [ABS(oldX-newX>1]||[ABS(oldY-newY)>1] )
//        ){
//
//        }
    }

    @Override
    public boolean isWithinMaze(int x, int y){
        return x>=0 && x<maze.length && y>=0  && y<maze[0].length;
    }

    @Override
    public Case getPlayer() {
        return this.joueur;
    }



    @Override
    public boolean mazeOver() {
        return (this.getPlayer().getX()==this.ARRIVEE.getX()&&(this.getPlayer().getY()==this.ARRIVEE.getY()));
    }
    public boolean isExit(int x, int y){
        return x==this.ARRIVEE.getX() && y==this.ARRIVEE.getY();
    }
    public boolean isExit(Case c){return this.isExit(c.getX(),c.getY());}
    /**
     *
     * @param x Ligne de la cellule
     * @param y Colonne de la cellule
     * @return Si la cellule est un mur, alors return true
     */
    public boolean isWall(int x, int y){
        return this.maze[x][y];
    }

    @Override
    public boolean setWall(int x, int y) {
        if(!this.maze[x][y]) {
            this.maze[x][y] = true;
            return true;
        }else {
            return false;
        }
    }

    public boolean isWall(Case c){return this.isWall(c.getX(),c.getY());}

    @Override
    public Case getExit(){return this.ARRIVEE;}
    @Override
    public Case getEntrance(){return this.DEPART;}
    public int[] getExitCoords(){
        return this.ARRIVEE.getCoords();
    }

    public void attributeMedal(){
        if(mazeOver()){
            if(this.medal.equals(Medal.GOLD)) {
                ParcoursLargeur bfs = new ParcoursLargeur(this, DEPART);
                if (this.pathTaken.size() > bfs.getPathFromStart(ARRIVEE).size()) {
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
    public Medal getMedal(){
        return this.medal;
    }

    /*public ArrayList<Case> getOneBestPath() {
        return this.oneBestPath;
    }*/
    public int getBestSteps(){return this.bestSteps;}

    public void setMaze(boolean[][] maze) {
        this.maze = maze;
    }

    @Override
    public void notifyObserversMove() {
        for(VueLabyrintheGenerique v : observers){
            v.updateMove(this);
        }
    }
    public void notifyObserversWin() {
        for(VueLabyrintheGenerique v : observers){
            v.updateWin(this);
        }
    }

    public boolean addObserver(VueLabyrintheGenerique v){
        return this.observers.add(v);
    }
    public boolean removeObserver(VueLabyrintheGenerique v){
        return this.observers.remove(v);
    }

    public void flushMaze(){
        this.maze=null;
    }

    @Override
    public int getSteps() {
        return this.pathTaken.size();
    }

}
