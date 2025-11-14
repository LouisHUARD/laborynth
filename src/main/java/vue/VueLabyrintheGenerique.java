package vue;

import modele.gestionPartie.LabyrintheGenerique;

public interface VueLabyrintheGenerique extends IVue {
    void updateWin(LabyrintheGenerique modele);
    void updateMove(int x, int y,LabyrintheGenerique modele);
}
