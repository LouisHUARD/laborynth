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

public class VueLabyrintheNormal extends VueLabyrinthe {
    private Canvas mainViewCanvas; 
    private Canvas miniMapCanvas; 
    private WritableImage cachedMazeImage; 
    private double realMazeWidth;
    private double realMazeHeight;
    private final double HD_CASE_DIM = 20.0; 
    private final double HD_WALL_WIDTH = 2.0;

    public VueLabyrintheNormal(LabyrintheGenerique modele) {
        super(modele);
    }

    @Override
    public VBox makeMazeLayer(LabyrintheGenerique modele) {
        VBox mazeLayer = new VBox();
        mazeLayer.setAlignment(Pos.CENTER);
        mazeLayer.setSpacing(15);
        mazeLayer.setPadding(new Insets(15));
        if (modele.isNull() || modele.getWidth() == 0) {
            mazeLayer.getChildren().add(new Label("Erreur : Labyrinthe vide."));
            return mazeLayer;
        }
        this.realMazeWidth = modele.getWidth() * (HD_CASE_DIM + HD_WALL_WIDTH) + HD_WALL_WIDTH;
        this.realMazeHeight = modele.getHeight() * (HD_CASE_DIM + HD_WALL_WIDTH) + HD_WALL_WIDTH;
        
        genererImageCache(modele);
        double mainViewW = 800;
        double mainViewH = 400;
        
        this.mainViewCanvas = new Canvas(mainViewW, mainViewH);
        StackPane mainViewContainer = new StackPane(this.mainViewCanvas);
        mainViewContainer.setStyle("-fx-border-color: #333; -fx-border-width: 2px; -fx-background-color: #ddd;");
        VBox.setVgrow(mainViewContainer, Priority.ALWAYS);
        double miniMapSize = 200;
        this.miniMapCanvas = new Canvas(miniMapSize, miniMapSize);
        StackPane miniMapContainer = new StackPane(this.miniMapCanvas);
        miniMapContainer.setStyle("-fx-border-color: #666; -fx-border-width: 3px; -fx-background-color: white;");
        miniMapContainer.setMaxSize(miniMapSize, miniMapSize);
        HBox bottomControls = new HBox(30);
        bottomControls.setAlignment(Pos.CENTER);
        
        GridPane moveButtons = this.controlleur.makeMoveButtons();
        Label affichagePas = this.controlleur.makeStepCounter();
        affichagePas.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: black;");
        
        bottomControls.getChildren().addAll(miniMapContainer, moveButtons, affichagePas);

        mazeLayer.getChildren().addAll(mainViewContainer, bottomControls);

        updateView(modele);

        return mazeLayer;
    }

    private void genererImageCache(LabyrintheGenerique modele) {
        Canvas tempCanvas = new Canvas(realMazeWidth, realMazeHeight);
        GraphicsContext gc = tempCanvas.getGraphicsContext2D();

        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, realMazeWidth, realMazeHeight);

        gc.setFill(Color.BLACK);
        int w = modele.getWidth();
        int h = modele.getHeight();

        for (int y = 0; y <= h; y++) {
            for (int x = 0; x <= w; x++) {
                double px = HD_WALL_WIDTH + x * (HD_CASE_DIM + HD_WALL_WIDTH);
                double py = HD_WALL_WIDTH + y * (HD_CASE_DIM + HD_WALL_WIDTH);
                if (x < w) {
                    boolean isBorder = (y == 0 || y == h);
                    boolean isWall = isBorder;
                    if (!isBorder) isWall = !modele.canMoveFromTo(y - 1, x, y, x);
                    if (isBorder && (isStartOrExit(modele, (y==0?0:h-1), x))) isWall = false; 

                    if (isWall) gc.fillRect(px, y * (HD_CASE_DIM + HD_WALL_WIDTH), HD_CASE_DIM, HD_WALL_WIDTH);
                }
                if (y < h) {
                    boolean isBorder = (x == 0 || x == w);
                    boolean isWall = isBorder;
                    if (!isBorder) isWall = !modele.canMoveFromTo(y, x - 1, y, x);
                    if (isBorder && (isStartOrExit(modele, y, (x==0?0:w-1)))) isWall = false;

                    if (isWall) gc.fillRect(x * (HD_CASE_DIM + HD_WALL_WIDTH), py, HD_WALL_WIDTH, HD_CASE_DIM);
                }
                if (x < w + 1 && y < h + 1) {
                     gc.fillRect(x * (HD_CASE_DIM + HD_WALL_WIDTH), y * (HD_CASE_DIM + HD_WALL_WIDTH), HD_WALL_WIDTH, HD_WALL_WIDTH);
                }
            }
        }

        colorierCaseHD(gc, modele.getEntrance(), Color.LIGHTGREEN);
        colorierCaseHD(gc, modele.getExit(), Color.LIGHTPINK);

        this.cachedMazeImage = tempCanvas.snapshot(null, null);
    }

    private void updateView(LabyrintheGenerique modele) {
        dessinerGrandeVue(modele);
        dessinerMiniMap(modele);
    }

    private void dessinerGrandeVue(LabyrintheGenerique modele) {
        GraphicsContext gc = mainViewCanvas.getGraphicsContext2D();
        double w = mainViewCanvas.getWidth();
        double h = mainViewCanvas.getHeight();
        gc.clearRect(0, 0, w, h);
        gc.drawImage(cachedMazeImage, 0, 0, realMazeWidth, realMazeHeight, 0, 0, w, h);
    }

    private void dessinerMiniMap(LabyrintheGenerique modele) {
        GraphicsContext gc = miniMapCanvas.getGraphicsContext2D();
        double w = miniMapCanvas.getWidth();
        double h = miniMapCanvas.getHeight();
        gc.clearRect(0, 0, w, h);
        double playerX = HD_WALL_WIDTH + modele.getPlayer().getColonne() * (HD_CASE_DIM + HD_WALL_WIDTH) + HD_CASE_DIM/2;
        double playerY = HD_WALL_WIDTH + modele.getPlayer().getLigne() * (HD_CASE_DIM + HD_WALL_WIDTH) + HD_CASE_DIM/2;
        double zoomFactor = 1.0;
        double srcW = w * zoomFactor;
        double srcH = h * zoomFactor;
        double srcX = playerX - srcW / 2;
        double srcY = playerY - srcH / 2;
        gc.drawImage(cachedMazeImage, srcX, srcY, srcW, srcH, 0, 0, w, h);
        gc.setFill(Color.RED);
        double pSize = HD_CASE_DIM * 0.6;
        gc.fillOval(w/2 - pSize/2, h/2 - pSize/2, pSize, pSize);
    }

    private void colorierCaseHD(GraphicsContext gc, Case c, Color color) {
        if (c == null) return;
        double px = HD_WALL_WIDTH + c.getColonne() * (HD_CASE_DIM + HD_WALL_WIDTH);
        double py = HD_WALL_WIDTH + c.getLigne() * (HD_CASE_DIM + HD_WALL_WIDTH);
        gc.setFill(color);
        gc.fillRect(px, py, HD_CASE_DIM, HD_CASE_DIM);
    }
    
    private boolean isStartOrExit(LabyrintheGenerique m, int l, int c) {
        if (m.getEntrance() != null && m.getEntrance().getLigne() == l && m.getEntrance().getColonne() == c) return true;
        if (m.getExit() != null && m.getExit().getLigne() == l && m.getExit().getColonne() == c) return true;
        return false;
    }

    @Override
    public void updateMove(int x, int y, LabyrintheGenerique modele) {
        updateView(modele); 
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