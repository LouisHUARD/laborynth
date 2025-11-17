import modele.generationLabyrinthe.parcours.ParcoursProfondeur;
import modele.gestionPartie.Case;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Labyrinthes.LabyrintheImparfait;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;


public class ParcoursProfondeurTest {

    private LabyrintheImparfait lab;
    private boolean[][] maze;
    private boolean[][] notValidMaze;
    private Case depart;
    private Case arrivee;

    /**
     * Labyrinthes de test 5x5 :
     * Premier labyrinthe, la sortie est accessible
     * F = false (chemin libre)
     * T = true (mur)
     *   0 1 2 3 4
     * 0 F F F T F
     * 1 F T T T T
     * 2 F F F T F
     * 3 F T F F F
     * 4 F F F F F
     * Deuxième labyrinthe, sortie inaccessible donc non valide
     *    0 1 2 3 4
     *  0 F T F F F
     *  1 F T T F T
     *  2 F T F F T
     *  3 F T F T T
     *  4 F T F F F
     */
    @BeforeEach
    void setUp() {
        maze = new boolean[][]{
                {false, false, false, true, false},
                {false, true,  true,  true,  true},
                {false, false, false, true,  false},
                {false, true,  false, false, false},
                {false, false, false, false, false}
        };
        notValidMaze= new boolean[][]{
                {false,true,false,false,false},
                {false,true,true,false,true},
                {false,true,false,false,true},
                {false,true,false,true,true},
                {false,true,false,false,false}};
        lab = new LabyrintheImparfait(5,5, Difficulty.EASY);
        lab.setMaze(maze);
        depart = new Case(0, 0);
        arrivee = new Case(4, 4);
    }

    @Test
    @DisplayName("Vérifie le marquage correct des cases")
    void testMarkCell() {
        ParcoursProfondeur dfs = new ParcoursProfondeur(lab);
        List<Case> onePath = dfs.getOneValidPath(lab);

        assertFalse(dfs.isMarked(0,4));
        assertTrue(dfs.isMarked(lab.getEntrance()));
        assertTrue(dfs.isMarked(lab.getExit()));

    }


    @Test
    @DisplayName("Vérifie l'existence d'un chemin")
    void testGetOnePath() {
        ParcoursProfondeur dfs = new ParcoursProfondeur(lab);
        List<Case> path = dfs.getOneValidPath(lab);
        assertNotNull(path);
        assertEquals(depart, path.get(0), "Le chemin doit commencer par la case de départ");
        assertEquals(arrivee, path.get(path.size() - 1), "Le chemin doit se terminer à la case d'arrivée");

        lab.setMaze(notValidMaze);
        dfs= new ParcoursProfondeur(lab);
        assertEquals(0,dfs.getOneValidPath(lab).size());

    }

//    @Test
//    @DisplayName("Vérifie le bon fonctionnement de getCaseVoisine()")
//    void testgetCaseVoisine() {
//        ParcoursProfondeur dfs = new ParcoursProfondeur(lab);
//        Case neighbor = dfs.getCaseVoisine(new Case(0, 0),lab);
//        assertNotNull(neighbor);
//        neighbor = dfs.getCaseVoisine(new Case(0,4),lab);
//        assertNull(neighbor);
//        neighbor = dfs.getCaseVoisine(new Case(0,2),lab);
//        assertEquals(new Case(0,1), neighbor);
//
//    }


}
