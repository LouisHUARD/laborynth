package vue.vues_menu;

import controleur.menu.MazeMakerMenuController;
import game.StageManager;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import modele.gestionPartie.Labyrinthes.SuperMazeMaker;
import vue.IVue;
import vue.maze.maze_rectangle.VueLabyrintheTotale;
import vue.style.StyleEffects;

public class VueMenuMazeMaker implements IVue {

    private Scene scene;
    private final MazeMakerMenuController controller;

    public VueMenuMazeMaker() {
        this.controller = new MazeMakerMenuController();
        this.scene = buildScene();
        StyleEffects.applyCSS(this,scene,"/style.css");
    }

    private Scene buildScene() {
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));

        ListView<String> listView = new ListView<>();
        listView.getItems().addAll(controller.listSavedLabyrinths());

        Button loadBtn = new Button("Charger le labyrinthe");
        loadBtn.setOnAction(e -> {
            String selected = listView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                try {

                    SuperMazeMaker loadedMaze = SuperMazeMaker.Load(selected + ".labi");

                    VueLabyrintheTotale playableView = new VueLabyrintheTotale(loadedMaze);


                    StageManager.getInstance().changeScene(playableView.getMazeScene());

                } catch (Exception err) {
                    System.err.println("Impossible de charger le labyrinthe : " + err.getMessage());

                }
            }
        });



        Button createBtn = new Button("Créer un nouveau labyrinthe");
        createBtn.setOnAction(e -> controller.createNewLabyrinth());

        root.getChildren().addAll(listView, loadBtn, createBtn);

        return new Scene(root, 400, 500);
    }

    @Override
    public Scene getScene() {
        return scene;
    }
}



