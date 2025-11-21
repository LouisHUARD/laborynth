package modele.generationLabyrinthe.parcours;

import modele.generationLabyrinthe.exceptions.UnreachablePlaceException;
import modele.gestionPartie.Case;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;

import java.util.*;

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
            for (Case neighbor : labyrinthe.getNeighbors(current)) {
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
//        if(labyrinthe.isWall(depart.getLigne(),depart.getColonne(),depart.getLigne(),depart.getColonne())){
//            throw new IllegalArgumentException("Depart est un mur: " + depart);
//        } TODO Méthode entranceAndWallAreCorrect() ?
        if(labyrinthe.getEmptyNeighbors(depart).isEmpty()){
            throw new IllegalArgumentException("Depart est entoure de murs : " + depart);
        }
        distances[depart.getLigne()][depart.getColonne()]=0;

        Queue<Case> queue = new LinkedList<>();
        queue.add(depart);
        List<Case> neighs;
        while (!queue.isEmpty()) {
            Case c = queue.poll();
            neighs=labyrinthe.getEmptyNeighbors(c);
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

    public Case getADistantCell(int minDistance){
        List<Case> potentialDistantCells=new ArrayList<>();
        for(int x=0; x<this.distances.length;x++){
            for(int y=0; y<this.distances[0].length;y++){
                if(this.distances[x][y]>=minDistance){
                    potentialDistantCells.add(new Case(x,y));
                }
            }
        }
        if(potentialDistantCells.isEmpty()){
            return null;
        }
        return potentialDistantCells.get(new Random().nextInt(potentialDistantCells.size()));
    }

}
