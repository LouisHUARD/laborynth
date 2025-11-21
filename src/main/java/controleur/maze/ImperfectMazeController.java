package controleur.maze;

import javafx.geometry.Pos;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;
import modele.gestionPartie.Labyrinthes.LabyrintheImparfait;
import modele.gestionPartie.Labyrinthes.LabyrintheParfait;

public class ImperfectMazeController extends MazeController{
    private LabyrintheImparfait modele;
    private Rectangle[][] maze;
    private GridPane mazeGrid;
    private Rectangle joueur;

    public ImperfectMazeController(LabyrintheImparfait modele){
        super(modele);
        this.modele=modele;
        this.maze=new Rectangle[modele.getHeight()][modele.getWidth()];
    }

    public void redrawPlayer(int x, int y){
        if(this.joueur!=null){
            this.joueur.setFill(Color.WHITE);
        }
        this.joueur=this.maze[x][y];
        this.joueur.setFill(Color.RED);
    }

    public void drawMaze(int cellSize){
        this.mazeGrid=new GridPane();
        int height=modele.getHeight();
        int width=modele.getWidth();

        for (int lin=0; lin<height; lin++){
            for (int col=0; col<width; col++){
                Rectangle rect=new Rectangle();
                rect.setHeight(cellSize);
                rect.setWidth(cellSize);
                if(modele.isWall(lin,col)){//TODO Revoir avec Jerome
                    rect.setFill(Color.BLACK);
                }else {
                    rect.setFill(Color.WHITE);
                }
                this.maze[lin][col]=rect;
                this.mazeGrid.add(rect,col,lin);

                rect.heightProperty().bind(rect.widthProperty());

                this.maze[lin][col].widthProperty().bind(this.mazeGrid.widthProperty().divide(maze[0].length));
                this.maze[lin][col].heightProperty().bind(this.mazeGrid.heightProperty().divide(maze.length));
            }
        }
        this.maze[modele.getExit().getColonne()][modele.getExit().getLigne()].setFill(Color.GREEN);
        this.mazeGrid.setHgap(0.5);
        this.mazeGrid.setVgap(0.5);
        this.mazeGrid.setMinWidth(100);
        this.mazeGrid.setMinHeight(100);

        this.mazeGrid.setAlignment(Pos.CENTER);
    }
}
