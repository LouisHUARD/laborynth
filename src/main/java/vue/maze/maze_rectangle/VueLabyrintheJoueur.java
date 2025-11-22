package vue.maze.maze_rectangle;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import modele.gestionPartie.Case;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;
import vue.maze.VueLabyrinthe;

public class VueLabyrintheJoueur extends VueLabyrinthe {
    private Canvas mazeCanvas;
    private Canvas playerCanvas;
    private double caseDim;
    private double wallWidth;
    
    private double totalWidth;
    private double totalHeight;

    public VueLabyrintheJoueur(LabyrintheGenerique modele) {
        super(modele);
    }

    @Override
    public VBox makeMazeLayer(LabyrintheGenerique modele) {
        VBox mazeLayer = new VBox();
        mazeLayer.setAlignment(Pos.CENTER);
        mazeLayer.setSpacing(20);
        mazeLayer.setPadding(new Insets(20));

        if (modele.isNull() || modele.getWidth() == 0) {
            mazeLayer.getChildren().add(new Label("Erreur : Labyrinthe vide."));
            return mazeLayer;
        }
        double targetW = 1000;
        double targetH = 600;
        double ratioMurCase = 0.15; 
        double cellsX = modele.getWidth();
        double cellsY = modele.getHeight();
        
        double rawCellW = targetW / (cellsX * (1 + ratioMurCase) + ratioMurCase);
        double rawCellH = targetH / (cellsY * (1 + ratioMurCase) + ratioMurCase);
        this.caseDim = Math.min(rawCellW, rawCellH);
        this.caseDim = Math.max(2.0, this.caseDim); 
        
        this.wallWidth = Math.max(1.0, this.caseDim * ratioMurCase);
        this.totalWidth = (cellsX * (caseDim + wallWidth)) + wallWidth;
        this.totalHeight = (cellsY * (caseDim + wallWidth)) + wallWidth;

        StackPane canvasContainer = new StackPane();
        canvasContainer.setStyle("-fx-background-color: #eee; -fx-border-color: #333; -fx-border-width: 2px;");
        canvasContainer.setMaxSize(totalWidth, totalHeight);

        this.mazeCanvas = new Canvas(totalWidth, totalHeight);
        this.playerCanvas = new Canvas(totalWidth, totalHeight);

        canvasContainer.getChildren().addAll(this.mazeCanvas, this.playerCanvas);
        dessinerLabyrintheStatique(modele);
        dessinerJoueur(modele.getPlayer().getLigne(), modele.getPlayer().getColonne());

        HBox bottomContainer = new HBox();
        bottomContainer.setAlignment(Pos.CENTER);
        bottomContainer.setSpacing(30);

        GridPane moveButtons = this.controlleur.makeMoveButtons();
        Label affichagePas = this.controlleur.makeStepCounter();
        affichagePas.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: black;");

        bottomContainer.getChildren().addAll(moveButtons, affichagePas);

        mazeLayer.getChildren().addAll(canvasContainer, bottomContainer);
        VBox.setVgrow(canvasContainer, Priority.ALWAYS);

        return mazeLayer;
    }

    private void dessinerLabyrintheStatique(LabyrintheGenerique modele) {
        GraphicsContext gc = mazeCanvas.getGraphicsContext2D();
        
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, totalWidth, totalHeight);

        gc.setFill(Color.BLACK);

        int w = modele.getWidth();
        int h = modele.getHeight();

        try {
            for (int y = 0; y <= h; y++) {
                for (int x = 0; x <= w; x++) {
                    double px = wallWidth + x * (caseDim + wallWidth);
                    double py = wallWidth + y * (caseDim + wallWidth);
                    double wallPxX = x * (caseDim + wallWidth);
                    double wallPxY = y * (caseDim + wallWidth);
                    if (x < w) {
                        boolean isBorder = (y == 0 || y == h);
                        boolean isWall = isBorder;
                        if (!isBorder) isWall = !modele.canMoveFromTo(y - 1, x, y, x);
                        if (isBorder && isStartOrExit(modele, (y == 0 ? 0 : h - 1), x)) isWall = false;

                        if (isWall) gc.fillRect(wallWidth + wallPxX, wallPxY, caseDim, wallWidth);
                    }
                    if (y < h) {
                        boolean isBorder = (x == 0 || x == w);
                        boolean isWall = isBorder;
                        if (!isBorder) isWall = !modele.canMoveFromTo(y, x - 1, y, x);
                        if (isBorder && isStartOrExit(modele, y, (x == 0 ? 0 : w - 1))) isWall = false;

                        if (isWall) gc.fillRect(wallPxX, wallWidth + wallPxY, wallWidth, caseDim);
                    }
                    if (x < w + 1 && y < h + 1) {
                        gc.fillRect(wallPxX, wallPxY, wallWidth, wallWidth);
                    }
                }
            }
        } catch (Exception e) {}
        colorierCase(gc, modele.getEntrance(), Color.LIGHTGREEN);
        colorierCase(gc, modele.getExit(), Color.LIGHTPINK);
    }

    private void dessinerJoueur(int ligne, int colonne) {
        GraphicsContext gc = playerCanvas.getGraphicsContext2D();
        gc.clearRect(0, 0, totalWidth, totalHeight);
        double px = wallWidth + colonne * (caseDim + wallWidth);
        double py = wallWidth + ligne * (caseDim + wallWidth);
        gc.setFill(Color.RED);
        double offset = caseDim * 0.15; 
        gc.fillOval(px + offset, py + offset, caseDim - offset * 2, caseDim - offset * 2);
    }

    private void colorierCase(GraphicsContext gc, Case c, Color color) {
        if (c == null) return;
        double px = wallWidth + c.getColonne() * (caseDim + wallWidth);
        double py = wallWidth + c.getLigne() * (caseDim + wallWidth);
        gc.setFill(color);
        gc.fillRect(px, py, caseDim, caseDim);
    }
    
    private boolean isStartOrExit(LabyrintheGenerique m, int l, int c) {
        if (m.getEntrance() != null && m.getEntrance().getLigne() == l && m.getEntrance().getColonne() == c) return true;
        if (m.getExit() != null && m.getExit().getLigne() == l && m.getExit().getColonne() == c) return true;
        return false;
    }

    @Override
    public void updateMove(int x, int y, LabyrintheGenerique modele) {
        dessinerJoueur(x, y);
        this.controlleur.updateStepCount();
    }

    @Override
    public void updateWin(LabyrintheGenerique modele) {
        this.mazeScene.setOnKeyPressed(null);
        GraphicsContext gc = playerCanvas.getGraphicsContext2D();
        gc.clearRect(0, 0, totalWidth, totalHeight);
        
        double px = wallWidth + modele.getPlayer().getColonne() * (caseDim + wallWidth);
        double py = wallWidth + modele.getPlayer().getLigne() * (caseDim + wallWidth);
        double offset = caseDim * 0.15;
        
        gc.setFill(Color.GOLD);
        gc.fillOval(px + offset, py + offset, caseDim - offset * 2, caseDim - offset * 2);
        
        this.mazeStack.getChildren().add(this.generateVictoryScene(modele));
    }
}