package modele.generationLabyrinthe.Generators.ImperfectGenerators;

import modele.generationLabyrinthe.Generators.MazeGenerator;
import modele.generationLabyrinthe.exceptions.SearchException;
import modele.generationLabyrinthe.exceptions.TooFewCellsLeftException;
import modele.generationLabyrinthe.parcours.ParcoursProfondeur;
import modele.gestionPartie.Case;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;
import modele.gestionPartie.Labyrinthes.LabyrintheImparfait;
import modele.gestionPartie.Labyrinthes.LabyrintheNull;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class MazeGeneratorPathFirstWallsLast implements MazeGenerator {

    @Override
    public LabyrintheGenerique generateMaze(int height, int width, Difficulty d) {
        boolean valide=false;

        LabyrintheImparfait labyrinthe=new LabyrintheImparfait(height,width,d);
        while (!valide) {
            try {
                ParcoursProfondeur parcoursProfondeur=new ParcoursProfondeur(labyrinthe);//Ici pour réinitialiser sa carte des marqués
                List<Case> path = parcoursProfondeur.getOneValidPath(labyrinthe);
                if(path.isEmpty()){
                    throw new SearchException("La parcours en profondeur n'a rien donné");
                }
                this.fillWithWalls(labyrinthe,path);

                valide=true;
            }catch (TooFewCellsLeftException e){
                System.err.println("Le chemin choisi prenait trop de cases, nouvelle tentative");
            }catch (SearchException e){
                System.err.println(e.getMessage());
                return new LabyrintheNull();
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

        HashSet<Case> forbiddenCells=new HashSet<>(path); //HashSet car permet un accès rapide donc un contains plus efficace

        List<Case> cells=new ArrayList<>(); //ArrayList car ajouts fréquents
        for(int ligne=0;ligne<height;ligne++) {
            for(int colonne=0;colonne<width;colonne++){
                Case c=new Case(ligne,colonne);
                if(!forbiddenCells.contains(c)) {
                    cells.add(c);
                }
            }
        }

        Collections.shuffle(cells);

        while(wallsPlaced<wallNumber){
            Case wall=cells.get(wallsPlaced);
            lab.setWall(wall.getLigne(),wall.getColonne());
            wallsPlaced++;
        }
    }

    @Override
    public boolean changesExitLocation() {
        return false;
    }

    public static void main(String[] args) {
        MazeGeneratorPathFirstWallsLast mgpfwl=new MazeGeneratorPathFirstWallsLast();
        LabyrintheGenerique maze=mgpfwl.generateMaze(10,15,Difficulty.HARD);
        System.out.println(maze);
    }
}