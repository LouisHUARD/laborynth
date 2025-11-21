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

public class VueLabyrintheBrouillard extends VueLabyrinthe {

    // Canvas unique pour l'affichage
    private Canvas viewCanvas;
    
    // Image "Haute Définition" du labyrinthe complet (en mémoire)
    private WritableImage cachedMazeImage;
    
    // --- Constantes HD pour le cache ---
    // On génère le labyrinthe en haute qualité en mémoire, puis on le réduit à l'affichage
    private final double HD_CASE_DIM = 40.0; 
    private final double HD_WALL_WIDTH = 4.0; 
    private final int VISIBILITY_RADIUS = 2; // Rayon de visibilité (2 cases)
    
    // Dimensions
    private double hdTotalWidth;
    private double hdTotalHeight;
    private double scaleFactor; // Facteur de réduction pour l'affichage écran

    public VueLabyrintheBrouillard(LabyrintheGenerique modele) {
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

        // 1. Calcul des dimensions HD (Réelles) du labyrinthe
        this.hdTotalWidth = modele.getWidth() * (HD_CASE_DIM + HD_WALL_WIDTH) + HD_WALL_WIDTH;
        this.hdTotalHeight = modele.getHeight() * (HD_CASE_DIM + HD_WALL_WIDTH) + HD_WALL_WIDTH;

        // 2. Génération du Cache (Image HD complète)
        genererImageCache(modele);

        // 3. Calcul de l'échelle d'affichage (Fit to Screen)
        // On veut que le labyrinthe tienne dans un cadre de 800x500 environ
        double targetW = 800;
        double targetH = 500;
        
        double ratioW = targetW / hdTotalWidth;
        double ratioH = targetH / hdTotalHeight;
        this.scaleFactor = Math.min(ratioW, ratioH); // On garde le ratio pour ne pas déformer

        // Dimensions finales à l'écran
        double screenW = hdTotalWidth * scaleFactor;
        double screenH = hdTotalHeight * scaleFactor;

        // 4. Initialisation du Canvas d'affichage
        this.viewCanvas = new Canvas(screenW, screenH);
        StackPane viewContainer = new StackPane(this.viewCanvas);
        // Bordure grise pour délimiter la zone totale du labyrinthe (même si elle est noire)
        viewContainer.setStyle("-fx-border-color: #555; -fx-border-width: 2px; -fx-background-color: black;");
        viewContainer.setMaxSize(screenW, screenH);

        // Premier rendu
        render(modele);

        // 5. Contrôles
        HBox bottomContainer = new HBox();
        bottomContainer.setAlignment(Pos.CENTER);
        bottomContainer.setSpacing(30);
        
        GridPane moveButtons = this.controlleur.makeMoveButtons();
        Label affichagePas = this.controlleur.makeStepCounter();
        affichagePas.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: black;");

        HBox buttonsContainer = new HBox(moveButtons);
        buttonsContainer.setAlignment(Pos.CENTER);
        bottomContainer.getChildren().addAll(buttonsContainer, affichagePas);

        mazeLayer.getChildren().addAll(viewContainer, bottomContainer);
        VBox.setVgrow(viewContainer, Priority.ALWAYS);

        return mazeLayer;
    }

    /**
     * Dessine le labyrinthe complet dans une image en mémoire.
     */
    private void genererImageCache(LabyrintheGenerique modele) {
        Canvas tempCanvas = new Canvas(hdTotalWidth, hdTotalHeight);
        GraphicsContext gc = tempCanvas.getGraphicsContext2D();

        // Fond Blanc (Sol)
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, hdTotalWidth, hdTotalHeight);

        // Murs Noirs
        gc.setFill(Color.BLACK);
        int w = modele.getWidth();
        int h = modele.getHeight();

        try {
            for (int y = 0; y <= h; y++) {
                for (int x = 0; x <= w; x++) {
                    double px = HD_WALL_WIDTH + x * (HD_CASE_DIM + HD_WALL_WIDTH);
                    double py = HD_WALL_WIDTH + y * (HD_CASE_DIM + HD_WALL_WIDTH);

                    // Murs Horizontaux
                    if (x < w) {
                        boolean isBorder = (y == 0 || y == h);
                        boolean isWall = isBorder;
                        if (!isBorder) isWall = !modele.canMoveFromTo(y - 1, x, y, x);
                        if (isBorder && isStartOrExit(modele, (y==0?0:h-1), x)) isWall = false; 
                        if (isWall) gc.fillRect(px, y * (HD_CASE_DIM + HD_WALL_WIDTH), HD_CASE_DIM, HD_WALL_WIDTH);
                    }

                    // Murs Verticaux
                    if (y < h) {
                        boolean isBorder = (x == 0 || x == w);
                        boolean isWall = isBorder;
                        if (!isBorder) isWall = !modele.canMoveFromTo(y, x - 1, y, x);
                        if (isBorder && isStartOrExit(modele, y, (x==0?0:w-1))) isWall = false;
                        if (isWall) gc.fillRect(x * (HD_CASE_DIM + HD_WALL_WIDTH), py, HD_WALL_WIDTH, HD_CASE_DIM);
                    }
                    
                    // Coins
                    if (x < w + 1 && y < h + 1) {
                         gc.fillRect(x * (HD_CASE_DIM + HD_WALL_WIDTH), y * (HD_CASE_DIM + HD_WALL_WIDTH), HD_WALL_WIDTH, HD_WALL_WIDTH);
                    }
                }
            }
        } catch (Exception e) { /* Ignorer */ }

