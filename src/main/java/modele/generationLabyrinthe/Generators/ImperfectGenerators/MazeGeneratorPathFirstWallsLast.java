package modele.generationLabyrinthe.Generators.ImperfectGenerators;

import modele.generationLabyrinthe.Generators.MazeGenerator;
import modele.generationLabyrinthe.exceptions.TooFewCellsLeftException;
import modele.generationLabyrinthe.parcours.ParcoursProfondeur;
import modele.gestionPartie.Case;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;
import modele.gestionPartie.Labyrinthes.LabyrintheImparfait;


import java.util.*;
import java.util.List;

public class MazeGeneratorPathFirstWallsLast implements MazeGenerator {

    @Override
    public LabyrintheGenerique generateMaze(int height, int width, Difficulty d) {
        boolean valide=false;

        LabyrintheImparfait labyrinthe=new LabyrintheImparfait(height,width,d);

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
        return labyrinthe;
    }

    public void fillWithWalls(LabyrintheImparfait lab, List<Case> path)throws TooFewCellsLeftException {
        int height=lab.getHeight();
        int width=lab.getWidth();

        double wallPercentage=lab.getDifficulty().getProbabilityWall();

        int totalCells=width*height;

        int wallNumber= (int) ((totalCells-2)*(wallPercentage));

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

        cells.removeAll(path);

        Collections.shuffle(cells);

        while(wallsPlaced<wallNumber){
            Case wall=cells.remove(0);
            lab.setWall(wall.getLigne(),wall.getColonne());
            wallsPlaced++;
        }
//        lab.setMaze(maze);
    }
}