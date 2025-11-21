package modele.gestionJoueur;

import javafx.scene.paint.Color;

import java.io.*;
import java.time.LocalDate;

public class Joueur implements Serializable{
    private final static String PATH = "src/main/resources/saves";
    private final String NOM;
    private String password;
    private LocalDate derniereConnection;
    private Progression progression;
        //private Parametres parametres = new Parametres(ScreenSize.FULL_SCREEN, Color.ORANGE);

    private static final long serialVersionUID = 1L;


    public Joueur(String nom,String password, Progression progression) {
        this.NOM = nom;
        this.password = password;
        this.derniereConnection = LocalDate.now();
        this.progression = progression;
    }

    public Joueur(String nom){
        this(nom,"", new Progression());
    }

    public String getName(){
        return this.NOM;
    }
    public String getPassword(){return this.password;}
    public void setPassWord(String pass){this.password=pass;}
    public LocalDate getDerniereConnexion(){
        return this.derniereConnection;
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