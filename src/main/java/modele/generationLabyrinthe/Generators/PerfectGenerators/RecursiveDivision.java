package modele.generationLabyrinthe.Generators.PerfectGenerators;

import modele.generationLabyrinthe.Generators.MazeGenerator;
import modele.gestionPartie.Case;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;
import modele.gestionPartie.Labyrinthes.LabyrintheParfait;

import java.util.Random;

public class RecursiveDivision implements MazeGenerator {

    private final Random rand = new Random();

    @Override
    public LabyrintheGenerique generateMaze(int height, int width, Difficulty d) {
        return this.buildWithrecursiveDivision(height,width,d);
    }

    public LabyrintheParfait buildWithrecursiveDivision(int height, int width, Difficulty d) {
        LabyrintheParfait maze = new LabyrintheParfait(height, width, d);
        this.recursiveDivision(new Chamber(0,0,width,height),maze);
        return maze;
    }

    public void recursiveDivision(Chamber c, LabyrintheParfait maze) {
        if (c.cantBeDivided()) {
            return;
        }

        Chamber[] newChambers;

        if (c.getWidth() > c.getHeight()) {//Ajout d'un mur vertical
            newChambers=cutVertically(c,maze);
        } else if (c.getHeight() > c.getWidth()) {//Ajout d'un mur horizontal
            newChambers=cutHorizontally(c,maze);
        } else {//On choisit au hasard
            if (rand.nextBoolean()) {
                newChambers=cutHorizontally(c,maze);
            } else {
                newChambers=cutVertically(c,maze);
            }
        }

        for (Chamber chamber : newChambers) {
            this.recursiveDivision(chamber,maze);
        }
    }


    public Chamber[] cutVertically(Chamber c, LabyrintheParfait maze) {
        int columnToCut=c.getColonne()+rand.nextInt(c.getWidth()-1);
        addLongVerticalWall(c,maze, columnToCut);
        int lineToOpen=c.getLigne()+rand.nextInt(c.getHeight());
        maze.enleverMur(lineToOpen,columnToCut,lineToOpen,columnToCut+1);

        int leftWidth=(columnToCut - c.getColonne() + 1);
        Chamber leftChamber=new Chamber(c.getLigne(),c.getColonne(),leftWidth,c.getHeight());
        int rightWidth=c.getWidth()-leftWidth;
        Chamber rightChamber=new Chamber(c.getLigne(),c.getColonne()+leftWidth,rightWidth,c.getHeight());

        return  new Chamber[]{leftChamber,rightChamber};
    }
    public void addLongVerticalWall(Chamber c, LabyrintheParfait maze, int colonne) {
        for(int ligne=c.getLigne();ligne<c.getLigne()+c.getHeight();ligne++) {
            maze.setVerticalWall(ligne, colonne, colonne + 1);
        }
    }

    public Chamber[] cutHorizontally(Chamber c, LabyrintheParfait maze) {
        int rowToCut=c.getLigne()+rand.nextInt(c.getHeight()-1);
        addLongHorizontalWall(c, maze, rowToCut);
        int columnToOpen=c.getColonne()+rand.nextInt(c.getWidth());
        maze.enleverMur(rowToCut,columnToOpen,rowToCut+1,columnToOpen);

        int topHeight=(rowToCut - c.getLigne() + 1);
        Chamber topChamber=new Chamber(c.getLigne(),c.getColonne(),c.getWidth(),topHeight);
        int bottomHeight=c.getHeight() - topHeight;
        Chamber bottomChamber=new Chamber(c.getLigne()+topHeight,c.getColonne(),c.getWidth(),bottomHeight);
        return  new Chamber[]{topChamber,bottomChamber};
    }

    public void addLongHorizontalWall(Chamber c, LabyrintheParfait maze, int ligne) {
        for (int colonne = c.getColonne(); colonne <c.getColonne()+c.getWidth(); colonne++) {
            maze.setHorizontalWall(colonne, ligne,ligne+1);
        }
    }

    public static class Chamber {
        int ligne;
        int colonne;
        int width;
        int height;

        public Chamber(int x, int y, int width, int height) {
            this.ligne = x;
            this.colonne = y;
            this.width = width;
            this.height = height;
        }

        public int getLigne() {
            return ligne;
        }

        public int getColonne() {
            return colonne;
        }

        public int getWidth() {
            return width;
        }
        public int getHeight() {
            return height;
        }

        public boolean cantBeDivided(){
            return this.width<=1 || this.height<=1;
        }
    }

    @Override
    public boolean changesExitLocation() {
        return true;
    }

    public static void main(String[] args) {
        RecursiveDivision rd=new RecursiveDivision();
        LabyrintheParfait maze=(rd.buildWithrecursiveDivision(7,10,Difficulty.EASY));
        System.out.println(maze);
    }

}
