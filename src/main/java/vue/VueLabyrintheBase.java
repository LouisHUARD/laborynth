package vue;
import controleur.ControlleurLabyrinthe;
import javafx.animation.FadeTransition;
import javafx.event.ActionEvent;
import javafx.event.EventType;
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

import java.awt.event.KeyEvent;


public class VueLabyrintheBase implements VueLabyrinthe {

    private Scene mazeScene;

    protected ControlleurLabyrinthe controlleur;

    private Rectangle[][] maze;
    private Rectangle joueur;

    private GridPane mazeGrid;
    private GridPane buttons;
    private Label affichagePas;

    private StackPane mazeStack;

    private int steps;

    public VueLabyrintheBase(Labyrinthe modele){
        //Partie controleur
        this.controlleur=new ControlleurLabyrinthe(modele);

        //Partie visuelle

        //Parent
        StackPane parent= new StackPane();
        this.mazeStack = parent;
        this.mazeScene=new Scene(parent,600,400);

        //DessinerLabyrinthe
        VBox mazeLayer=this.makeMazeLayer(modele);

        //GestionDesTouches
        parent.setFocusTraversable(true);
        parent.setOnMouseClicked(e -> parent.requestFocus()); // optionnel
        parent.requestFocus();

        this.mazeScene.setOnKeyPressed(event -> {
            parent.requestFocus();
            switch (event.getCode()) {
                case UP:
                case Z:
                    controlleur.movedUp();
                    break;
                case DOWN:
                case S:
                    controlleur.movedDown();
                    break;
                case LEFT:
                case Q:
                    controlleur.movedLeft();
                    break;
                case RIGHT:
                case D:
                    controlleur.movedRight();
                    break;
                default:
                    break;
            }
        });

        parent.prefWidthProperty().bind(mazeLayer.widthProperty());
        parent.prefHeightProperty().bind(mazeLayer.heightProperty());

        parent.getChildren().add(mazeLayer);


    }



    @Override
    public void update() {
//        for(int blink=0; blink<5; blink++){
//            this.joueur.setFill(Color.BLUE);
//            try {
//            Thread.sleep(1000);
//            }catch (InterruptedException e){
//                e.printStackTrace();
//            }
        this.joueur.setFill(Color.YELLOW);
        this.mazeScene.setOnKeyPressed(null);
        this.mazeStack.getChildren().add(this.generateVictoryScene());
//        }
    }

    @Override
    public void update(int x, int y) { //A chaque mouvement
        this.redrawPlayer(x,y);
    }

    public Scene getMazeScene() {
        return mazeScene;
    }

    public void drawMaze(LabyrintheGenerique modele, int cellSize) {

        int width=modele.getWidth();
        int height=modele.getHeight();

        this.maze=new Rectangle[height][width];
        this.mazeGrid=new GridPane();


        for (int lin=0; lin<height; lin++){
            for (int col=0; col<width; col++){
                Rectangle rect=new Rectangle();
                rect.setHeight(cellSize);
                rect.setWidth(cellSize);
                if(modele.isWall(lin,col)){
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
        this.maze[modele.getExit().getX()][modele.getExit().getY()].setFill(Color.GREEN);
        this.mazeGrid.setHgap(0.5);
        this.mazeGrid.setVgap(0.5);
        this.mazeGrid.setMinWidth(100);
        this.mazeGrid.setMinHeight(100);

        this.mazeGrid.setAlignment(Pos.CENTER);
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

    public VBox generateVictoryScene(){
        VBox victoryLayer=new VBox();

        victoryLayer.setAlignment(Pos.CENTER);
        victoryLayer.setSpacing(20);
        victoryLayer.setPadding(new Insets(20));
        victoryLayer.setMaxSize(Double.MAX_VALUE,Double.MAX_VALUE);
        victoryLayer.setStyle("-fx-background-color: rgba(0, 0, 0, 0.6);");

        Label victoryLabel=new Label("Victoire");
        victoryLabel.setTextFill(Color.WHITE);
        victoryLabel.setStyle(" -fx-font-size: 80px; -fx-font-weight: bold; -fx-text-alignment: center;");

        Label stepsDescr=new Label("Vous avez réussi en "+this.steps+" pas");
        stepsDescr.setTextFill(Color.WHITE);
        victoryLabel.setStyle("-fx-font-size : 40px; -fx-text-alignment: center;");
        Button backButton=new Button("Retour");
        backButton.setTextFill(Color.WHITE);
        backButton.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-background-color: linear-gradient(to bottom, #00A2ED, #106ebe);");
        backButton.setOnAction((e)->{

        });
        victoryLayer.getChildren().addAll(victoryLabel,stepsDescr,backButton);
        FadeTransition fadeIn = new FadeTransition(Duration.seconds(0.5), victoryLayer);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        fadeIn.play();
        return victoryLayer;
    }
}