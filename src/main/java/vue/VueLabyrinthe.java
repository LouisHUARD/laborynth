package vue;

import controleur.MazeController;
import game.GameManager;
import game.StageManager;
import javafx.animation.FadeTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;
import modele.generationLabyrinthe.Generators.ImperfectGenerators.MazeGeneratorPathFirstWallsLast;
import modele.generationLabyrinthe.SimpleMazeFactory;
import modele.gestionPartie.Case;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;

import java.util.List;

public abstract class VueLabyrinthe implements VueLabyrintheGenerique{
    protected Scene mazeScene;

    protected MazeController controlleur;
    protected Rectangle[][] maze;
    protected Rectangle joueur;
    protected GridPane mazeGrid;
    protected StackPane mazeStack;


    public VueLabyrinthe(LabyrintheGenerique modele){
        modele.addObserver(this);
        //Partie controleur
        this.controlleur=new MazeController(modele);
        //Partie visuelle

        //Parent
        StackPane parent= new StackPane();
        this.mazeStack = parent;
        this.mazeScene=new Scene(parent,600,400);

        //DessinerLabyrinthe
        VBox mazeLayer=this.makeMazeLayer(modele);

        HBox quitButtonBox=new HBox();
        quitButtonBox.setAlignment(Pos.CENTER_RIGHT);
        Button quitButton=new Button("Quitter");
        quitButton.setOnAction(e->{
            if(GameManager.getInstance().isModeProgression()){
                StageManager.getInstance().changeScene(new VueSelectionDefi().getScene());
            }else {
                StageManager.getInstance().changeScene(new VueMenuLibre().getScene());
            }        });
        quitButtonBox.getChildren().add(quitButton);
        mazeLayer.getChildren().addAll(quitButtonBox);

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
    public Scene getScene() {
        return mazeScene;
    }

    public void drawMaze(LabyrintheGenerique modele, int cellSize) {


        int width=modele.getWidth();
        int height=modele.getHeight();

        this.maze=new Rectangle[height][width];
        this.mazeGrid=new GridPane();

        if(modele.isNull()) return;


        for(int lin=0; lin<height; lin++){
            for(int col=0; col<width; col++){

                Rectangle rect = new Rectangle(cellSize,cellSize);

                this.maze[lin][col] = rect;

                if(this.drawAWall(modele,lin,col)){
                    rect.setFill(Color.BLACK);
                }else {
                    rect.setFill(Color.WHITE);
                }

                mazeGrid.add(rect,col,lin);

                rect.heightProperty().bind(rect.widthProperty());
                this.maze[lin][col].widthProperty().bind(this.mazeGrid.widthProperty().divide(maze[0].length));
                this.maze[lin][col].heightProperty().bind(this.mazeGrid.heightProperty().divide(maze.length));

                }
            }


//        for (int lin=0; lin<height; lin++){
//            for (int col=0; col<width; col++){
//                Rectangle rect=new Rectangle();
//                rect.setHeight(cellSize);
//                rect.setWidth(cellSize);
//                if(modele.isWall(lin,col,lin,col)){//TODO Revoir avec Jerome
//                    rect.setFill(Color.BLACK);
//                }else {
//                    rect.setFill(Color.WHITE);
//                }
//                this.maze[lin][col]=rect;
//                this.mazeGrid.add(rect,col,lin);
//
//                rect.heightProperty().bind(rect.widthProperty());
//
//                this.maze[lin][col].widthProperty().bind(this.mazeGrid.widthProperty().divide(maze[0].length));
//                this.maze[lin][col].heightProperty().bind(this.mazeGrid.heightProperty().divide(maze.length));
//            }
//        }
        this.maze[modele.getExit().getLigne()][modele.getExit().getColonne()].setFill(Color.GREEN);
        this.mazeGrid.setHgap(0.5);
        this.mazeGrid.setVgap(0.5);
        this.mazeGrid.setMinWidth(100);
        this.mazeGrid.setMinHeight(100);

        this.mazeGrid.setAlignment(Pos.CENTER);
    }

    public boolean drawAWall(LabyrintheGenerique modele,int ligne, int colonne) {
        boolean isWall=true;
        List<Case> voisins=modele.getNeighbors(new Case(ligne,colonne));
        for(Case voisin : voisins){
            if(modele.canMoveFromTo(voisin.getLigne(),voisin.getColonne(),ligne,colonne)) {
                isWall=false;
                break;
            }
        }
        return isWall;
    }

    public VBox generateVictoryScene(LabyrintheGenerique modele){
        VBox victoryLayer=new VBox();

        victoryLayer.setAlignment(Pos.CENTER);
        victoryLayer.setSpacing(20);
        victoryLayer.setPadding(new Insets(20));
        victoryLayer.setMaxSize(Double.MAX_VALUE,Double.MAX_VALUE);
        victoryLayer.setStyle("-fx-background-color: rgba(0, 0, 0, 0.6);");

        Label victoryLabel=new Label("Victoire");
        victoryLabel.setTextFill(Color.WHITE);
        victoryLabel.setStyle(" -fx-font-size: 80px; -fx-font-weight: bold; -fx-text-alignment: center;");

        Label stepsDescr=new Label("Vous avez réussi en "+modele.getSteps()+" pas");
        stepsDescr.setTextFill(Color.WHITE);
        victoryLabel.setStyle("-fx-font-size : 40px; -fx-text-alignment: center;");
        Button backButton = getBackButton(modele);
        victoryLayer.getChildren().addAll(victoryLabel,stepsDescr,backButton);
        FadeTransition fadeIn = new FadeTransition(Duration.seconds(0.5), victoryLayer);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        fadeIn.play();
        return victoryLayer;
    }

    private Button getBackButton(LabyrintheGenerique modele) {
        Button backButton=new Button("Retour");
        backButton.setOnAction(e->{
            if(GameManager.getInstance().isModeProgression()){
                GameManager.getInstance().getJoueurActif().setMedal(GameManager.getInstance().getEtape(), GameManager.getInstance().getDefi(), modele.getMedal());
                GameManager.getInstance().getJoueurActif().save();
                StageManager.getInstance().changeScene(new VueSelectionDefi().getScene());
            }else {
                StageManager.getInstance().changeScene(new VueMenuLibre().getScene());
            }
        });
        backButton.setTextFill(Color.WHITE);
        backButton.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-background-color: linear-gradient(to bottom, #00A2ED, #106ebe);");
        return backButton;
    }

    public abstract VBox makeMazeLayer(LabyrintheGenerique modele);
//    public abstract void redrawPlayer(int x, int y);
    @Override
    public abstract void updateMove(int x, int y,LabyrintheGenerique modele);

    @Override
    public void updateWin(LabyrintheGenerique modele) {
        this.joueur.setFill(Color.YELLOW);
        this.mazeScene.setOnKeyPressed(null);
        this.mazeStack.getChildren().add(this.generateVictoryScene(modele));
    }

}


