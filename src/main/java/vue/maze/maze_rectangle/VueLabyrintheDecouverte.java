package vue.maze.maze_rectangle;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import modele.gestionPartie.Case;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;
import vue.maze.VueLabyrinthe;

import java.util.HashSet;
import java.util.Set;

public class VueLabyrintheDecouverte extends VueLabyrinthe {
    private Canvas mainViewCanvas;
    private Canvas miniMapCanvas;
    private WritableImage cachedMazeImage;
    private Canvas memoryCanvas;
    private double hdTotalWidth;
    private double hdTotalHeight;
    private double scaleFactor;
    private Set<Case> visitedCases;
    private final double HD_CASE_DIM = 20.0;
    private final double HD_WALL_WIDTH = 2.0;
    private int VISIBILITY_RADIUS;

    public VueLabyrintheDecouverte(LabyrintheGenerique modele, int range) {
        super(modele);
        this.VISIBILITY_RADIUS = 1;
        if (this.visitedCases == null) {
            this.visitedCases = new HashSet<>();
        }
    }

    public VueLabyrintheDecouverte(LabyrintheGenerique modele) {
        this(modele, 2);
    }

    @Override
    public VBox makeMazeLayer(LabyrintheGenerique modele) {
        if (this.visitedCases == null) {
            this.visitedCases = new HashSet<>();
        }

        VBox mazeLayer = new VBox();
        mazeLayer.setAlignment(Pos.CENTER);
        mazeLayer.setSpacing(15);
        mazeLayer.setPadding(new Insets(15));

        if (modele.isNull() || modele.getWidth() == 0) {
            mazeLayer.getChildren().add(new Label("Erreur : Labyrinthe vide."));
            return mazeLayer;
        }

        this.hdTotalWidth = modele.getWidth() * (HD_CASE_DIM + HD_WALL_WIDTH) + HD_WALL_WIDTH;
        this.hdTotalHeight = modele.getHeight() * (HD_CASE_DIM + HD_WALL_WIDTH) + HD_WALL_WIDTH;

        genererImageCache(modele);

        this.memoryCanvas = new Canvas(hdTotalWidth, hdTotalHeight);
        GraphicsContext memGc = this.memoryCanvas.getGraphicsContext2D();
        memGc.setFill(Color.BLACK);
        memGc.fillRect(0, 0, hdTotalWidth, hdTotalHeight);

        double targetViewW = 800;
        double targetViewH = 400;

        double ratioW = targetViewW / hdTotalWidth;
        double ratioH = targetViewH / hdTotalHeight;
        this.scaleFactor = Math.min(ratioW, ratioH);

        double screenW = hdTotalWidth * scaleFactor;
        double screenH = hdTotalHeight * scaleFactor;

        this.mainViewCanvas = new Canvas(screenW, screenH);
        StackPane mainViewContainer = new StackPane(this.mainViewCanvas);
        mainViewContainer.setStyle("-fx-border-color: #444; -fx-border-width: 2px; -fx-background-color: black;");
        VBox.setVgrow(mainViewContainer, Priority.ALWAYS);

        int rayonMiniMap = 1;

        int casesVisibles = 1 + 2 * rayonMiniMap;
        double miniMapSize = casesVisibles * (HD_CASE_DIM + HD_WALL_WIDTH) + HD_WALL_WIDTH;

        this.miniMapCanvas = new Canvas(miniMapSize, miniMapSize);
        StackPane miniMapContainer = new StackPane(this.miniMapCanvas);
        miniMapContainer.setStyle("-fx-border-color: #888; -fx-border-width: 3px; -fx-background-color: white;");
        miniMapContainer.setMaxSize(miniMapSize, miniMapSize);

        HBox bottomControls = new HBox(30);
        bottomControls.setAlignment(Pos.CENTER);

        GridPane moveButtons = this.controlleur.makeMoveButtons();
        Label affichagePas = this.controlleur.makeStepCounter();
        affichagePas.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: black;");

        bottomControls.getChildren().addAll(miniMapContainer, moveButtons, affichagePas);

        mazeLayer.getChildren().addAll(mainViewContainer, bottomControls);

        revelerZone(modele);
        updateViews(modele);

        return mazeLayer;
    }

    private void genererImageCache(LabyrintheGenerique modele) {
        Canvas tempCanvas = new Canvas(hdTotalWidth, hdTotalHeight);
        GraphicsContext gc = tempCanvas.getGraphicsContext2D();

        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, hdTotalWidth, hdTotalHeight);

        gc.setFill(Color.BLACK);
        int w = modele.getWidth();
        int h = modele.getHeight();

