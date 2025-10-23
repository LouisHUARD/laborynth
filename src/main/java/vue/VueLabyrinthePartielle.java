package vue;

import game.GameController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import modele.gestionPartie.LabyrintheGenerique;

import javafx.scene.shape.Rectangle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class VueLabyrinthePartielle extends VueLabyrinthe{

    private final int RANGE=2;
    private Rectangle[][] miniMap;

    private GridPane miniMapGrid;

    public VueLabyrinthePartielle(LabyrintheGenerique modele, GameController gameController) {
        super(modele, gameController);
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
        this.updateMiniMap(modele.getPlayer().getX(), modele.getPlayer().getY(),modele);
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
//        Rectangle[][] newNeighbors=this.getNeighbors(x,y,RANGE,modele,5);
//
//        for(int ligne=0;ligne<this.miniMap.length;ligne++){
//            for(int col=0;col<this.miniMap[0].length;col++){
//                this.miniMap[ligne][col]=newNeighbors[ligne][col];
//            }
//        }

        for(int ligne=x-RANGE;ligne<=(x+RANGE);ligne++){
            for(int col=y-RANGE;col<=(y+RANGE);col++){
                Rectangle toRedraw=this.miniMap[ligne-(x-RANGE)][col-(y-RANGE)];
                try {
                    if(modele.isWall(ligne,col)){
                        toRedraw.setFill(Color.BLACK);
                    }else if(modele.isExit(ligne,col)){
                        toRedraw.setFill(Color.GREEN);
                    }else {
                        toRedraw.setFill(Color.WHITE);
                    }
                }catch (ArrayIndexOutOfBoundsException e){
                    toRedraw.setFill(Color.BLUE);
                }
            }
        }
        this.joueur=this.miniMap[RANGE][RANGE];
        this.joueur.setFill(Color.RED);
    }

//    /**
//     * Récuperer le contour d'une case pour l'afficher en mini-map
//     * @param x La ligne de la cellule ciblee
//     * @param y La colonne de la cellule ciblee
//     * @param range Distance de vision
//     * @return Le tableau de Rectangle a visualiser
//     */
//    private Rectangle[][] getNeighbors(int x, int y, int range, LabyrintheGenerique modele, int cellSize){
//        Rectangle[][] neighbors=new Rectangle[2*range+1][2*range+1];
//        for(int ligne=x-range; ligne<=(x+range); ligne++){
//            for(int col=y-range; col<=(y+range); col++){
//                Rectangle rect=new Rectangle();
//                rect.setHeight(cellSize);
//                rect.setWidth(cellSize);
//                try {
//                    if(modele.isWall(ligne,col)){
//                        rect.setFill(Color.BLACK);
//                    }else {
//                        rect.setFill(Color.WHITE);
//                    }
//                }catch (ArrayIndexOutOfBoundsException e) {
//                    rect.setFill(Color.BLACK);
//                }
//                neighbors[ligne - (x-range)][col - (y-range)]=rect;
//                System.out.println("Rectangle ["+ligne+"]["+col+"]");
//            };
//        }
//        this.joueur=neighbors[range][range];
//        this.joueur.setFill(Color.RED);
//        return neighbors;
//    }




    public void updateMove(int x, int y,LabyrintheGenerique modele) {
        updateMiniMap(x,y,modele);
    }
}