        colorierCaseHD(gc, modele.getEntrance(), Color.LIGHTGREEN);
        colorierCaseHD(gc, modele.getExit(), Color.LIGHTPINK);

        this.cachedMazeImage = tempCanvas.snapshot(null, null);
    }

    /**
     * Affiche la zone visible sur le canvas global.
     */
    private void render(LabyrintheGenerique modele) {
        GraphicsContext gc = viewCanvas.getGraphicsContext2D();
        double w = viewCanvas.getWidth();
        double h = viewCanvas.getHeight();

        // 1. Tout remplir en NOIR (Brouillard total)
        gc.setFill(Color.BLACK);
        gc.fillRect(0, 0, w, h);

        // 2. Calculer la zone visible en coordonnées HD (Source)
        // On prend la case du joueur +/- le rayon
        int pCol = modele.getPlayer().getColonne();
        int pLig = modele.getPlayer().getLigne();

        // Limites en cases (Grid coordinates)
        // On inclut une marge pour voir les murs autour des cases
        double minX_Grid = Math.max(0, pCol - VISIBILITY_RADIUS);
        double maxX_Grid = Math.min(modele.getWidth(), pCol + VISIBILITY_RADIUS + 1);
        
        double minY_Grid = Math.max(0, pLig - VISIBILITY_RADIUS);
        double maxY_Grid = Math.min(modele.getHeight(), pLig + VISIBILITY_RADIUS + 1);

        // Conversion en pixels HD
        double srcX = minX_Grid * (HD_CASE_DIM + HD_WALL_WIDTH);
        double srcY = minY_Grid * (HD_CASE_DIM + HD_WALL_WIDTH);
        double srcW = (maxX_Grid - minX_Grid) * (HD_CASE_DIM + HD_WALL_WIDTH) + HD_WALL_WIDTH;
        double srcH = (maxY_Grid - minY_Grid) * (HD_CASE_DIM + HD_WALL_WIDTH) + HD_WALL_WIDTH;

        // 3. Calculer la zone de destination à l'écran (Target)
        // C'est simplement la zone source multipliée par le facteur d'échelle
        double destX = srcX * scaleFactor;
        double destY = srcY * scaleFactor;
        double destW = srcW * scaleFactor;
        double destH = srcH * scaleFactor;

        // 4. Dessiner SEULEMENT la portion visible de l'image du cache
        // Cela crée l'effet de "trou" dans le noir
        gc.drawImage(cachedMazeImage, srcX, srcY, srcW, srcH, destX, destY, destW, destH);

        // 5. Dessiner le joueur
        dessinerJoueur(gc, pCol, pLig);
    }

    private void dessinerJoueur(GraphicsContext gc, int col, int lig) {
        // Position HD
        double hdX = HD_WALL_WIDTH + col * (HD_CASE_DIM + HD_WALL_WIDTH);
        double hdY = HD_WALL_WIDTH + lig * (HD_CASE_DIM + HD_WALL_WIDTH);
        
        // Position Écran
        double screenX = hdX * scaleFactor;
        double screenY = hdY * scaleFactor;
        double screenSize = HD_CASE_DIM * scaleFactor;

        gc.setFill(Color.RED);
        // On dessine le joueur un peu plus petit que la case
        double offset = screenSize * 0.2;
        gc.fillOval(screenX + offset, screenY + offset, screenSize - offset * 2, screenSize - offset * 2);
    }

    // --- Utilitaires ---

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
        render(modele);
        this.controlleur.updateStepCount();
    }

    @Override
    public void updateWin(LabyrintheGenerique modele) {
        this.mazeScene.setOnKeyPressed(null);
        
        GraphicsContext gc = viewCanvas.getGraphicsContext2D();
        // On redessine tout pour être sûr (avec le joueur en Or)
        render(modele); // Dessine le joueur en rouge
        
        // On repasse le joueur en OR
        double pCol = modele.getPlayer().getColonne();
        double pLig = modele.getPlayer().getLigne();
        double hdX = HD_WALL_WIDTH + pCol * (HD_CASE_DIM + HD_WALL_WIDTH);
        double hdY = HD_WALL_WIDTH + pLig * (HD_CASE_DIM + HD_WALL_WIDTH);
        double screenX = hdX * scaleFactor;
        double screenY = hdY * scaleFactor;
        double screenSize = HD_CASE_DIM * scaleFactor;
        
        gc.setFill(Color.GOLD);
        double offset = screenSize * 0.2;
        gc.fillOval(screenX + offset, screenY + offset, screenSize - offset * 2, screenSize - offset * 2);

        this.mazeStack.getChildren().add(this.generateVictoryScene(modele));
    }
}