package vue;

import javafx.scene.Scene;
import modele.gestionPartie.LabyrintheGenerique;

public interface VueLabyrintheGenerique {
    void updateWin(LabyrintheGenerique modele);
    void updateMove(LabyrintheGenerique modele);

    Scene getMazeScene();
}
