import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Random;

import modele.generationLabyrinthe.SimpleMazeFactory;
import modele.gestionPartie.*;
import modele.gestionJoueur.*;


public class GameMaster {

    private static final int H = 10;
    private static final int L = 10;

    private SimpleMazeFactory smf;
    private static Joueur j;
    private static Labyrinthe actuel;

    private int etape;
    private int defi;

    private static boolean modeProgression;

    public Labyrinthe lancePartieLibre(int l, int h, Difficulty d){
        return new Labyrinthe(l,h,d);
//        return new Labyrinthe(h, l, new Case(0, 0), new Case(l, h), 1, d);
    }

    public void attributeMedal(Medal m){
        if(GameMaster.j.getMedal(this.etape,this.defi).getLEVEL() < m.getLEVEL()){
            j.setMedal(etape,defi,m);
        }
    }

    public Labyrinthe lancerPartieProgression(Joueur j, int numeroEtape, int numeroDefi){

        //Augmentation progressive (et aléatoire) de la taille des labyrinthes en fonction de la progression du joueur
        Random randomNumbers = new Random();
        int h = H+randomNumbers.nextInt(numeroDefi+numeroEtape);
        int l = L+randomNumbers.nextInt(numeroDefi+numeroEtape);

        // dans le cas où nous voudrions augmenter la difficulté en fonction de la progression du joueur.
        /*Difficulty d = switch (numeroDefi) {
            case 1, 2, 3 -> Difficulty.EASY;
            case 4, 5, 6 -> Difficulty.MEDIUM;
            default -> Difficulty.HARD;
        };*/

        //Choix normal de la difficulté en fonction de l'étape réussie
        Difficulty d = switch(numeroEtape) {
            case 1 -> Difficulty.EASY;
            case 2 -> Difficulty.MEDIUM;
            default -> Difficulty.HARD;
        };

        this.defi=numeroDefi;
        this.etape=numeroEtape;
//        return new Labyrinthe(h, l, new Case(0, 0), new Case(l, h), 1, d);
        return new Labyrinthe(h,l,d);

    }

    public boolean checkIfCanEtape(int numEtape){
        return numEtape <= j.dispoEtape();
    }

    public void loadJoueur(String nom){
        try {
            GameMaster.j=Joueur.Load(nom);
        }catch (FileNotFoundException e) {
            System.err.println("Ce joueur n'existe pas");
        }catch (ClassNotFoundException e){
            System.err.println(e.getMessage());
        }catch (IOException e){
            System.err.println(e.getMessage());
        }
    }


}
