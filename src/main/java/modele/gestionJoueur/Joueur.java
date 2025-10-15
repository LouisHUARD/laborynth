package modele.gestionJoueur;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.time.LocalDate;

import modele.generationLabyrinthe.Difficulty;

public class Joueur implements Serializable{
    private final static String PATH = "./ressources";
    private String nom;
    private LocalDate derniereConnection;
    private Progression progression;

    public Joueur(String nom, Progression progression) {
        this.nom = nom;
        this.derniereConnection = LocalDate.now();
        this.progression = progression;
    }

    public String getName(){
        return this.nom;
    }

    public LocalDate getDernierConnexion(){
        return this.derniereConnection;
    }


    /**
     * Retourne la difficulté actuelle à laquelle les labyrinthe devraient être générés.
     */
    public Difficulty geDifficulty(){
        return null;
    }


    /**
     * Met à jour la date de connexion à la date actuelle.
     */
    public void majDate(){
        this.derniereConnection = LocalDate.now();
    }

    /**
     * Permet la sérialisation du Joueur avec son nom.
     */
    public void save(){

        try(ObjectOutputStream oos
            = new ObjectOutputStream(
                new FileOutputStream(new File(PATH, this.getName())))) {

            oos.writeObject(this);
            } catch(Exception e) {
                System.err.println(e.getMessage());
            }
        
    }


    /**
     * Permet le chargement d'un Joueur auparavant sérialisé.
     * La date de connexion de ce joueur sera mise à jour au moment du chargement.
     *
     * @throws Exception S'il est impossible de charger ce fichier
     */
    public static Joueur Load() throws Exception{

        try(ObjectInputStream ois
        = new ObjectInputStream(
            new FileInputStream(new File(PATH)))) {

                Joueur j = (Joueur)ois.readObject();

                j.majDate();

                return j;

        } catch(Exception e) {
            throw new Exception(e.getMessage(), e);
        }
    }

 
}