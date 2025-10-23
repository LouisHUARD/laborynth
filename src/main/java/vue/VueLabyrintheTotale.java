package vue;
import controleur.ControlleurLabyrinthe;
import javafx.animation.FadeTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;
import modele.gestionPartie.Labyrinthe;
import modele.gestionPartie.LabyrintheGenerique;


public class VueLabyrintheTotale extends VueLabyrinthe {


    protected ControlleurLabyrinthe controlleur;

    private Rectangle[][] maze;
    private Rectangle joueur;

    private GridPane mazeGrid;
    private GridPane buttons;
    private Label affichagePas;

    private StackPane mazeStack;

    private int steps;

    public VueLabyrintheTotale(LabyrintheGenerique modele) {
        super(modele);
    }


    @Override
    public void updateMove(LabyrintheGenerique modele) { //A chaque mouvement
        this.redrawPlayer(modele.getPlayer().getX(),modele.getPlayer().getY());
    }

    public Scene getMazeScene() {
        return mazeScene;
    }


    public void makeMoveButtons(){
        GridPane buttons=new GridPane();
        Button up=new Button("U");
        up.setOnAction((e)->controlleur.movedUp());
        Button left=new Button("L");
        left.setOnAction((e)->controlleur.movedLeft());
        Button down=new Button("D");
        down.setOnAction((e)->controlleur.movedDown());
        Button right=new Button("R");
        right.setOnAction((e)->controlleur.movedRight());
        //Grid
        buttons.add(up,1,0,1,1);
        buttons.add(left,0,1,1,1);
        buttons.add(down,1,1,1,1);
        buttons.add(right,2,1,1,1);

        this.buttons=buttons;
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
        mazeContainer.getChildren().add(this.mazeGrid);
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


        this.makeMoveButtons();
        this.affichagePas=new Label(0 + " pas");
        this.affichagePas.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        HBox buttonsContainer=new HBox(this.buttons);
        buttonsContainer.setAlignment(Pos.CENTER);

        bottomContainer.getChildren().addAll(buttonsContainer   ,this.affichagePas);


        mazeLayer.getChildren().addAll(mazeContainer,bottomContainer);

        this.redrawPlayer(modele.getPlayer().getX(),modele.getPlayer().getY());

        return mazeLayer;
    }


}