        try {
            for (int y = 0; y <= h; y++) {
                for (int x = 0; x <= w; x++) {
                    double px = HD_WALL_WIDTH + x * (HD_CASE_DIM + HD_WALL_WIDTH);
                    double py = HD_WALL_WIDTH + y * (HD_CASE_DIM + HD_WALL_WIDTH);

                    // Horizontaux
                    if (x < w) {
                        boolean isBorder = (y == 0 || y == h);
                        boolean isWall = isBorder || !modele.canMoveFromTo(y - 1, x, y, x);
                        if (isBorder && isStartOrExit(modele, (y==0?0:h-1), x)) isWall = false;
                        if (isWall) gc.fillRect(px, y * (HD_CASE_DIM + HD_WALL_WIDTH), HD_CASE_DIM, HD_WALL_WIDTH);
                    }
                    // Verticaux
                    if (y < h) {
                        boolean isBorder = (x == 0 || x == w);
                        boolean isWall = isBorder || !modele.canMoveFromTo(y, x - 1, y, x);
                        if (isBorder && isStartOrExit(modele, y, (x==0?0:w-1))) isWall = false;
                        if (isWall) gc.fillRect(x * (HD_CASE_DIM + HD_WALL_WIDTH), py, HD_WALL_WIDTH, HD_CASE_DIM);
                    }
                    if (x < w + 1 && y < h + 1) {
                        gc.fillRect(x * (HD_CASE_DIM + HD_WALL_WIDTH), y * (HD_CASE_DIM + HD_WALL_WIDTH), HD_WALL_WIDTH, HD_WALL_WIDTH);
                    }
                }
            }
        } catch (Exception e) {}

        colorierCaseHD(gc, modele.getEntrance(), Color.LIGHTGREEN);
        colorierCaseHD(gc, modele.getExit(), Color.LIGHTPINK);

        this.cachedMazeImage = tempCanvas.snapshot(null, null);
    }

    private void revelerZone(LabyrintheGenerique modele) {
        if (this.visitedCases == null) this.visitedCases = new HashSet<>();

        GraphicsContext memGc = memoryCanvas.getGraphicsContext2D();
        int pCol = modele.getPlayer().getColonne();
        int pLig = modele.getPlayer().getLigne();

        for (int y = pLig - VISIBILITY_RADIUS; y <= pLig + VISIBILITY_RADIUS; y++) {
            for (int x = pCol - VISIBILITY_RADIUS; x <= pCol + VISIBILITY_RADIUS; x++) {
                if (modele.isWithinMaze(y, x)) {
                    Case c = new Case(y, x);
                    if (!visitedCases.contains(c)) {
                        visitedCases.add(c);

                        double srcX = x * (HD_CASE_DIM + HD_WALL_WIDTH);
                        double srcY = y * (HD_CASE_DIM + HD_WALL_WIDTH);
                        double size = HD_CASE_DIM + 2 * HD_WALL_WIDTH;

                        memGc.drawImage(cachedMazeImage, srcX, srcY, size, size, srcX, srcY, size, size);
                    }
                }
            }
        }
    }

    private void updateViews(LabyrintheGenerique modele) {
        GraphicsContext mainGc = mainViewCanvas.getGraphicsContext2D();
        mainGc.clearRect(0, 0, mainViewCanvas.getWidth(), mainViewCanvas.getHeight());
        WritableImage currentMemory = memoryCanvas.snapshot(null, null);
        mainGc.drawImage(currentMemory, 0, 0, hdTotalWidth, hdTotalHeight,
                0, 0, mainViewCanvas.getWidth(), mainViewCanvas.getHeight());

        GraphicsContext miniGc = miniMapCanvas.getGraphicsContext2D();
        double mw = miniMapCanvas.getWidth();
        double mh = miniMapCanvas.getHeight();
        miniGc.clearRect(0, 0, mw, mh);

        double pX = HD_WALL_WIDTH + modele.getPlayer().getColonne() * (HD_CASE_DIM + HD_WALL_WIDTH) + HD_CASE_DIM/2;
        double pY = HD_WALL_WIDTH + modele.getPlayer().getLigne() * (HD_CASE_DIM + HD_WALL_WIDTH) + HD_CASE_DIM/2;
        double srcX = pX - mw / 2;
        double srcY = pY - mh / 2;

        miniGc.drawImage(cachedMazeImage, srcX, srcY, mw, mh, 0, 0, mw, mh);

        miniGc.setFill(Color.RED);
        double pSize = HD_CASE_DIM * 0.6;
        miniGc.fillOval(mw/2 - pSize/2, mh/2 - pSize/2, pSize, pSize);
    }

    private boolean isStartOrExit(LabyrintheGenerique m, int l, int c) {
        if (m.getEntrance() != null && m.getEntrance().getLigne() == l && m.getEntrance().getColonne() == c) return true;
        if (m.getExit() != null && m.getExit().getLigne() == l && m.getExit().getColonne() == c) return true;
        return false;
    }
    private void colorierCaseHD(GraphicsContext gc, Case c, Color color) {
        if (c == null) return;
        double px = HD_WALL_WIDTH + c.getColonne() * (HD_CASE_DIM + HD_WALL_WIDTH);
        double py = HD_WALL_WIDTH + c.getLigne() * (HD_CASE_DIM + HD_WALL_WIDTH);
        gc.setFill(color);
        gc.fillRect(px, py, HD_CASE_DIM, HD_CASE_DIM);
    }

    @Override
    public void updateMove(int x, int y, LabyrintheGenerique modele) {
        revelerZone(modele);
        updateViews(modele);
        this.controlleur.updateStepCount();
    }

    @Override
    public void updateWin(LabyrintheGenerique modele) {
        this.mazeScene.setOnKeyPressed(null);

        GraphicsContext gc = miniMapCanvas.getGraphicsContext2D();
        gc.setFill(Color.GOLD);
        double pSize = HD_CASE_DIM * 0.6;
        gc.fillOval(miniMapCanvas.getWidth()/2 - pSize/2, miniMapCanvas.getHeight()/2 - pSize/2, pSize, pSize);

        this.mazeStack.getChildren().add(this.generateVictoryScene(modele));
    }
}