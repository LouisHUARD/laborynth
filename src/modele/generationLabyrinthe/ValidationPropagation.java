package modele.generationLabyrinthe;

import modele.gestionPartie.Case;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ValidationPropagation {
    Set<Case> chemin;
    private int bestSteps;
    List<Case> voisins;
    boolean valid;
    GenLabyrinthe lab;
    public ValidationPropagation(GenLabyrinthe gl){
        this.lab=gl;
        chemin= new HashSet<>();
        chemin.add(gl.getDepart());
        voisins= new ArrayList<>();
        bestSteps=0;
        int lengthControl=0;
        while(chemin.size()!=lengthControl && !chemin.contains(gl.getArrivee())){
            lengthControl=chemin.size();
            for(Case c : chemin){
                voisins= voisins(c);
                for(Case v : voisins){
                    if(chemin.add(v)){lengthControl++;}
                }
            }
            bestSteps++;
        }

        if(chemin.contains(gl.getArrivee())){valid=true;}else{valid=false;}
    }

    public ArrayList<Case> voisins(Case c){
        ArrayList<Case> voisins= new ArrayList<>();
        int x= c.getX();int y= c.getY();
        if(!lab.getResult()[x-1][y]){voisins.add(new Case(x-1,y));}
        if(!lab.getResult()[x+1][y]){voisins.add(new Case(x+1,y));}
        if(!lab.getResult()[x][y-1]){voisins.add(new Case(x,y-1));}
        if(!lab.getResult()[x][y+1]){voisins.add(new Case(x,y+1));}
        return voisins;
    }

    public boolean isValid(){return this.valid;}


}
