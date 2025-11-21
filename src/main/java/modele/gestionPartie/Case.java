package modele.gestionPartie;

import java.io.Serializable;
import java.util.Objects;
import java.util.Random;

public class Case implements Serializable {
    private int ligne,colonne;

    public Case(int ligne, int colonne){
        this.ligne=ligne;
        this.colonne=colonne;
    }
    public Case(int[] coord){
        this.ligne=coord[0];
        this.colonne=coord[1];
    }

    public int getLigne(){return ligne;}
    public int getColonne(){return colonne;}


    public int[] getCoords(){return new int[]{this.ligne,this.colonne};}

    public void setCoords(int newLigne, int newColonne){this.ligne=newLigne;this.colonne=newColonne;}

    @Override
    public boolean equals(Object o){
        if(o==null){return false;}
        if(this==o){return true;}
        if(!this.getClass().equals(o.getClass())){return false;}
        Case other=(Case)o;

        return other.getLigne()==this.ligne && other.getColonne()==colonne;
    }
    public static Case pickOtherRandomCase(Case c, int height, int width){
        Random rand = new Random();
        Case arrivee= new Case(rand.nextInt(height),rand.nextInt(width));
        while(arrivee.equals(c)){
            arrivee.setCoords(rand.nextInt(height),rand.nextInt(width));
        }
        return arrivee;
    }

    @Override
    public int hashCode() {
        return Objects.hash(ligne, colonne);
    }

    @Override
    public String toString() {
        return "("+this.ligne+","+this.colonne+")";
    }
}
