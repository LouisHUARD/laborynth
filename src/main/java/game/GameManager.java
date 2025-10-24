package game;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Random;

import modele.generationLabyrinthe.Generators.MazeGenerator;
import modele.generationLabyrinthe.LabyrintheType;
import modele.generationLabyrinthe.SimpleMazeFactory;
import modele.gestionPartie.*;
import modele.gestionJoueur.*;


public class GameManager {

    private static GameManager gameManager;

    private static final int H = 10;
    private static final int L = 10;

    private final SimpleMazeFactory SMF=new SimpleMazeFactory();
    private Joueur joueur;
    private static LabyrintheGenerique actuel;

    private int etape;
    private int defi;

    private boolean modeProgression;

    public Joueur getJoueurActif() {
        return joueur;
    }
    public LabyrintheGenerique getMazeActif() {
        return actuel;
    }

    /**
     * génère un labyrinthe "Libre" en fonction des paramètres choisis
     * @param l la largeur du labyrinthe
     * @param h la hauteur du labyrinthe
     * @param d la difficulté du labyrinthe
     * @return le labyrinthe généré en fonction des paramètres
     */
    public LabyrintheGenerique lancePartieLibre(int l, int h, Difficulty d, MazeGenerator generator){

        this.modeProgression=false;
        return SMF.makeMaze(h,l,d,generator, LabyrintheType.BASIQUE);
//        return new Labyrinthe(h, l, new Case(0, 0), new Case(l, h), 1, d);

    }

    /**
     * Attribue la médaille si et seulement si le joueur à amélioré son score
     * @param m la médaille à attribuer
     */
    public void attributeMedal(Medal m){
        if(joueur.getMedal(this.etape,this.defi).getLEVEL() < m.getLEVEL()){
            joueur.setMedal(etape,defi,m);
        }
        joueur.save();
    }

    /**
     * Lance un labyrinthe en fonction d'une progression précise
     * @param numeroEtape le numéro de l'étape du joueur
     * @param numeroDefi le numéro du défi du joueur
     * @return le labyrinthe généré correspondant
     */
    public LabyrintheGenerique lancerLabyrintheProgression(int numeroEtape, int numeroDefi, MazeGenerator generator){


        int h;
        int l;
        switch (numeroEtape){
            case 0:
                h=10;
                l=15;
                break;
            case 1:
                h=15;
                l=20;
                break;
            default:
                h=20;
                l=20;
                break;
        }

        // dans le cas où nous voudrions augmenter la difficulté en fonction de la progression du joueur.
        /*Difficulty d = switch (numeroDefi) {
            case 1, 2, 3 -> Difficulty.EASY;
            case 4, 5, 6 -> Difficulty.MEDIUM;
            default -> Difficulty.HARD;
        };*/

        //Choix normal de la difficulté en fonction de l'étape réussie
        Difficulty d = switch(numeroEtape) {
            case 0 -> Difficulty.EASY;
            case 1 -> Difficulty.MEDIUM;
            default -> Difficulty.HARD;
        };

        this.defi=numeroDefi;
        this.etape=numeroEtape;

        this.modeProgression=true;
//        return new Labyrinthe(h, l, new Case(0, 0), new Case(l, h), 1, d);
        return SMF.makeMaze(h,l,d,generator, LabyrintheType.BASIQUE);

    }


    /**
     * Permet s'il est possible de faire une étape selon les règles établies par le sujet
     * @param numEtape
     * @return un boolean, true si possible false sinon
     */
    public boolean checkIfCanEtape(int numEtape){
        return numEtape <= joueur.dispoEtape();
    }

    /**
     * créé un nouveau joueur à partir d'un nom et l'attribue à la classe
     * @param nom
     */
    public void createJoueur(String nom){
        joueur = new Joueur(nom);
    }

    /**
     * Permet de charger un joueur et de l'attribuer à la classe
     * @param nom Le nom du joueur à charger
     */
    public void loadJoueur(String nom){
        try {
            this.joueur=Joueur.Load(nom);
        }catch (FileNotFoundException e) {
            System.err.println("Ce joueur n'existe pas");
        }catch (ClassNotFoundException e){
            System.err.println(e.getMessage());
        }catch (IOException e){
            System.err.println(e.getMessage());
        }
    }

    public void setDefi(int defi) {
        this.defi = defi;
    }

    public int getDefi() {
        return defi;
    }

    public void setEtape(int etape) {
        this.etape = etape;
    }

    public int getEtape() {
        return etape;
    }
    public boolean isModeProgression() {
        return modeProgression;
    }

    public static GameManager getInstance(){
        if(gameManager==null){
            gameManager=new GameManager();
        }
        return gameManager;
    }

}
