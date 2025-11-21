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

    // Deux Canvas superposés pour la performance
    // mazeCanvas (fond) : Dessiné une seule fois (murs, sol)
    // playerCanvas (dessus) : Effacé et redessiné à chaque mouvement
    private Canvas mazeCanvas;
    private Canvas playerCanvas;

    // Dimensions dynamiques (calculées pour fit-to-screen)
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

        // --- 1. Calcul de l'échelle (Auto-Scale) ---
        // On veut que le labyrinthe rentre dans une zone cible (ex: 1000x600)
        double targetW = 1000;
        double targetH = 600;
        
        // Ratio arbitraire : le mur fait 15% de la taille d'une case
        double ratioMurCase = 0.15; 
        
        // Formule : LargeurTotale = (NbColonnes * (Case + Mur)) + MurFinal
        // On inverse pour trouver CaseDim
        double cellsX = modele.getWidth();
        double cellsY = modele.getHeight();
        
        double rawCellW = targetW / (cellsX * (1 + ratioMurCase) + ratioMurCase);
        double rawCellH = targetH / (cellsY * (1 + ratioMurCase) + ratioMurCase);

        // On prend le min pour que ça rentre en largeur ET en hauteur
        this.caseDim = Math.min(rawCellW, rawCellH);
        // On s'assure que c'est visible (min 2px)
        this.caseDim = Math.max(2.0, this.caseDim); 
        
        this.wallWidth = Math.max(1.0, this.caseDim * ratioMurCase);

        // Dimensions exactes du Canvas final
        this.totalWidth = (cellsX * (caseDim + wallWidth)) + wallWidth;
        this.totalHeight = (cellsY * (caseDim + wallWidth)) + wallWidth;

        // --- 2. Initialisation des Canvas ---
        StackPane canvasContainer = new StackPane();
        canvasContainer.setStyle("-fx-background-color: #eee; -fx-border-color: #333; -fx-border-width: 2px;");
        canvasContainer.setMaxSize(totalWidth, totalHeight);

        this.mazeCanvas = new Canvas(totalWidth, totalHeight);
        this.playerCanvas = new Canvas(totalWidth, totalHeight);

        canvasContainer.getChildren().addAll(this.mazeCanvas, this.playerCanvas);

        // --- 3. Dessin ---
        dessinerLabyrintheStatique(modele);
        dessinerJoueur(modele.getPlayer().getLigne(), modele.getPlayer().getColonne());

        // --- 4. Contrôles ---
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

    /**
     * Dessine le labyrinthe une seule fois sur le canvas de fond.
     */
    private void dessinerLabyrintheStatique(LabyrintheGenerique modele) {
        GraphicsContext gc = mazeCanvas.getGraphicsContext2D();
        
        // Fond blanc
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, totalWidth, totalHeight);

        // Murs noirs
        gc.setFill(Color.BLACK);

        int w = modele.getWidth();
        int h = modele.getHeight();

        try {
            for (int y = 0; y <= h; y++) {
                for (int x = 0; x <= w; x++) {
                    double px = wallWidth + x * (caseDim + wallWidth);
                    double py = wallWidth + y * (caseDim + wallWidth);
                    
                    // Position exacte pour dessiner les murs
                    double wallPxX = x * (caseDim + wallWidth);
                    double wallPxY = y * (caseDim + wallWidth);

                    // Murs Horizontaux
                    if (x < w) {
                        boolean isBorder = (y == 0 || y == h);
                        boolean isWall = isBorder;
                        if (!isBorder) isWall = !modele.canMoveFromTo(y - 1, x, y, x);
                        if (isBorder && isStartOrExit(modele, (y == 0 ? 0 : h - 1), x)) isWall = false;

                        if (isWall) gc.fillRect(wallWidth + wallPxX, wallPxY, caseDim, wallWidth);
                    }

                    // Murs Verticaux
                    if (y < h) {
                        boolean isBorder = (x == 0 || x == w);
                        boolean isWall = isBorder;
                        if (!isBorder) isWall = !modele.canMoveFromTo(y, x - 1, y, x);
                        if (isBorder && isStartOrExit(modele, y, (x == 0 ? 0 : w - 1))) isWall = false;

                        if (isWall) gc.fillRect(wallPxX, wallWidth + wallPxY, wallWidth, caseDim);
                    }
                    
                    // Coins (petits carrés aux intersections)
                    if (x < w + 1 && y < h + 1) {
                        gc.fillRect(wallPxX, wallPxY, wallWidth, wallWidth);
                    }
                }
            }
        } catch (Exception e) {}

        // Couleurs Entrée / Sortie
        colorierCase(gc, modele.getEntrance(), Color.LIGHTGREEN);
        colorierCase(gc, modele.getExit(), Color.LIGHTPINK);
    }

    /**
     * Dessine le joueur sur le canvas transparent du dessus.
     */
    private void dessinerJoueur(int ligne, int colonne) {
        GraphicsContext gc = playerCanvas.getGraphicsContext2D();
        
        // On efface tout le canvas du joueur (le fond reste visible car transparent)
        gc.clearRect(0, 0, totalWidth, totalHeight);

        // Calcul position
        double px = wallWidth + colonne * (caseDim + wallWidth);
        double py = wallWidth + ligne * (caseDim + wallWidth);
        
        // Dessin
        gc.setFill(Color.RED);
        // Un peu plus petit que la case pour faire joli
        double offset = caseDim * 0.15; 
        gc.fillOval(px + offset, py + offset, caseDim - offset * 2, caseDim - offset * 2);
    }

    // --- Utilitaires ---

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
        // On ne redessine QUE le joueur, pas tout le labyrinthe ! (Performance +++)
        dessinerJoueur(x, y);
        this.controlleur.updateStepCount();
    }

    @Override
    public void updateWin(LabyrintheGenerique modele) {
        this.mazeScene.setOnKeyPressed(null);
        
        // Joueur en OR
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