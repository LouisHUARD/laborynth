package modele.gestionJoueur;

import java.io.Serializable;

public class Etape implements Serializable{
    private Medal[] resulats;

    public Etape() {
        this.resulats = new Medal[3];
        for (int i = 0; i < 3; i++){
            this.resulats[i] = null;
        }
    }

    public Medal getMedal(int i){
        return resulats[i];
    }
    public void setMedal(Medal m, int i){
        this.resulats[i]=m;
    }

}
