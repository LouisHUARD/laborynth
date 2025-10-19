package modele.generationLabyrinthe;

import modele.gestionPartie.Difficulty;
import modele.generationLabyrinthe.exceptions.TooFewCellsLeftException;
import modele.generationLabyrinthe.parcours.ParcoursProfondeur;
import modele.gestionPartie.Labyrinthe;
import modele.gestionPartie.Case;
import modele.gestionPartie.LabyrintheGenerique;


import java.util.*;
import java.util.List;

public class MazeGeneratorPathFirstWallsLast implements MazeGenerator {


    @Override
    public void fillMazeStructure(LabyrintheRectangle labyrinthe) {
        boolean valide=false;
        while (!valide) {
            try {
                ParcoursProfondeur parcoursProfondeur=new ParcoursProfondeur(labyrinthe);
                List<Case> path = parcoursProfondeur.getOnePath(labyrinthe);
                System.out.println("Chemin de taille : "+path.size());
                for (Case c : path) {
                    System.out.println("Case["+c.getX() + "," + c.getY()+"]");
                }
                this.fillWithWalls(labyrinthe,path);

                valide=true;
            }catch (TooFewCellsLeftException e){
                System.out.println("Le chemin choisi prenait trop de cases, nouvelle tentative");
            }
        }

        System.out.println(MazeGeneratorPathFirstWallsLast.drawLabyrinthFromArray(MazeGeneratorPathFirstWallsLast.labyrintheAsCharArray(labyrinthe)));
    }

    public void fillWithWalls(LabyrintheRectangle lab, List<Case> path)throws TooFewCellsLeftException {
        boolean[][] maze=lab.getMaze();
        double wallPercentage=lab.getDifficulty().getProbabilityWall();
        int totalCells=maze.length*maze[0].length;
        int wallNumber= (int) ((totalCells-2)*(wallPercentage));
        System.out.println("Murs à placer : "+wallNumber);
        if(wallNumber>totalCells-path.size()){
            throw new TooFewCellsLeftException("Le chemin prend trop de cases");
        }

        int wallsPlaced=0;
        List<Case> cells=new ArrayList();
        for(int x=0;x<maze.length;x++){
            for(int y=0;y<maze[0].length;y++){
                cells.add(new Case(x,y));
            }
        }

        for(Case pathCell:path){
            cells.remove(pathCell);
        }

        Collections.shuffle(cells);

        while(wallsPlaced<wallNumber){
            Case wall=cells.remove(0);
            maze[wall.getX()][wall.getY()]=true;
            wallsPlaced++;
        }


        lab.setMaze(maze);
    }




    public static char[][] labyrintheAsCharArray(LabyrintheRectangle laby){
        boolean[][] maze=laby.getMaze();
        char[][] labAsChar=new char[maze.length][maze[0].length];
        for(int x=0;x<labAsChar.length;x++){
            for(int y=0; y<labAsChar[0].length;y++){
                if(maze[x][y]){
                    labAsChar[x][y]='M';
                }else {
                    labAsChar[x][y]=' ';
                }
            }
        }
        labAsChar[laby.getEntranceX()][laby.getEntranceY()]='D';
        labAsChar[laby.getExitX()][laby.getExitY()]='F';
        return labAsChar;
    }

    public static void flagPath(List<Case> path, char[][] mazeAsArray){
        for(Case pathCell:path){
            mazeAsArray[pathCell.getX()][pathCell.getY()]='X';
        }
    }


    public static String drawLabyrinthFromArray(char[][] labAsChar){
        StringBuilder sb=new StringBuilder();
        for (char[] chars : labAsChar) {
            for (char charac: chars) {
                sb.append(charac);
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println("Test");
        Labyrinthe lab=new Labyrinthe(5,5, Difficulty.HARD);
        MazeGeneratorPathFirstWallsLast generator=new MazeGeneratorPathFirstWallsLast();
        generator.fillMazeStructure(lab);
        System.out.println("Test2");
    }
}