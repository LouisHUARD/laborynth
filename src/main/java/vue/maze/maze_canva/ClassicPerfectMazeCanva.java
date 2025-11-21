package vue.maze.maze_canva;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.transform.Affine;
import modele.gestionPartie.Case;
import modele.gestionPartie.Labyrinthes.LabyrintheParfait;

public class ClassicPerfectMazeCanva {
    protected LabyrintheParfait lab;
    protected Canvas mazeCanvas;
    protected Canvas uiCanvas;
    protected WritableImage mazeImage;

    protected double caseDim;
    protected double wallWidth;

    public ClassicPerfectMazeCanva(LabyrintheParfait lab) {
        caseDim=40;
        wallWidth=5;
        this.lab = lab;

        setMazeCanvaUp();

        this.uiCanvas = new Canvas(700,500);
        GraphicsContext uiGC = uiCanvas.getGraphicsContext2D();

        
    }

    private void setMazeCanvaUp(){
        this.mazeCanvas = new Canvas(lab.getWidth()*(caseDim+wallWidth)+wallWidth,lab.getHeight()*(caseDim+wallWidth)+wallWidth);
        drawNodes();
        drawHorizontalWalls();
        drawVerticalWalls();
        drawStart();
        drawExit();
        this.mazeImage = mazeCanvas.snapshot(null,null);
    }

    public Canvas getCanva(){
        return this.uiCanvas;
    }

    public LabyrintheParfait getLabyrinthe(){
        return this.lab;
    }

    public void render(){
        GraphicsContext gc = uiCanvas.getGraphicsContext2D();

        gc.setTransform(new Affine());
        gc.clearRect(0, 0, uiCanvas.getWidth(), uiCanvas.getHeight());

        gc.save();

        Case cam = getDrawStart();
        double camX=cam.getColonne()*(caseDim+wallWidth);
        double camY=cam.getLigne()*(caseDim+wallWidth);




        gc.translate(-camY,-camX);

        gc.drawImage(mazeImage,0,0);

        gc.restore();
        drawPlayer(gc);
        gc.strokeRect(0,0,uiCanvas.getWidth(), uiCanvas.getHeight());

    }

    private int maxColsToDraw(){
        int maxCols = (int)(mazeCanvas.getWidth()/(caseDim+wallWidth));
        return (maxCols>lab.getWidth()?lab.getWidth():maxCols);

    }
    private int maxRowsToDraw(){
        int maxRows = (int)(mazeCanvas.getHeight()/(caseDim+wallWidth));
        return (maxRows>lab.getHeight()?lab.getHeight():maxRows);
    }
    public void resize(double width, double height) {
        mazeCanvas.setWidth(width);
        mazeCanvas.setHeight(height);


        render();
    }

    private void drawNodes(){
        int nColsNodes = (maxColsToDraw()>lab.getWidth()?lab.getWidth():maxColsToDraw());
        int nRowsNodes = (maxRowsToDraw()>lab.getHeight()?lab.getHeight():maxRowsToDraw());

        GraphicsContext gc = mazeCanvas.getGraphicsContext2D();

        for(int x= 0;x<= nColsNodes;x++){
            for(int y= 0;y<= nRowsNodes;y++){
                gc.strokeRect((caseDim+wallWidth)*x,(caseDim+wallWidth)*y,wallWidth,wallWidth);
            }
        }
    }

    /**
     *
     * @return the origin point of the drawing, according to the player position.
     */
    protected Case getDrawStart(){

        int mazeW = lab.getWidth();
        int mazeH = lab.getHeight();

        int playerX = lab.getPlayer().getColonne();
        int playerY = lab.getPlayer().getLigne();



        int maxCols=maxColsToDraw();
        int maxRows=maxRowsToDraw();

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
        boolean[][] walls = lab.getHorizontalWalls();

        GraphicsContext gc = mazeCanvas.getGraphicsContext2D();
        for(int line = 0; line <= lab.getWidth();line ++){
            gc.fillRect(wallWidth+(caseDim+wallWidth)*(int)(line),(caseDim+wallWidth)*(int)(0),caseDim,wallWidth);
            gc.fillRect(wallWidth+(caseDim+wallWidth)*(int)(line),(caseDim+wallWidth)*(int)(lab.getHeight()),caseDim,wallWidth);
        }
        for(int x= 0;x<= lab.getWidth()-1;x++){
            for(int y= 0;y< lab.getHeight()-1;y++){
                if(walls[y][x]){
                    gc.fillRect(wallWidth+(caseDim+wallWidth)*(int)(x),(caseDim+wallWidth)*(int)(y+1),caseDim,wallWidth);
                }
            }
        }

    }
    private void drawVerticalWalls(){

        boolean[][] walls = lab.getVerticalWalls();

        GraphicsContext gc = mazeCanvas.getGraphicsContext2D();
        for(int row = 0; row <= lab.getHeight();row ++){
            gc.fillRect((caseDim+wallWidth)*(int)(0),wallWidth+(caseDim+wallWidth)*(int)(row),wallWidth,caseDim);
            gc.fillRect((caseDim+wallWidth)*(int)(lab.getWidth()),wallWidth+(caseDim+wallWidth)*(int)(row),wallWidth,caseDim);
        }
        for(int x= 0;x< lab.getWidth()-1;x++){
            for(int y= 0;y<= lab.getHeight()-1;y++){
                if(walls[y][x]){
                    gc.fillRect((caseDim+wallWidth)*(int)(x+1),wallWidth+(caseDim+wallWidth)*(int)(y),wallWidth,caseDim);

                }
            }
        }

    }
    private void drawPlayer(GraphicsContext gc){
        Case drawStart= getDrawStart();

        double posX = lab.getPlayer().getColonne()- drawStart.getLigne();
        double posY = lab.getPlayer().getLigne()- drawStart.getColonne();

        posX = (wallWidth+0.2*caseDim)+posX*(caseDim+wallWidth);
        posY = (wallWidth+0.2*caseDim)+posY*(caseDim+wallWidth);

        gc.fillOval(posX, posY, 0.6*caseDim, 0.6*caseDim);
    }
    private void drawSpecialCase(Case c, Paint color){
        double posX = c.getColonne()*(caseDim+wallWidth)+wallWidth;
        double posY = c.getLigne()*(caseDim+wallWidth)+wallWidth;

        GraphicsContext gc=mazeCanvas.getGraphicsContext2D();

        gc.setFill(color);
        gc.fillRect(posX,posY,caseDim,caseDim);
    }
    private void drawExit() {
        drawSpecialCase(lab.getExit(),Color.RED);
    }

    private void drawStart() {
        drawSpecialCase(lab.getEntrance(),Color.GREEN);
    }

    public void setViewToTotalMaze(){
        double totalW = mazeCanvas.getWidth();
        double totalH = mazeCanvas.getHeight();

        double scaleX =  uiCanvas.getWidth()/ mazeCanvas.getWidth();
        double scaleY = uiCanvas.getHeight() / mazeCanvas.getHeight();
        double scale = (scaleX>scaleY) ? scaleY : scaleX;

        caseDim *= scale;
        wallWidth *= scale;
        setMazeCanvaUp();

        /*double offsetX = (uiCanvas.getWidth()-scale*totalW)/2;
        double offsetY = (uiCanvas.getHeight()-scale*totalH)/2;

        this.*/


    }
}
