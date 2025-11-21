package vue.maze.maze_rectangle;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;

import javafx.scene.shape.Rectangle;
import vue.maze.VueLabyrinthe;

public class VueLabyrinthePartielle extends VueLabyrinthe {

    private final int RANGE=2;
    private Rectangle[][] miniMap;

    private GridPane miniMapGrid;

    public VueLabyrinthePartielle(LabyrintheGenerique modele) {
        super(modele);
    }

    @Override
    public VBox makeMazeLayer(LabyrintheGenerique modele) {
        VBox mazeLayer=new VBox();
        mazeLayer.setAlignment(Pos.CENTER);
        mazeLayer.setSpacing(20);
        mazeLayer.setPadding(new javafx.geometry.Insets(20));

        HBox mazeContainer=new HBox();
        mazeContainer.setAlignment(Pos.CENTER);
        this.drawMaze(modele,5);
        mazeContainer.getChildren().add(this.mazeGrid);
        mazeGrid.setStyle("""
            -fx-background-color: #dcdcdc;
            -fx-border-color: #888;
            -fx-border-width: 2px;""");
        HBox.setHgrow(mazeGrid, Priority.ALWAYS);
        mazeGrid.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        VBox.setVgrow(mazeContainer, Priority.ALWAYS);
        mazeContainer.setPadding(new javafx.geometry.Insets(10));
        mazeContainer.setStyle("-fx-background-color: linear-gradient(to bottom, #fafafa, #dcdcdc);");


        HBox bottomContainer=new HBox();
        bottomContainer.setAlignment(Pos.CENTER);
        bottomContainer.setSpacing(30);
        bottomContainer.setPadding(new Insets(10));
        this.makeMiniMap(15);
        this.updateMiniMap(modele.getPlayer().getLigne(), modele.getPlayer().getColonne(),modele);
        bottomContainer.getChildren().add(this.miniMapGrid);

        mazeLayer.getChildren().addAll(mazeContainer,bottomContainer);

        return mazeLayer;
    }

    public void makeMiniMap(int cellSize){
        this.miniMapGrid=new GridPane();
        this.miniMap=new Rectangle[2*RANGE+1][2*RANGE+1];
        for(int ligne=0; ligne<this.miniMap.length;ligne++){
            for(int col=0;col<this.miniMap[0].length;col++){
                Rectangle rect=new Rectangle();
                rect.setFill(Color.WHITE);
                rect.setWidth(cellSize);
                rect.setHeight(cellSize);
                this.miniMap[ligne][col]=rect;
                miniMapGrid.add(this.miniMap[ligne][col],col,ligne);
            }
        }
    }

    public void updateMiniMap(int x, int y, LabyrintheGenerique modele ){
        for(int ligne=x-RANGE;ligne<=(x+RANGE);ligne++){
            for(int col=y-RANGE;col<=(y+RANGE);col++){
                Rectangle toRedraw=this.miniMap[ligne-(x-RANGE)][col-(y-RANGE)];
                try {
                    if(this.drawAWall(modele,ligne,col)){//TODO Revoir avec Jerome
                        toRedraw.setFill(Color.BLACK);
                    }else if(modele.isExit(ligne,col)){
                        toRedraw.setFill(Color.GREEN);
                    }else {
                        toRedraw.setFill(Color.WHITE);
                    }
                }catch (ArrayIndexOutOfBoundsException e){
                    toRedraw.setFill(Color.BLACK);
                }
            }
        }
        this.joueur=this.miniMap[RANGE][RANGE];
        this.joueur.setFill(Color.RED);
    }


public Scene getMazeScene() {
        return mazeScene;
    }



    public void updateMove(int x, int y,LabyrintheGenerique modele) {
        updateMiniMap(x,y,modele);
    }
}
