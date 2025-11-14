package vue;

import javafx.scene.Scene;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;

public interface VueLabyrintheGenerique extends IVue {
    void updateWin(LabyrintheGenerique modele);
    void updateMove(int x, int y,LabyrintheGenerique modele);
}
