package vue.maze;

import controleur.maze.MazeMaker.EditMode;
import controleur.maze.MazeMaker.MazeMakerEditorController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import modele.gestionPartie.Case;
import modele.gestionPartie.Labyrinthes.SuperMazeMaker;

public class VueMazeMakerEditor extends VueMazeEditor {

    private final MazeMakerEditorController controller;
    private final SuperMazeMaker modele;
    private TextField nameField;

    private Rectangle[][] gridCells;
    private final int CELL_SIZE = 30;

    public VueMazeMakerEditor() {
        this.modele = new SuperMazeMaker();
        this.controller = new MazeMakerEditorController(modele, this);
        this.scene = new Scene(buildEditorRoot(), 900, 700);
    }

    @Override
    public Scene getScene() {
        return this.scene;
    }

    private VBox buildEditorRoot() {
        VBox root = new VBox();
        root.setAlignment(Pos.CENTER);
        root.setSpacing(20);
        root.setPadding(new Insets(20));

        HBox mainContainer = new HBox();
        mainContainer.setAlignment(Pos.CENTER);
        mainContainer.setSpacing(30);

        GridPane grid = buildEditableMaze();
        VBox tools = buildToolbox();

        mainContainer.getChildren().addAll(grid, tools);

        root.getChildren().add(mainContainer);
        return root;
    }

    private GridPane buildEditableMaze() {
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setPadding(new Insets(10));
        grid.setHgap(0);
        grid.setVgap(0);

        int h = Math.max(1, modele.getHeight());
        int w = Math.max(1, modele.getWidth());

        gridCells = new Rectangle[h][w];

        for (int i = 0; i < h; i++) {
            for (int j = 0; j < w; j++) {

                Rectangle cell = new Rectangle(CELL_SIZE, CELL_SIZE);
                cell.setStroke(Color.GRAY);
                cell.setStrokeWidth(1);

                updateCellColor(cell, i, j);

                final int ligne = i;
                final int colonne = j;

                cell.setOnMouseClicked(e -> {
                    controller.onCellClick(ligne, colonne);
                    // Met à jour le modèle via le controller ; ensuite rafraîchit l'affichage
                    updateCellColor(cell, ligne, colonne);
                });

                grid.add(cell, colonne, ligne);
                gridCells[i][j] = cell;
            }
        }

        return grid;
    }

    private VBox buildToolbox() {
        VBox box = new VBox();
        box.setAlignment(Pos.TOP_CENTER);
        box.setSpacing(15);
        box.setPadding(new Insets(10));

        Label title = new Label("Outils de création");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Button murBtn = new Button("Mur");
        Button entreeBtn = new Button("Entrée");
        Button sortieBtn = new Button("Sortie");

        Label nameLabel = new Label("Nom du labyrinthe:");
        nameField = new TextField(modele.getName());
        nameField.setPromptText("Entrez un nom pour le labyrinthe");

        box.getChildren().addAll(nameLabel, nameField);

        Button saveBtn = new Button("Sauvegarder");

        murBtn.setOnAction(e -> controller.setMode(EditMode.DRAW));
        entreeBtn.setOnAction(e -> controller.setMode(EditMode.ENTRANCE));
        sortieBtn.setOnAction(e -> controller.setMode(EditMode.EXIT));
        saveBtn.setOnAction(e -> controller.saveLabyrinthe(nameField.getText().trim()));

        box.getChildren().addAll(title, murBtn, entreeBtn, sortieBtn, saveBtn);

        return box;
    }

    public void updateCellColor(Rectangle cell, int ligne, int colonne) {
        boolean mur = modele.isWall(ligne, colonne);

        if (modele.getEntrance() != null && modele.getEntrance().equals(new Case(ligne, colonne))) {
            cell.setFill(Color.LIGHTGREEN);
            return;
        }

        if (modele.getExit() != null && modele.getExit().equals(new Case(ligne, colonne))) {
            cell.setFill(Color.RED);
            return;
        }

        cell.setFill(mur ? Color.BLACK : Color.WHITE);
    }

    public void redraw() {
        if (gridCells == null) return;
        for (int i = 0; i < modele.getHeight(); i++) {
            for (int j = 0; j < modele.getWidth(); j++) {
                updateCellColor(gridCells[i][j], i, j);
            }
        }
    }
}
