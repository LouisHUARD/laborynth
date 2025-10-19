import java.util.Random;

import modele.gestionPartie.*;
import modele.gestionJoueur.*;


public class GameMaster {

    private static final int H = 10;
    private static final int L = 10;

    private static Joueur j;
    private static Labyrinthe actuel;

    public Labyrinthe lancePartieLibre(int l, int h, Difficulty d){
        return new Labyrinthe(l,h,d);
//        return new Labyrinthe(h, l, new Case(0, 0), new Case(l, h), 1, d);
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

//        return new Labyrinthe(h, l, new Case(0, 0), new Case(l, h), 1, d);
        return new Labyrinthe(h,l,d);

    }




}
