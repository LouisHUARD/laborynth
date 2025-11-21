package modele.generationLabyrinthe.Generators.ImperfectGenerators;

import modele.generationLabyrinthe.Generators.MazeGenerator;
import modele.generationLabyrinthe.parcours.ParcoursProfondeur;
import modele.gestionPartie.Case;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;
import modele.gestionPartie.Labyrinthes.LabyrintheImparfait;

import java.util.Random;


public class FullAleaGenerator implements MazeGenerator {
    @Override
    public LabyrintheGenerique generateMaze(int height, int width, Difficulty d) {


        LabyrintheImparfait labyrinthe=new LabyrintheImparfait(height,width,d);

        ParcoursProfondeur dfs;

        do{
            dfs = new ParcoursProfondeur(labyrinthe);

//            System.out.println(labyrinthe.toString());
            labyrinthe.flushMaze();
            generateNewMaze(labyrinthe);
        }while(dfs.getOneValidPath(labyrinthe).isEmpty());


        return labyrinthe;
    }

    private void generateNewMaze(LabyrintheImparfait labyrinthe) {
        Random rd = new Random();
        int rows = labyrinthe.getHeight();
        int cols = labyrinthe.getWidth();
        boolean[][] newMaze=  new boolean[rows][cols];
        Case c;
        Case depart= new Case(labyrinthe.getEntrance().getLigne(),labyrinthe.getEntrance().getColonne());
        Case arrivee = new Case(labyrinthe.getExit().getLigne(), labyrinthe.getExit().getColonne());
        for(int x=0;x< rows;x++){
            for(int y=0;y<cols;y++){
                c = new Case(x,y);
                if(depart.equals(c)||arrivee.equals(c)){newMaze[x][y]=false;}
                else newMaze[x][y]= rd.nextFloat() < labyrinthe.getDifficulty().getProbabilityWall();
            }
        }

        setMaze(labyrinthe,newMaze);
    }

    private void setMaze(LabyrintheImparfait labyrinthe,boolean[][] maze) {
        for(int x=0;x< labyrinthe.getHeight();x++){
            for(int y=0;y< labyrinthe.getWidth();y++){
                if(maze[x][y]){labyrinthe.setWall(x,y);}
            }
        }
    }

    @Override
    public boolean changesExitLocation() {
        return false;
    }
}

