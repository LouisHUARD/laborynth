package modele.generationLabyrinthe.Generators.PerfectGenerators;

import modele.generationLabyrinthe.Generators.GenerationException;
import modele.generationLabyrinthe.Generators.MazeGenerator;
import modele.generationLabyrinthe.parcours.ParcoursLargeur;
import modele.gestionPartie.Case;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;
import modele.gestionPartie.Labyrinthes.LabyrintheParfait;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Stack;

public class PerfectWithDFS implements MazeGenerator{

    @Override
    public LabyrintheGenerique generateMaze(int height, int width, Difficulty d){
        return this.perfectWithDFSAlgorithm(height,width,d);
    }

    public LabyrintheParfait perfectWithDFSAlgorithm(int height, int width, Difficulty d){

        LabyrintheParfait maze=new LabyrintheParfait(height,width,d);

        maze.fillMaze();

        boolean[][] visited=new  boolean[height][width];

        Stack<Case> cellStack=new Stack<>();

        Random rand=new Random();
        int ligne=rand.nextInt(height);
        int colonne=rand.nextInt(width);

        cellStack.push(new Case(ligne,colonne));
        visited[ligne][colonne]=true;

        while(!cellStack.isEmpty()){
            Case ij=cellStack.peek();
            List<Case> voisins=maze.getNeighbors(new Case(ij.getLigne(),ij.getColonne()));
            List<Case> cellVisited=new ArrayList<>();
            for(Case voisin:voisins){
                if(visited[voisin.getLigne()][voisin.getColonne()]){
                    cellVisited.add(voisin);
                }
            }
            voisins.removeAll(cellVisited);
            if(!voisins.isEmpty()){
                Case kl=voisins.get(rand.nextInt(voisins.size()));
                maze.enleverMur(kl.getLigne(),kl.getColonne(), ij.getLigne(), ij.getColonne());
                visited[kl.getLigne()][kl.getColonne()]=true;
                cellStack.push(kl);
            }else {
                cellStack.pop();
            }
        }

        return maze;
    }

    public static void main(String[] args) {
        PerfectWithDFS pa=new PerfectWithDFS();
//        LabyrintheParfait mazeTest=pa.perfectWithDFSAlgorithm(10,15,Difficulty.EASY);
        LabyrintheGenerique mazeTest2=pa.generateMaze(7,10,Difficulty.HARD);
        System.out.println(mazeTest2);
    }

    @Override
    public boolean changesExitLocation() {
        return true;
    }
}
