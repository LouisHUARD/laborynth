package modele.generationLabyrinthe;

import modele.generationLabyrinthe.Generators.GenerationException;
import modele.generationLabyrinthe.Generators.ImperfectGenerators.FullAleaGenerator;
import modele.generationLabyrinthe.Generators.ImperfectGenerators.MazeGeneratorPathFirstWallsLast;
import modele.generationLabyrinthe.Generators.MazeGenerator;
import modele.generationLabyrinthe.Generators.PerfectGenerators.KruskalAlgorithm;
import modele.generationLabyrinthe.Generators.PerfectGenerators.PerfectWithDFS;
import modele.generationLabyrinthe.Generators.PerfectGenerators.RecursiveDivision;
import modele.generationLabyrinthe.parcours.ParcoursLargeur;
import modele.gestionPartie.*;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;
import modele.gestionPartie.Labyrinthes.LabyrintheNull;

public class SimpleMazeFactory extends MazeFactory{
    @Override
    public LabyrintheGenerique makeMaze(int height, int width, Difficulty difficulty, MazeGenerator generator) {
        LabyrintheGenerique maze=generator.generateMaze(height,width,difficulty);
        try {
            if(generator.changesExitLocation()){
                ParcoursLargeur bfs=new ParcoursLargeur(maze,maze.getEntrance());
                int distanceMin=difficulty.getAMinimumDistance(maze.getHeight(),maze.getWidth());
                Case correctExit=bfs.getADistantCell(distanceMin);
                if(correctExit==null){
                    throw new GenerationException("Pas de chemin de minimum "+distanceMin+"");
                }
                maze.setEXIT(correctExit);
            }

            return maze;
        }catch (GenerationException e){
            System.err.println(e.getMessage());
            return new LabyrintheNull();
        }
    }

    public static void main(String[] args) {
        //On change max en min dans difficulty et on utilise medium pour avoir distance min = n
        SimpleMazeFactory smf = new SimpleMazeFactory();

        long totalTime;


        MazeGenerator fullAlea=new FullAleaGenerator();
        totalTime=0;
        System.out.println("\nPour FullAlea");
        Difficulty[] tabDiff=new Difficulty[]{Difficulty.EASY,Difficulty.MEDIUM};
        for(int n=10; n<=30; n+=5){
            for(Difficulty difficulty:tabDiff){
                long start = System.nanoTime();
                LabyrintheGenerique maze=smf.makeMaze(n,n*2,difficulty,fullAlea);
                long end = System.nanoTime();
                totalTime+=end-start;
                System.out.println("Pour n : "+n+" et difficulté : "+difficulty+", on a t="+totalTime/1_000_000.0+"ms");
            }

        }

        MazeGenerator pathFirst=new MazeGeneratorPathFirstWallsLast();
        totalTime=0;
        System.out.println("\nPour PathFirst");
        for(int n=10; n<=50; n+=5){
            for(Difficulty difficulty:Difficulty.values()){
                long start = System.nanoTime();
                LabyrintheGenerique maze=smf.makeMaze(n,n*2,difficulty,pathFirst);
                long end = System.nanoTime();
                totalTime+=end-start;
                System.out.println("Pour n : "+n+" et difficulté : "+difficulty+", on a t="+totalTime/1_000_000.0+"ms");
            }

        }
        MazeGenerator recursiveDivision=new RecursiveDivision();
        totalTime=0;
        System.out.println("\nPour récursif");
        for(int n=10; n<=100; n+=10){
            long start = System.nanoTime();
            LabyrintheGenerique maze=smf.makeMaze(n,n*2,Difficulty.MEDIUM,recursiveDivision);
            long end = System.nanoTime();
            totalTime+=end-start;
            System.out.println("Pour n : "+n+", on a t="+totalTime/1_000_000.0+"ms");
        }

        MazeGenerator dfs=new PerfectWithDFS();
        System.out.println("\nPour DFS");
        totalTime=0;
        for(int n=10; n<=100; n+=10){
            long start = System.nanoTime();
            LabyrintheGenerique maze=smf.makeMaze(n,n*2,Difficulty.MEDIUM,dfs);
            long end = System.nanoTime();
            totalTime+=end-start;
            System.out.println("Pour n : "+n+", on a t="+totalTime/1_000_000.0+"ms");
        }

        MazeGenerator kruskal=new KruskalAlgorithm();
        System.out.println("\nPour Kruskal");
        totalTime=0;
        for(int n=10; n<=100; n+=10){
            long start = System.nanoTime();
            LabyrintheGenerique maze=smf.makeMaze(n,n*2,Difficulty.MEDIUM,kruskal);
            long end = System.nanoTime();
            totalTime+=end-start;
            System.out.println("Pour n : "+n+", on a t="+totalTime/1_000_000.0+"ms");
        }
    }
}
