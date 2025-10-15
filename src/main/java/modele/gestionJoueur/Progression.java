package modele.gestionJoueur;

import java.io.Serializable;
import java.util.ArrayList;

public class Progression implements Serializable{
    private ArrayList<Etape> etapes;

    public Progression(){
        for (int i = 0; i < 5; i++){
            this.etapes.add(new Etape());
        }
    }


}
