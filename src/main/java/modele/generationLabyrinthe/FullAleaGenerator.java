package modele.generationLabyrinthe;

import modele.generationLabyrinthe.parcours.ParcoursLargeur;
import modele.generationLabyrinthe.parcours.ParcoursProfondeur;
import modele.gestionPartie.Case;
import modele.gestionPartie.LabyrintheGenerique;

import java.util.Arrays;
import java.util.Random;


public class FullAleaGenerator implements MazeGenerator{
    @Override
    public void fillMazeStructure(LabyrintheGenerique labyrinthe) {

        boolean[][] maze=generateNewMaze(labyrinthe);
        Case depart= new Case(labyrinthe.getEntrance().getX(),labyrinthe.getEntrance().getY());
        Case arrivee = new Case(labyrinthe.getExit().getX(), labyrinthe.getExit().getY());
        ParcoursProfondeur dfs = new ParcoursProfondeur(labyrinthe);
        do{
            generateNewMaze(labyrinthe);
        }while(dfs.getOnePath(labyrinthe).contains(arrivee));
        for(int x=0;x< labyrinthe.getWidth();x++){
            for(int y=0;y< labyrinthe.getHeight();y++){
                if(maze[x][y]){
                    labyrinthe.setWall(x,y);}
            }
        }
    }
    /*public FullAlea(int lengthX, int lengthY, Case depart, Case arrivee, double p){

        this.lengthX=lengthX;
        this.lengthY=lengthY;

        initialize();
        int vp;
        do{
            this.resultGen= fillMazeStructure(lengthX,lengthY,depart,arrivee,p);
            vp= ValidationLabyrinthe.ValidationPropagation(this);
            System.out.println("Génération échouée");
        }while(vp==0);
        setBestSteps(vp);
    }

    /**
     *
     * @param lengthX
     * @param lengthY
     * @param depart
     * @param arrivee
     * @param p
     * @return
     *//*
    @Override
    public boolean[][] generateMaze(int lengthX,int lengthY, Case depart, Case arrivee, double p) {
        Random rd = new Random();

        boolean[][] gen =  new boolean[lengthX+2][lengthY+2];
        Case c;
        for(int x=0;x< resultGen.length;x++){
            for(int y=0;y<resultGen[0].length;y++){
                c = new Case(x,y);
                if(depart.equals(c)||arrivee.equals(c)){gen[x][y]=false;}
                else gen[x][y]= rd.nextFloat() < p;
            }
        }

        return gen;
    }

    @Override
    public void initialize(){
            this.resultGen= new boolean[lengthX][lengthY];
            for(boolean[] lig: resultGen){
                for(boolean col : lig){col=false;}
            }
    }*/
    private boolean[][] generateNewMaze(LabyrintheGenerique labyrinthe) {
        Random rd = new Random();
        int rows = labyrinthe.getHeight();
        int cols = labyrinthe.getWidth();
        boolean[][] newMaze=  new boolean[rows][cols];
        Case c;
        Case depart= new Case(labyrinthe.getEntrance().getX(),labyrinthe.getEntrance().getY());
        Case arrivee = new Case(labyrinthe.getExit().getX(), labyrinthe.getExit().getY());

        for(int x=0;x< rows;x++){
            for(int y=0;y<cols;y++){
                c = new Case(x,y);
                if(depart.equals(c)||arrivee.equals(c)){newMaze[x][y]=false;}
                else newMaze[x][y]= rd.nextFloat() < labyrinthe.getDifficulty().getProbabilityWall();
            }
        }

        return newMaze;
    }
    private void setMaze(LabyrintheGenerique labyrinthe,boolean[][] maze) {

    }


}
