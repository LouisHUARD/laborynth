package modele.gestionJoueur;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

public class Progression implements Serializable, Iterable<Etape>{
    private ArrayList<Etape> etapes;

    public Progression(int nb){
        for (int i = 0; i < nb; i++){
            this.etapes.add(new Etape());
        }
    }

    public Progression(){
        for (int i = 0; i < 2; i++){
            this.etapes.add(new Etape());
        }
    }

    public Etape getEtape(int i){
        return this.etapes.get(i);
    }

    public int length(){
        return etapes.size();
    }

    @Override
    public Iterator<Etape> iterator() {
        return etapes.iterator();
    }



}
