package modele.gestionPartie.Labyrinthes;

import modele.gestionPartie.Case;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.exceptions.MoveException;


import java.io.*;
import java.time.LocalDate;

public class SuperMazeMaker extends LabyrintheGenerique implements Serializable {

    private boolean[][] grille;

    private String name;
    private final static String PATH = "src/main/resources/saves/labyrinthe";
    private LocalDate dateCreation;


    public SuperMazeMaker() {
        this(10, 10);
    }

    public SuperMazeMaker(int width, int height) {
        super(width, height, new Case(0, 0), new Case(height - 1, width - 1), new Case(0, 0), Difficulty.EASY);
        this.grille = new boolean[height][width];
        this.name = "untitled";
        this.dateCreation = LocalDate.now();
    }


    public boolean isWall(int ligne, int colonne) {
        return grille[ligne][colonne];
    }

    public void toggleCell(int ligne, int colonne) {
        grille[ligne][colonne] = !grille[ligne][colonne];
    }

    public void setEntrance(Case entrance) {
        this.ENTRANCE.setCoords(entrance.getLigne(), entrance.getColonne());
        this.player.setCoords(entrance.getLigne(), entrance.getColonne());
    }


    public void setExit(Case exit) {
        this.EXIT.setCoords(exit.getLigne(), exit.getColonne());
    }

    @Override
    public boolean canMoveFromTo(int oldLigne, int oldColonne, int newLigne, int newColonne) {
        boolean withinMaze=this.isWithinMaze(newLigne,newColonne);
        boolean oneWall=this.isWall(oldLigne,oldColonne)||this.isWall(newLigne,newColonne);
        boolean adjacent=this.isAdjacent(oldLigne,oldColonne,newLigne,newColonne);
        return withinMaze && !oneWall && adjacent;
    }

    @Override
    public void checkMove(int oldLigne, int oldColonne, int newLigne, int newColonne) throws MoveException {
        super.checkMove(oldLigne,oldColonne,newLigne,newColonne);
        if(this.isWall(newLigne,newColonne)){
            throw new MoveException("Déplacement dans un mur");
        }
    }



    @Override
    public void flushMaze() {
        for (int i = 0; i < height; i++)
            for (int j = 0; j < width; j++)
                grille[i][j] = false;
    }

    @Override
    public void fillMaze() {
        for (int i = 0; i < height; i++)
            for (int j = 0; j < width; j++)
                grille[i][j] = true;
    }

    @Override
    public boolean isNull() {
        return grille == null || grille.length == 0;
    }

    // Sérialisation
    public void majDate() {
        this.dateCreation = LocalDate.now();
    }

    public void save() {

        this.majDate();
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(new File(PATH, this.name + ".labi")))) {
            oos.writeObject(this);
        } catch (Exception e) {
            System.err.println("Erreur sauvegarde: " + e.getMessage());
        }
    }

    public static SuperMazeMaker Load(String nom) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(new File(PATH, nom)))) {
            SuperMazeMaker s = (SuperMazeMaker) ois.readObject();
            if (s.observers == null) s.observers = new java.util.ArrayList<>();
            return s;
        }
    }

    public LocalDate getDerniereConnection() { return dateCreation; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }



//debug pour la sérialisation
    /*public static void main(String[] args) {
        try {
            // Création d’un labyrinthe
            SuperMazeMaker maze = new SuperMazeMaker(5, 5);
            maze.toggleCell(1, 1); // place un mur
            maze.setEntrance(new Case(0, 0));
            maze.setExit(new Case(4, 4));
            maze.name = "testMaze";

            // Sauvegarde
            maze.save();

            // Chargement
            SuperMazeMaker loaded = SuperMazeMaker.Load("testMaze.labi");

            // Vérifications
            System.out.println("Width : " + loaded.getWidth()); // doit être 5
            System.out.println("Height : " + loaded.getHeight()); // doit être 5
            System.out.println("Entrance : " + loaded.getEntrance().getLigne() + "," + loaded.getEntrance().getColonne()); // 0,0
            System.out.println("Exit : " + loaded.getExit().getLigne() + "," + loaded.getExit().getColonne()); // 4,4
            System.out.println("Mur en 1,1 : " + loaded.isWall(1,1)); // true

            // Vérifie que les observers existent
            System.out.println("Observers init : " + (loaded.observers != null));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }*/


}
