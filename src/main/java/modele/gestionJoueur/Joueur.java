package modele.gestionJoueur;

import javafx.scene.paint.Color;

import java.io.*;
import java.time.LocalDate;

/**
 * La classe Joueur représente un profil utilisateur de notre application
 * avec la possibilité de sauvegarder et charger ses données, ainsi que suivre
 * son avancée via des médailles attribuées à chaque épreuve du mode progression.
 * Cette classe est sérialisable, ce qui permet de sauvegarder ses instances
 * sur le disque pour être rechargées ultérieurement.
 */
public class Joueur implements Serializable{
    /**
     * Une constante représentant un lien menant vers le dossier contenant les sauvegardes de tous les joueurs.
     */
    private final static String PATH = "src/main/resources/saves";
    private final String NOM;
    private Progression progression;
        //private Parametres parametres = new Parametres(ScreenSize.FULL_SCREEN, Color.ORANGE);

    private static final long serialVersionUID = 1L;


    public Joueur(String nom, Progression progression) {
        this.NOM = nom;
        this.progression = progression;
    }

    public Joueur(String nom){
        this(nom, new Progression());
    }

    public String getName(){
        return this.NOM;
    }
    public static String getPath(){return PATH;}
    public Progression getProgression(){return progression;}

   // public Parametres getParametres(){return parametres;}

    /**
     * @return un tableaux des trois médailles de l'étape
     */
    public Medal[] getMedalEtape(Etape etape){
         return etape.getResulats();
    }

    public Medal[] getMedalEtape(int etapeNumber){
        return getMedalEtape(this.getEtape(etapeNumber));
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
        int nb = 1;
        for(int cpt=0; cpt<this.progression.length()-1;cpt++){
            Etape etape = this.progression.getEtape(cpt);
            for(int i = 0; i < 3; i++ ){
                if(etape.getMedal(i)!=null){
                    nb++;
                    break;
                }
            }
        }
        return nb;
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
                return j;

        }
    }

}