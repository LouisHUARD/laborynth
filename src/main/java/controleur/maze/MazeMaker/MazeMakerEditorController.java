package controleur.maze.MazeMaker;

import game.StageManager;

import modele.gestionPartie.Case;
import modele.gestionPartie.Labyrinthes.SuperMazeMaker;
import vue.maze.VueMazeMakerEditor;
import vue.vues_menu.VueMenuMazeMaker;

public class MazeMakerEditorController {

    private EditMode mode = EditMode.DRAW;
    private final SuperMazeMaker model;
    private final VueMazeMakerEditor vue;

    public MazeMakerEditorController(SuperMazeMaker model, VueMazeMakerEditor vue) {
        this.model = model;
        this.vue = vue;
    }

    public void setMode(EditMode mode) {
        this.mode = mode;
    }

    public void saveLabyrinthe(String name){
        model.setName(name);
        model.save();
        StageManager.getInstance().changeScene(new VueMenuMazeMaker().getScene());
    }

    public void onCellClick(int ligne, int colonne) {
        switch (mode) {
            case DRAW:
                model.toggleCell(ligne, colonne);
                break;

            case ENTRANCE:
                model.setEntrance(new Case(ligne, colonne));
                break;

            case EXIT:
                model.setExit(new Case(ligne, colonne));
                break;
        }

        vue.redraw();
    }
}
