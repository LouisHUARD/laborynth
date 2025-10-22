package modele.generationLabyrinthe.parcours;

import modele.generationLabyrinthe.exceptions.UnreachablePlaceException;
import modele.gestionPartie.Case;
import modele.gestionPartie.Labyrinthe;
import modele.generationLabyrinthe.LabyrintheRectangle;
import modele.gestionPartie.LabyrintheGenerique;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import java.util.stream.Collectors;

public class ParcoursLargeur {
    int[][] distances;
    LabyrintheGenerique labyrinthe;
    boolean[][] maze;
    int rows,cols;


    public ParcoursLargeur(LabyrintheGenerique lab, Case depart) {
        this.labyrinthe = lab;
        maze=getMaze();
        rows=lab.getWidth();
        cols=lab.getHeight();
        computeBFS();
    }

    public void setDistanceValue(Case c, int value){
        if (!isInBounds(c.getX(),c.getY())) throw new IndexOutOfBoundsException(c.toString());
        this.distances[c.getX()][c.getY()]=value;
    }
    public void setNeighborsValue(int x, int y, int value){

        int newValue = distances[x][y]+1;
        ArrayList<Case> neigh=getNeighbors(new Case(x,y));
        for(Case v : neigh){
            if(distances[v.getX()][v.getY()]>newValue||distances[v.getX()][v.getY()]==-1){
                distances[v.getX()][v.getY()]=newValue;
            }
        }
    }


    public int [][] getDistances() {
        return distances;
    }
    public int getDistance(int i, int j) {
        return distances[i][j];
    }
    public int getDistance(Case c){return getDistance(c.getX(), c.getY());}
    public boolean isCaseReachable(Case c){
        return getDistance(c)!=-1;
    }
    public boolean isInBounds(int x, int y){
        return x>=0 && y>=0 && x<rows && y<cols;
    }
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
            int currentDist = distances[current.getX()][current.getY()];
            if (currentDist == 0) break;
            for (Case neighbor : getNeighbors(current)) {
                if (distances[neighbor.getX()][neighbor.getY()] == currentDist - 1) {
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
    public ArrayList<Case> getNeighbors(Case c){
        ArrayList<Case> neighbors=new ArrayList<>();

        int[] limits = new int[]{0};

        if(isInBounds(c.getX(),c.getY()+1)&& !getMaze()[c.getX()][c.getY()+1]){neighbors.add(new Case(c.getX(),c.getY()+1));}
        if(isInBounds(c.getX()+1,c.getY())&& !getMaze()[c.getX()+1][c.getY()]){neighbors.add(new Case(c.getX()+1,c.getY()));}
        if(isInBounds(c.getX(),c.getY()-1)&& !getMaze()[c.getX()][c.getY()-1]){neighbors.add(new Case(c.getX(),c.getY()-1));}
        if(isInBounds(c.getX()-1,c.getY())&& !getMaze()[c.getX()-1][c.getY()]){neighbors.add(new Case(c.getX()-1,c.getY()));}


        return neighbors;
    }
    public void computeBFS(){
        Case depart=new Case(labyrinthe.getEntrance().getX(),labyrinthe.getEntrance().getY());
        Case arrivee=new Case(labyrinthe.getExit().getX(),labyrinthe.getExit().getY());
        distances=new int[rows][cols];

        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                distances[i][j]=-1;
            }
        }
        if (!isInBounds(depart.getX(),depart.getY())) {
            throw new IllegalArgumentException("Depart hors bornes: " + depart);
        }
        if (getMaze()[depart.getX()][depart.getY()]) {
            throw new IllegalArgumentException("Depart est un mur: " + depart);
        }
        distances[depart.getX()][depart.getY()]=0;

        Queue<Case> queue = new LinkedList<>();
        queue.add(depart);
        ArrayList<Case> neighs=new ArrayList<>();
        while (!queue.isEmpty()) {
            Case c = queue.poll();
            neighs=getNeighbors(c);
            for (Case n : neighs) {
                if(distances[n.getX()][n.getY()]==-1){
                    distances[n.getX()][n.getY()]=distances[c.getX()][c.getY()]+1;
                    queue.add(n);
                }
            }
        }
    }
    public boolean[][] getMaze(){
        boolean[][] maze=new boolean[rows][cols];
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                maze[i][j]= labyrinthe.isWall(i,j);
            }
        }
        return maze;
    }

}
