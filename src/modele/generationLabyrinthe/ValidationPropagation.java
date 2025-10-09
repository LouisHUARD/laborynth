package modele.generationLabyrinthe;

import modele.gestionPartie.Case;

import java.util.Set;

public class ValidationPropagation {
    Set<Case> chemin;
    private int bestSteps;
    public ValidationPropagation(GenLabyrinthe gl){
        chemin.add(gl.getDepart());
        bestSteps=0;
        int length= chemin.size();
    }
}
