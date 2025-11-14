package modele.generationLabyrinthe.Generators;

import modele.generationLabyrinthe.exceptions.TooFewCellsLeftException;
import modele.generationLabyrinthe.parcours.ParcoursProfondeur;
import modele.gestionPartie.Case;
import modele.gestionPartie.LabyrintheGenerique;


import java.util.*;
import java.util.List;

public class MazeGeneratorPathFirstWallsLast implements MazeGenerator {

    @Override
    public void fillMazeStructure(LabyrintheGenerique labyrinthe) {
        boolean valide=false;
        while (!valide) {
            try {
                ParcoursProfondeur parcoursProfondeur=new ParcoursProfondeur(labyrinthe);
                List<Case> path = parcoursProfondeur.getOneValidPath(labyrinthe);
                this.fillWithWalls(labyrinthe,path);

                valide=true;
            }catch (TooFewCellsLeftException e){
                System.err.println("Le chemin choisi prenait trop de cases, nouvelle tentative");
            }
        }
    }

    public void fillWithWalls(LabyrintheGenerique lab, List<Case> path)throws TooFewCellsLeftException {
        int height=lab.getHeight();
        int width=lab.getWidth();

        double wallPercentage=lab.getDifficulty().getProbabilityWall();

        int totalCells=width*height;
//        System.out.println(" Totale "+totalCells);
//        System.out.println("% :"+ wallPercentage);
        int wallNumber= (int) ((totalCells-2)*(wallPercentage));

//        System.out.println("Murs à placer : "+wallNumber);
        if(wallNumber>totalCells-path.size()){
            throw new TooFewCellsLeftException("Le chemin prend trop de cases");
        }

        int wallsPlaced=0;
        List<Case> cells=new ArrayList<>();
        for(int x=0;x<height;x++){
            for(int y=0;y<width;y++){
                cells.add(new Case(x,y));
            }
        }

        for(Case pathCell:path){
            cells.remove(pathCell);
        }

        Collections.shuffle(cells);

        while(wallsPlaced<wallNumber){
            Case wall=cells.remove(0);
            lab.setWall(wall.getX(),wall.getY(),wall.getX(),wall.getY());//TODO Revoir avec Jerome
            wallsPlaced++;
        }
//        lab.setMaze(maze);
    }

}