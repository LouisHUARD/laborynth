package modele.generationLabyrinthe.parcours;

import modele.generationLabyrinthe.exceptions.UnreachablePlaceException;
import modele.gestionPartie.Case;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class ParcoursLargeur {
    /**
     * Permet de connaître à quelle distance telle case est par rapport à l'entrée.
     * L'entrée est marquée à 0, les cases inaccessibles et les murs à -1.
     */
    int[][] distances;
    LabyrintheGenerique labyrinthe;
    int rows,cols;


    public ParcoursLargeur(LabyrintheGenerique lab, Case depart) {
        this.labyrinthe = lab;
        rows=lab.getHeight();
        cols=lab.getWidth();
        computeBFS();
    }

    /**
     *
     * @return un int[][] des distances de chaque cellule
     */
    public int [][] getDistances() {
        return distances;
    }

    /**
     *
     * @param i Ligne de la cellule
     * @param j Colonne de la Cellule
     * @return la distance en nombre de pas du chemin départ → Case(i, j).
     */
    public int getDistance(int i, int j) {
        return distances[i][j];
    }
    public int getDistance(Case c){return getDistance(c.getLigne(), c.getColonne());}

    /**
     *
     * @param c la case testée
     * @return True si la case est accessible depuis le départ.
     */
    public boolean isCaseReachable(Case c){
        return getDistance(c)!=-1;
    }
//    public boolean isInBounds(int x, int y){
//        return x>=0 && y>=0 && x<rows && y<cols;
//    }

    /**
     *
     * @param arrivee la case d'arrivée du chemin à trouver
     * @return une ArrayList du plus court chemin départ → arrivée, une exception UnreachablePlaceException en cas de case non accessible.
     *
     */
    public ArrayList<Case> getPathFromStart(Case arrivee){
        if(!isCaseReachable(arrivee)){
            throw new UnreachablePlaceException("No path can exist to reach this case.");
        }
        ArrayList<Case> path = new ArrayList<>();
        Queue<Case> queue = new LinkedList<>();
        queue.add(arrivee);
        path.add(arrivee);

        while (!queue.isEmpty()) {
            Case current = queue.poll();
            int currentDist = distances[current.getLigne()][current.getColonne()];
            if (currentDist == 0) break;
            for (Case neighbor : getNeighbors(current)) {
                if (distances[neighbor.getLigne()][neighbor.getColonne()] == currentDist - 1) {
                    path.add(neighbor);
                    queue.add(neighbor);
                    break;
                }
            }
        }
        ArrayList<Case> result = new ArrayList<>();
        for (int i = path.size() - 1; i >= 0; i--) {
            result.add(path.get(i));
        }

        return result;
    }

    /**
     *
     * @param c la case dont nous cherchons ses voisins.
     * @return une liste de Case correspondant aux cases accessibles directement par la Case c.
     */
    public ArrayList<Case> getNeighbors(Case c){
        ArrayList<Case> neighbors=new ArrayList<>();
        int x=c.getLigne();
        int y=c.getColonne();
        int[][] neighborCoords=new int[][]{{x,y+1},{x+1,y+1},{x,y-1},{x-1,y}};

        for(int[] coord:neighborCoords){
            if((labyrinthe.isWithinMaze(coord[0],coord[1]))&&(!labyrinthe.isWall(x,y,coord[0],coord[1]))){
                neighbors.add(new Case(coord[0],coord[1]));
            }
        }
        return neighbors;
    }

    /**
     * Applique l'algorithme de parcours en largeur, en partant du
     */
    public void computeBFS(){
        Case depart=new Case(labyrinthe.getEntrance().getLigne(),labyrinthe.getEntrance().getColonne());
        Case arrivee=new Case(labyrinthe.getExit().getLigne(),labyrinthe.getExit().getColonne());
        distances=new int[rows][cols];

        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                distances[i][j]=-1;
            }
        }
        if (!labyrinthe.isWithinMaze(depart.getLigne(), depart.getColonne())) {
            throw new IllegalArgumentException("Depart hors bornes: " + depart);
        }
//        if (getMaze()[depart.getX()][depart.getY()]) {
        if(labyrinthe.isWall(depart.getLigne(),depart.getColonne(),depart.getLigne(),depart.getColonne())){
            throw new IllegalArgumentException("Depart est un mur: " + depart);
        }
        if(this.getNeighbors(depart).isEmpty()){
            throw new IllegalArgumentException("Depart est entoure de murs : " + depart);
        }
        distances[depart.getLigne()][depart.getColonne()]=0;

        Queue<Case> queue = new LinkedList<>();
        queue.add(depart);
        ArrayList<Case> neighs=new ArrayList<>();
        while (!queue.isEmpty()) {
            Case c = queue.poll();
            neighs=getNeighbors(c);
            for (Case n : neighs) {
                if(distances[n.getLigne()][n.getColonne()]==-1){
                    distances[n.getLigne()][n.getColonne()]=distances[c.getLigne()][c.getColonne()]+1;
                    queue.add(n);
                }
            }
        }
    }

//    public boolean[][] getMaze(){
//        boolean[][] maze=new boolean[rows][cols];
//        for(int i=0;i<rows;i++){
//            for(int j=0;j<cols;j++){
//                maze[i][j]= labyrinthe.isWall(i,j);
//            }
//        }
//        return maze;
//    }

}
