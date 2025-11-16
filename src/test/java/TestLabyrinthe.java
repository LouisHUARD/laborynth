import modele.gestionPartie.Case;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Direction;
import modele.gestionPartie.Labyrinthes.LabyrintheImparfait;

import org.junit.jupiter.api.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class TestLabyrinthe {

    private LabyrintheImparfait lab;
    private boolean[][] maze;
    private Case depart;
    private Case arrivee;


    @BeforeEach
    void setup(){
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
    @DisplayName("Vérifie la fonction isWall")
    void testIsWall(){
        assertFalse(lab.isWall(0,0), "La première case n'est pas un mur, donc false");
        assertTrue(lab.isWall(0,3), "Ces coordonnées correspondent à un mur, donc true");
    }

    @Test
    @DisplayName("Vérifie la fonction setWall")
    void testSetWall(){
        assertFalse(lab.setWall(0,3), "Il y a déjà un mur à ces coordonnées, impossible de changer l'état, donc renvoie false");
        assertTrue(lab.setWall(0,2), "Il n'y avait auparavant pas de mur à ces coordonées, le fait d'en placer un renvoie true");
    }

    @Test
    @DisplayName("Vérifie la fonction isExit")
    void testIsExit(){
        assertFalse(lab.isExit(0,0), "Cette case n'est pas la sortie, doit renvoyer false");
        assertTrue(lab.isExit(4,4), "Cette case est la sortie, doit renvoyer True");
    }

    @Test
    @DisplayName("Vérifie la fonction isWithinMaze")
    void testIsWithinMaze(){
        assertFalse(lab.isWithinMaze(6,6), "Cette case n'existe pas étant donné qu'elle est en dehors du labi, doit renvoyer false");
        assertTrue(lab.isWithinMaze(1,4),"Cette case existe, doit renvoyer True");
    }

    @Test
    @DisplayName("Verifie la fonction getwidth")
    void testGetwidth(){
        assertEquals(5,lab.getWidth());
    }

    @Test
    @DisplayName("Vérifie la fonction getHeight")
    void testGetHeight(){
        assertEquals(5,lab.getHeight());
    }

    @Test
    @DisplayName("Vérifie la fonction movePlayer")
    void testMovePlayer(){
        assertTrue(lab.movePlayer(Direction.RIGHT), "au point de départ, le joueur peut se déplacer vers la droite");
        assertTrue(lab.movePlayer(Direction.LEFT), "Retour au point de départ possible");
        assertFalse(lab.movePlayer(Direction.LEFT),"Se déplacer vers la gauche au point de départ ferait sortir du labyrinthe, mouvement impossible donc false");
        lab.setWall(0,1);
        assertFalse(lab.movePlayer(Direction.RIGHT),"La case étant devenue un mur, il est désmorais impossible de s'y déplacer");
    }

    @Test
    @DisplayName("Vérifie la fonction mazeOver")
    void testMazeIsOver(){
        assertFalse(lab.mazeOver(), "Un joueur au point de départ n'a pas terminé le labyrinthe");
        lab.movePlayer(Direction.RIGHT);
        assertFalse(lab.mazeOver(), "Un joueur quelque part dans le labyrinthe n'a pas terminé celui-ci");

        //Déplacer le joueur à la sortie
        lab.movePlayer(Direction.LEFT);
        for(int i = 0; i < 5; i++){
            lab.movePlayer(Direction.DOWN);
        }
        for(int i = 0; i < 4; i++){
            lab.movePlayer(Direction.RIGHT);
        }

        assertTrue(lab.mazeOver(),"Le joueur à l'arrivée à terminé le labyrinthe");
    }

    //Test venant de ParcoursLargeurTest
    @Test
    @DisplayName("Vérifie le bon fonctionnement de getNeighbors()")
    void testGetNeighbors() {

        // Case (0,0) -> voisins (0,1) et (1,0)
        List<Case> neighbors00 = lab.getNeighbors(new Case(0, 0));
        assertTrue(neighbors00.contains(new Case(0, 1)));
        assertTrue(neighbors00.contains(new Case(1, 0)));
        assertEquals(2, neighbors00.size());

        // Case (2,2) -> voisins (2,1), (3,2)
        List<Case> neighbors22 = lab.getNeighbors(new Case(2, 2));
        assertTrue(neighbors22.contains(new Case(2, 1)));
        assertTrue(neighbors22.contains(new Case(3, 2)));
        assertEquals(4, neighbors22.size()); // Changement de 2 par 4.
    }

    @Test
    @DisplayName("Vérifie le bon fonctionnement de EmptyNeighbors")
    void testGetEmptyNeighbors() {
        List<Case> neighbors = lab.getEmptyNeighbors(new Case(2,2));

        assertTrue(neighbors.contains(new Case(2,1))); // pas mur
        assertTrue(neighbors.contains(new Case(3,2))); // pas mur
        assertEquals(2, neighbors.size());
    }


}
