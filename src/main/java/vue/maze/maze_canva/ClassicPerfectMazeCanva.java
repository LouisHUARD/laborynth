package vue.maze.maze_canva;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.VBox;
import modele.gestionPartie.Case;
import modele.gestionPartie.Labyrinthes.LabyrintheParfait;

public class ClassicPerfectMazeCanva {
    private LabyrintheParfait lab;
    private Canvas canvas;

    //enlever static si Paramètres définis

    private int CASE_DIM;
    private int WALL_WIDTH;

    public ClassicPerfectMazeCanva(LabyrintheParfait lab, double canva_width, double canva_height) {
        CASE_DIM=40;
        WALL_WIDTH=5;

        this.lab = lab;
        this.canvas = new Canvas(canva_width,canva_height);
    }
    public ClassicPerfectMazeCanva(VBox container, LabyrintheParfait lab) {
        this(lab,600,600);
    }

    public Canvas getCanva(){
        return this.canvas;
    }

    public LabyrintheParfait getLabyrinthe(){
        return this.lab;
    }

    public void draw(){
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        drawNodes();
        drawHorizontalWalls();
        drawVerticalWalls();
        drawPlayer();
    }

    private int maxColsToDraw(){
        int maxCols = (int)(canvas.getWidth()/(CASE_DIM+WALL_WIDTH));
        return (maxCols>lab.getWidth()?lab.getWidth():maxCols);

    }
    private int maxRowsToDraw(){
        int maxRows = (int)(canvas.getHeight()/(CASE_DIM+WALL_WIDTH));
        return (maxRows>lab.getHeight()?lab.getHeight():maxRows);
    }
    public void resize(double width, double height) {
        canvas.setWidth(width);
        canvas.setHeight(height);


        draw();
    }

    private void drawNodes(){
        int nColsNodes = (maxColsToDraw()>lab.getWidth()?lab.getWidth():maxColsToDraw());
        int nRowsNodes = (maxRowsToDraw()>lab.getHeight()?lab.getHeight():maxRowsToDraw());

        GraphicsContext gc = canvas.getGraphicsContext2D();

        for(int x= 0;x<= nColsNodes;x++){
            for(int y= 0;y<= nRowsNodes;y++){
                gc.strokeRect((CASE_DIM+WALL_WIDTH)*x,(CASE_DIM+WALL_WIDTH)*y,WALL_WIDTH,WALL_WIDTH);
            }
        }
    }

    /**
     *
     * @return the origin point of the drawing, according to the player position.
     */
    private Case getDrawStart(){

        int mazeW = lab.getWidth();
        int mazeH = lab.getHeight();

        int playerX = lab.getPlayer().getColonne();
        int playerY = lab.getPlayer().getLigne();

        //Cas général, joueur placé au centre du canva
        int startX = playerX - maxColsToDraw() / 2;
        int startY = playerY - maxRowsToDraw() / 2;

        //Cas limite bord gauche et haut
        if(startX<0)startX = 0;
        if(startY<0)startY = 0;

        //Cas limite arrivée à la bordure droite
        if (startX + maxColsToDraw() > mazeW) startX = mazeW - maxColsToDraw();

        //Cas limite arrivée à  la bordure basse
        if (startY + maxRowsToDraw() > mazeH) startY = mazeH - maxRowsToDraw();

        return new Case(startX,startY);
    }

    private void drawHorizontalWalls(){
        Case originDrawPoint= getDrawStart();
        int startX =  originDrawPoint.getColonne();
        int startY =  originDrawPoint.getLigne();

        boolean[][] walls = lab.getHorizontalWalls();

        GraphicsContext gc = canvas.getGraphicsContext2D();

        for(int x= startX;x<startX+maxColsToDraw();x++){
            for(int y= startY;y< startY+maxRowsToDraw();y++){
                if(walls[y][x]){
                    gc.fillRect(WALL_WIDTH+(CASE_DIM+WALL_WIDTH)*(int)(x - startX),(CASE_DIM+WALL_WIDTH)*(int)(y- startY),CASE_DIM,WALL_WIDTH);
                }
            }
        }

    }
    private void drawVerticalWalls(){
        Case originDrawPoint= getDrawStart();
        int startX =  originDrawPoint.getColonne();
        int startY =  originDrawPoint.getLigne();

        boolean[][] walls = lab.getVerticalWalls();

        GraphicsContext gc = canvas.getGraphicsContext2D();

        for(int x= startX;x< startX+maxColsToDraw();x++){
            for(int y= startY;y< startY+maxRowsToDraw();y++){
                if(walls[y][x]){
                    gc.fillRect((CASE_DIM+WALL_WIDTH)*(int)(x-startX),WALL_WIDTH+(CASE_DIM+WALL_WIDTH)*(int)(y-startY),WALL_WIDTH,CASE_DIM);

                }
            }
        }

    }
    private void drawPlayer(){
        Case drawStart= getDrawStart();

        double posX = lab.getPlayer().getColonne()- drawStart.getColonne();
        double posY = lab.getPlayer().getLigne()- drawStart.getLigne();

        posX = (WALL_WIDTH+0.2*CASE_DIM)+posX*(CASE_DIM+WALL_WIDTH);
        posY = (WALL_WIDTH+0.2*CASE_DIM)+posY*(CASE_DIM+WALL_WIDTH);

        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.fillOval(posX, posY, 0.6*CASE_DIM, 0.6*CASE_DIM);
    }
}
