import modele.generationLabyrinthe.exceptions.UnreachablePlaceException;
import modele.generationLabyrinthe.parcours.ParcoursLargeur;
import modele.gestionPartie.Case;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Labyrinthes.LabyrintheImparfait;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;


public class ParcoursLargeurTest {

    private LabyrintheImparfait lab;
    private boolean[][] maze;
    private Case depart;
    private Case arrivee;

    /**
     * Labyrinthe de test 5x5 :
     * F = false (chemin libre)
     * T = true (mur)
     *
     *   0 1 2 3 4
     * 0 F F F F F
     * 1 F T T T F
     * 2 F F F T F
     * 3 F T F F F
     * 4 F F F F F
     *
     * Chemin le plus court entre (0,0) et (4,4) = longueur 8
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
        lab = new LabyrintheImparfait(5,5, Difficulty.EASY);
        lab.setMaze(maze);
        depart = new Case(0, 0);
        arrivee = new Case(4, 4);
    }

    @Test
    @DisplayName("Vérifie le calcul correct des distances")
    void testDistances() {
        ParcoursLargeur bfs = new ParcoursLargeur(lab, depart);
        int[][] distances = bfs.getDistances();

        // La case de départ doit avoir distance 0
        assertEquals(0, distances[0][0]);

        // Quelques valeurs connues (calculées à la main sur la grille)
        assertEquals(1, distances[0][1]);
        assertEquals(2, distances[0][2]);
        assertEquals(-1, distances[0][3]);
        assertEquals(8, distances[4][4]); // distance finale attendue
    }

    @Test
    @DisplayName("Vérifie la méthode isCaseReachable()")
    void testIsCaseReachable() {
        ParcoursLargeur bfs = new ParcoursLargeur(lab, depart);

        assertTrue(bfs.isCaseReachable(arrivee), "L'arrivée devrait être atteignable");
        assertFalse(bfs.isCaseReachable(new Case(1, 2)), "La case (1,2) est un mur, donc inatteignable");
        assertFalse(bfs.isCaseReachable(new Case(0, 3)), "La case (1,2) est un mur, donc inatteignable");

    }

    @Test
    @DisplayName("Vérifie la construction correcte du chemin")
    void testGetPathFromStart() {
        ParcoursLargeur bfs = new ParcoursLargeur(lab, depart);
        ArrayList<Case> path = bfs.getPathFromStart(arrivee);

        assertNotNull(path);
        assertEquals(depart, path.get(0), "Le chemin doit commencer par la case de départ");
        assertEquals(arrivee, path.get(path.size() - 1), "Le chemin doit se terminer à la case d'arrivée");
        assertEquals(9, path.size(), "Le chemin doit avoir 9 cases (8 mouvements)");
        assertThrows(UnreachablePlaceException.class,() ->bfs.getPathFromStart(new Case(0,4)));
    }

    @Test
    @DisplayName("Vérifie le bon fonctionnement de getNeighbors()")
    void testGetNeighbors() {
        ParcoursLargeur bfs = new ParcoursLargeur(lab, depart);

        // Case (0,0) -> voisins (0,1) et (1,0)
        ArrayList<Case> neighbors00 = bfs.getNeighbors(new Case(0, 0));
        assertTrue(neighbors00.contains(new Case(0, 1)));
        assertTrue(neighbors00.contains(new Case(1, 0)));
        assertEquals(2, neighbors00.size());

        // Case (2,2) -> voisins (2,1), (3,2)
        ArrayList<Case> neighbors22 = bfs.getNeighbors(new Case(2, 2));
        assertTrue(neighbors22.contains(new Case(2, 1)));
        assertTrue(neighbors22.contains(new Case(3, 2)));
        assertEquals(2, neighbors22.size());
    }


}