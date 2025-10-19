package modele.generationLabyrinthe.validation;

import modele.generationLabyrinthe.GenLabyrinthe;
import modele.gestionPartie.Case;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ValidationPropagation {
    private Set<Case> chemin;
    private int bestSteps;
    private List<Case> voisins;
    private boolean valid;
    private GenLabyrinthe lab;
    public ValidationPropagation(GenLabyrinthe gl){
        this.lab=gl;
        chemin= new HashSet<>();
        chemin.add(gl.getDepart());
        voisins= new ArrayList<>();
        bestSteps=0;
        int lengthControl=0;
        while(lengthControl!=chemin.size() && !chemin.contains(gl.getArrivee())){
            lengthControl=chemin.size();
            for(Case c : chemin){
                chemin.addAll(this.getVoisins(c));
            }
            bestSteps++;
        }

        valid= chemin.contains(gl.getArrivee());
    }

    public ArrayList<Case> getVoisins(Case c){
        ArrayList<Case> voisins= new ArrayList<>();
        int x= c.getX();int y= c.getY();
        int[] contour = new int[]{-1,0,1};
        for(int i : contour) {
            for (int j : contour) {
                if ((i == 0 && j != 0) || (i != 0 && j == 0)) {
                    if (!lab.getResult()[i][j]) {
                        voisins.add(new Case(i, j));
                    }
                }
            }
        }
        return voisins;
    }

    public boolean isValid(){return this.valid;}
    public int getBestSteps(){return this.bestSteps;}


}
