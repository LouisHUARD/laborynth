package modele.gestionJoueur;

import java.io.Serializable;

public class Etape implements Serializable{
    private Medal[] resulats;
    private final int CHALLENGENUMBER=3;
    public Etape() {
        this.resulats = new Medal[CHALLENGENUMBER];
        for (int i = 0; i < resulats.length; i++){
            this.resulats[i] = null;
        }
    }

    public Medal[] getResulats() {
        return resulats;
    }

    public Medal getMedal(int i){
        return resulats[i];
    }
    public void setMedal(Medal m, int i){
        this.resulats[i]=m;
    }

}
