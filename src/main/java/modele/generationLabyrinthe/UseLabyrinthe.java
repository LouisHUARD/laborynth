package modele.generationLabyrinthe;

import modele.generationLabyrinthe.Generators.ImperfectGenerators.FullAleaGenerator;
import modele.generationLabyrinthe.parcours.ParcoursLargeur;
import modele.gestionPartie.Direction;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Labyrinthes.LabyrintheImparfait;

import java.util.Scanner;

public class UseLabyrinthe {
    public static void main(String[] args){
        SimpleMazeFactory mazeFactory = new SimpleMazeFactory();
        LabyrintheImparfait lab= (LabyrintheImparfait) mazeFactory.makeMaze(10,20,Difficulty.MEDIUM,new FullAleaGenerator());
        Scanner sc = new Scanner(System.in);
        ParcoursLargeur pl= new ParcoursLargeur(lab,lab.getEntrance());
        String dist="";
        for(int[] lig : pl.getDistances()){
            for(int i : lig){
                dist+=""+i+'\t';
            }
            dist+='\n';
        }
        System.out.println(dist);
        String rep;
        int step = 0;
        while(!lab.mazeOver()){
            System.out.println(lab.toStringTerminal());
            System.out.println("Choisissez direction Z(UP) Q(LEFT) S(DOWN) D(RIGHT) /"+lab.getBestSteps()+"pas nécessaires");
            rep = sc.next();
            switch(rep.toLowerCase()){
                case "z" :
                    lab.movePlayer(Direction.UP);
                    step++;
                    break;
                case "q" :
                    lab.movePlayer(Direction.LEFT);
                    step++;
                    break;
                case "s" :
                    lab.movePlayer(Direction.DOWN);
                    step++;
                    break;
                case "d" :
                    lab.movePlayer(Direction.RIGHT);
                    step++;
                    break;
            }
        }
        sc.close();
        System.out.println(step+" pas pour arriver");
        lab.attributeMedal();
        System.out.println("Médaille : "+lab.getMedal().name()+"obtenue");
    }
}