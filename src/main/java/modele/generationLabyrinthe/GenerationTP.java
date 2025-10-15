package modele.generationLabyrinthe;

import javafx.scene.control.Cell;
import modele.generationLabyrinthe.Case;
import modele.gestionPartie.Labyrinthe;
//import modele.gestionPartie.LabyrintheACases;

import java.util.*;

public class GenerationTP {

    //Uniquement pour generation TODO deplacer dans generation TP
    private char[][] markedMap;

    static final char VIDE = 'a', ROUGE = 'b', ROSE = 'c';

    private GenerationTP(int width, int height){
        this.markedMap = new char[width][height];
        for(int line = 0; line < width; line++){
            for(int col = 0; col < height; col++){
                this.markedMap[line][col] = VIDE;
            }
        }
    }

    /**
     * Marque la cellule pour la generation du labyrinthe
     * @param x Ligne de la cellule
     * @param y Colonne de la cellule
     */
    public void markCell(int x, int y){
        this.markedMap[x][y]=ROSE; //Rose
    }
    public void markCell(int[] coord){
        this.markCell(coord[0],coord[1]);
    }
    public void markCell(Case cell){
        this.markCell(cell.getCoords());
    }

    /**
     * Vérifie si la cellule est marquée
     * @param x Ligne de la cellule
     * @param y Colonne de la cellule
     * @return True si marquee
     */
    public boolean isMarked(int x, int y){
        return this.markedMap[x][y]!=VIDE;
    }
    public boolean isMarked(int[] coord){
        return this.isMarked(coord[0],coord[1]);
    }
    public boolean isMarked(Case cell){
        return this.isMarked(cell.getCoords());
    }



    /**
     *
     * @param targetCell Cible sous la forme d'une case
     * @param laby Labyrinthe dans lequel on cherche le voisin
     * @return Un voisin valide de la case, c'est Ã -dire une case qui est dans le tableau, qui est non marquÃ©e et potentiellement non un mur car
     */
    public Case getCaseVoisine(Case targetCell, Labyrinthe laby){
        int oldX=targetCell.getX();
        int oldY=targetCell.getY();

        int[][] coordVoisins={{oldX+1,oldY},{oldX-1,oldY},{oldX,oldY+1},{oldX,oldY-1}};
        List<Case> voisins=new ArrayList();

        for (int[] coord:
                coordVoisins) {
            if(laby.validCoords(coord)){
                voisins.add(new Case(coord));
            }
        }
        //On sÃ©pare en deux Ã©tapes pour Ã©viter le dÃ©terminisme
        Case voisinValide;
        Collections.shuffle(voisins);
        do{
            voisinValide=voisins.remove(0);
        }while (
                (laby.isWall(voisinValide.getCoords()))||(this.isMarked(voisinValide))//On pourrait se passer de isWall car on part d'un labyrinthe vide
        );
        return voisinValide;//TODO Gerer voisins vides
    }


    public void fillWithWalls(Labyrinthe laby, double wallPercentage, List<int[]> path)throws TooFewCellsLeftException{
        boolean[][] maze=laby.getMaze();
        int totalCells=maze.length*maze[0].length;
        int wallNumber= (int) ((totalCells-2)*(wallPercentage/100));

        if(wallNumber>totalCells-path.size()){
            throw new TooFewCellsLeftException("Le chemin prend trop de cases");
        }

        int wallsPlaced=0;
        List<int[]> cells=new ArrayList();
        for(int x=0;x<maze.length;x++){
            for(int y=0;y<maze[0].length;y++){
                cells.add(new int[]{x,y});
            }
        }
        cells.remove(new int[]{laby.getEntranceCoords()[0],laby.getEntranceCoords()[1]});
        cells.remove(new int[]{laby.getExitCoords()[0],laby.getExitCoords()[1]});
        for(int[] pathCell:path){
            cells.remove(pathCell);
        }

        Collections.shuffle(cells);

        while(wallsPlaced<wallNumber){
            int[] wall=cells.remove(0);
            maze[wall[0]][wall[1]]=true;
            wallsPlaced++;
        }

        laby.setMaze(maze);
    }

    public List<Case> getOnePath(Labyrinthe laby){
        Stack<Case> path=new Stack<>();

        List<Case> finalPath=new ArrayList<>();

        Case entrance=new Case(laby.getEntranceCoords());
        path.add(entrance);
        this.markCell(entrance);

        while(!path.isEmpty()){
            Case cell=path.peek();
            if(laby.isExit(cell.getCoords())){
                finalPath.addAll(path);

                return finalPath;
            }else {
                Case voisin=this.getCaseVoisine(cell,laby);

                if(!(voisin==null)){
                    this.markCell(voisin);
                    path.add(voisin);
                }else {
                    path.pop();
                }
            }
        }
        return finalPath;
    }



}