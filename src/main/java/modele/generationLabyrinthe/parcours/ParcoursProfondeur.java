package modele.generationLabyrinthe.parcours;

import modele.gestionPartie.Case;
import modele.gestionPartie.LabyrintheGenerique;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

public class ParcoursProfondeur {
    /**
     * Permet de marquer les cases déjà dans la pile
     */
    private final boolean[][] markedMap;


    public ParcoursProfondeur(int height,int width){
        this.markedMap = new boolean[height][width];
    }
    public ParcoursProfondeur(LabyrintheGenerique labyrinthe) {this(labyrinthe.getHeight(),labyrinthe.getWidth());}
    /**
     * Marque la cellule pour la generation du labyrinthe
     * @param x Ligne de la cellule
     * @param y Colonne de la cellule
     */
    public void markCell(int x, int y){
        this.markedMap[x][y]=true;
    }
    public void markCell(Case cell){
        this.markCell(cell.getX(),cell.getY());
    }

    /**
     * VÃ©rifie si la cellule est marquÃ©-+e
     * @param x Ligne de la cellule
     * @param y Colonne de la cellule
     * @return True si marquee
     */
    public boolean isMarked(int x, int y){
        return this.markedMap[x][y];
    }
    public boolean isMarked(Case cell){
        return this.isMarked(cell.getX(),cell.getY());
    }

    /**
     *
     * @param targetCell Cible sous la forme d'une case
     * @param maze Labyrinthe dans lequel on cherche le voisin
     * @return Un voisin valide de la case, c'est-à-dire une case qui est dans le tableau, qui est non marquee. On ne vÃ©rifie pas que la case n'est pas un mur pour ne pas ralentir l'algorithme
     */
    public Case getOneUnmarkedNeighbor(Case targetCell, LabyrintheGenerique maze){

        Case unmarkedNeighbor=null;

        List<Case> unmarkedNeighbors=this.getUnmarkedNeighbors(targetCell,maze);
        if(!unmarkedNeighbors.isEmpty()){
            Collections.shuffle(unmarkedNeighbors);
            unmarkedNeighbor=unmarkedNeighbors.get(0);
        }
        return unmarkedNeighbor;
    }

    public List<Case> getNeighbors(Case targetCell, LabyrintheGenerique maze){
        int oldX=targetCell.getX();
        int oldY=targetCell.getY();
        int[][] coordVoisins={{oldX+1,oldY},{oldX-1,oldY},{oldX,oldY+1},{oldX,oldY-1}};
        List<Case> realNeighbors=new ArrayList<>();

        for (int[] coord:
                coordVoisins) {
            if(maze.isWithinMaze(coord[0],coord[1])){
                realNeighbors.add(new Case(coord));
            }
        }
        return realNeighbors;
    }

    public List<Case> getEmptyNeighbors(Case targetCell, LabyrintheGenerique maze){
        List<Case> realNeighbors=this.getNeighbors(targetCell,maze);
        List<Case> notWallsNeigbors=new ArrayList<>();

        for (Case neighbor:
             realNeighbors) {
            if(!maze.isWall(targetCell.getX(), targetCell.getY(), neighbor.getX(), neighbor.getY())){
                notWallsNeigbors.add(neighbor);
            }
        }
        return notWallsNeigbors;
    }

    public List<Case> getUnmarkedNeighbors(Case targetCell, LabyrintheGenerique maze){
        List<Case> notWallNeighbors=this.getEmptyNeighbors(targetCell,maze);
        List<Case> unmarkedNeigbors=new ArrayList<>();
        for (Case neighbor:
             notWallNeighbors) {
            if(!this.isMarked(neighbor)){
                unmarkedNeigbors.add(neighbor);
            }
        }
        return unmarkedNeigbors;
    }

    //Problème ? getCase voisine réutilise les voisins déjà vérifiés => Le chemin peut donc inclure des retours en arrière, mais peut être extrêment long
    public List<Case> getOneValidPath(LabyrintheGenerique laby){
        Stack<Case> path=new Stack<>();

        List<Case> finalPath=new ArrayList<>();

        Case entrance=new Case(laby.getEntrance().getX(),laby.getEntrance().getY());
        path.add(entrance);
        this.markCell(entrance);
        Case cell=entrance;

        while( ( !path.isEmpty() ) && ( !laby.isExit( cell.getX(),cell.getY() ) ) ){
            cell=path.peek();
            Case voisin=this.getOneUnmarkedNeighbor(cell,laby);
            if(!(voisin==null)){
                this.markCell(voisin);
                path.add(voisin);
            }else {
                path.pop();
            }
        }
        if(laby.isExit(cell.getX(),cell.getY())){
            finalPath.addAll(finalPath);
        }
        return finalPath;
    }

    public List<Case> depthFirstSearch(LabyrintheGenerique maze){//Sert à déterminer les cases inatteignables
        List<Case> mazeCells=new ArrayList<>();
        Stack<Case> path=new Stack<>();
        Case start=maze.getEntrance();
        path.add(start);
        mazeCells.add(start);
        this.markCell(start);

        while (!path.isEmpty()){
            Case cell=path.peek();
            Case neighbor=this.getOneUnmarkedNeighbor(cell,maze);
            if(neighbor!=null){
                this.markCell(neighbor);
                path.add(neighbor);
                mazeCells.add(neighbor);
            }else {
                path.pop();
            }
        }
        return mazeCells;
    }


}
