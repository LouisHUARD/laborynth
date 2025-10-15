package modele.generationLabyrinthe;

import modele.gestionPartie.Case;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ValidationLabyrinthe {

    public static int ValidationPropagation(GenLabyrinthe gl){

        Set<Case> chemin= new HashSet<>();
        chemin.add(gl.getDepart());
        List<Case> voisins= new ArrayList<>();
        int bestSteps=0;
        int lengthControl=0;
        while(lengthControl!=chemin.size() && !chemin.contains(gl.getArrivee())){
            lengthControl=chemin.size();
            for(Case c : chemin){
                chemin.addAll(ValidationLabyrinthe.getVoisins(gl,c));
            }
            bestSteps++;
        }

        if(chemin.contains(gl.getArrivee())){
            return bestSteps;
        }
        return 0;
    }

    public static ArrayList<Case> getVoisins(GenLabyrinthe gl,Case c){
        ArrayList<Case> voisins= new ArrayList<>();
        int x= c.getX();int y= c.getY();
        int[] contour = new int[]{-1,0,1};
        for(int i : contour) {
            for (int j : contour) {
                if ((i == 0 && j != 0) || (i != 0 && j == 0)) {
                    if (!gl.getResult()[i][j]) {
                        voisins.add(new Case(i, j));
                    }
                }
            }
        }
        return voisins;
    }

}
