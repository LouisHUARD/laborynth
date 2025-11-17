package vue.maze.maze_rectangle;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import modele.generationLabyrinthe.Generators.ImperfectGenerators.MazeGeneratorPathFirstWallsLast;
import modele.generationLabyrinthe.SimpleMazeFactory;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;
import vue.maze.VueLabyrinthe;


public class VueLabyrintheTotale extends VueLabyrinthe {

    public VueLabyrintheTotale(LabyrintheGenerique modele) {
        super(modele);

    }


    @Override
    public void updateMove(int x, int y,LabyrintheGenerique modele) { //A chaque mouvement
        this.redrawPlayer(x,y);
        controlleur.updateStepCount();

    }

    public void redrawPlayer(int x, int y){
        if(this.joueur!=null){
            this.joueur.setFill(Color.WHITE);
        }
        this.joueur=this.maze[x][y];
        this.joueur.setFill(Color.RED);
    }


    public VBox makeMazeLayer(LabyrintheGenerique modele){
        VBox mazeLayer=new VBox();
        mazeLayer.setAlignment(Pos.CENTER);
        mazeLayer.setSpacing(20);
        mazeLayer.setPadding(new Insets(20));

        HBox mazeContainer=new HBox();
        mazeContainer.setAlignment(Pos.CENTER);
        this.drawMaze(modele,10);
        mazeContainer.getChildren().add(super.mazeGrid);
        mazeGrid.setStyle("""
            -fx-background-color: #dcdcdc;
            -fx-border-color: #888;
            -fx-border-width: 2px;""");
        HBox.setHgrow(mazeGrid, Priority.ALWAYS);
        mazeGrid.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        VBox.setVgrow(mazeContainer, Priority.ALWAYS);
        mazeContainer.setPadding(new Insets(10));
        mazeContainer.setStyle("-fx-background-color: linear-gradient(to bottom, #fafafa, #dcdcdc);");


        HBox bottomContainer=new HBox();
        bottomContainer.setAlignment(Pos.CENTER);
        bottomContainer.setSpacing(30);
        bottomContainer.setPadding(new Insets(10));


        GridPane moveButtons = controlleur.makeMoveButtons();
        Label affichagePas=controlleur.makeStepCounter();
        affichagePas.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        HBox buttonsContainer=new HBox(moveButtons);
        buttonsContainer.setAlignment(Pos.CENTER);

        bottomContainer.getChildren().addAll(buttonsContainer,affichagePas);

        mazeLayer.getChildren().addAll(mazeContainer,bottomContainer);

        try {
            this.redrawPlayer(modele.getPlayer().getLigne(),modele.getPlayer().getColonne());
        }catch (NullPointerException e){
            System.err.println("LabyrintheNull !");
        }

        return mazeLayer;
    }

    public Scene getMazeScene() {
        return mazeScene;
    }


}