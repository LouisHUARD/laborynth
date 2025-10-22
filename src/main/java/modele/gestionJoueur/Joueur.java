package modele.gestionJoueur;

import java.io.*;
import java.time.LocalDate;

import modele.gestionPartie.Difficulty;

public class Joueur implements Serializable{
    private final static String PATH = "./ressources";
    private final String NOM;
    private LocalDate derniereConnection;
    private Progression progression;

    public Joueur(String nom, Progression progression) {
        this.NOM = nom;
        this.derniereConnection = LocalDate.now();
        this.progression = progression;
    }

    public Joueur(String nom){
        this(nom, new Progression());
    }

    public String getName(){
        return this.NOM;
    }

    public LocalDate getDernierConnexion(){
        return this.derniereConnection;
    }


    /**
     * @return un tableaux des trois médailles de l'étape
     */
    public Medal[] getMedalEtape(Etape etape){
            Medal[] medal = new Medal[3];
            for(int i = 0; i <3; i++){
                medal[i] = etape.getMedal(i);
            }
            return medal;
    }

    public Etape getEtape(int i){
        return this.progression.getEtape(i);
    }

    public Medal getMedal(int etape, int defi){
        return this.progression.getEtape(etape).getMedal(defi);
    }
    public void setMedal(int etape, int defi, Medal m){
        this.progression.getEtape(etape).setMedal(m,defi);
    }


    /**
     * @return le nombre d'etape valide
     * Une étape est considérée comme valide lorsqu'au moins un des trois labyrinthe possède une médaille non nulle.
     */
    public int dispoEtape(){
        int nb = 0;
        for(Etape e : this.progression){
            for(int i = 0; i < 3; i++ ){
                if(e.getMedal(i)!=null){
                    nb++;
                    break;
                }
            }
        }
        return nb;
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
    public static Joueur Load(String nom) throws FileNotFoundException,IOException,ClassNotFoundException {

        try(ObjectInputStream ois
        = new ObjectInputStream(
            new FileInputStream(new File(PATH, nom)))) {

                Joueur j = (Joueur)ois.readObject();

                j.majDate();

                return j;

        }
    }

}