package vue;
import controleur.ControlleurLabyrinthe;
import javafx.event.ActionEvent;
import javafx.event.EventType;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import modele.gestionPartie.Labyrinthe;

import java.awt.event.KeyEvent;


public class VueLabyrintheBase extends Scene implements VueLabyrinthe {

    protected ControlleurLabyrinthe controlleur;
//    protected Labyrinthe modele;

    private Rectangle[][] maze;

    private GridPane mazeGrid;

    private StackPane mazeStack;

    private Rectangle joueur;

    private int steps;

    public VueLabyrintheBase(Labyrinthe modele){
        //Création du conteneur principal
        super(new StackPane());
        StackPane parent=(StackPane) this.getRoot();
        this.mazeStack=parent;
        this.controlleur=new ControlleurLabyrinthe(modele);
        this.steps=0;


        Pane mazePane=this.makeMazePane(modele);

        parent.setFocusTraversable(true);
        parent.setOnMouseClicked(e -> parent.requestFocus()); // optionnel
        parent.requestFocus();

        this.setOnKeyPressed(event -> {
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

        parent.prefWidthProperty().bind(mazePane.widthProperty());
        parent.prefHeightProperty().bind(mazePane.heightProperty());

        parent.getChildren().add(mazePane);


    }

    public Pane makeMazePane(Labyrinthe modele){

        Pane pane=new Pane();

        VBox conteneurPrincipal=new VBox(); //???
        this.maze=this.drawMaze(20,modele);

        GridPane gp=this.createMazeGridPane(this.maze);
        this.mazeGrid=gp;
        gp.setMinWidth(100);
        gp.setMinHeight(100);

        GridPane buttons=this.makeMoveButtons();

        //Pour responsive
        gp.prefWidthProperty().bind(conteneurPrincipal.widthProperty());
        gp.prefHeightProperty().bind(conteneurPrincipal.heightProperty().subtract(buttons.heightProperty()));

        conteneurPrincipal.getChildren().addAll(gp,buttons);
        pane.getChildren().addAll(conteneurPrincipal);

        this.redrawPlayer(modele.getPlayerX(),modele.getPlayerY());

        pane.prefWidthProperty().bind(conteneurPrincipal.widthProperty());
        pane.prefHeightProperty().bind(conteneurPrincipal.heightProperty());

        return pane;
    }

    public GridPane makeMoveButtons(){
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

        return buttons;
    }

    public Rectangle[][] drawMaze(int size, Labyrinthe modele){

        boolean[][] realMaze=modele.getMaze();

        for (int i = 0; i < realMaze.length; i++) {
            for (int j = 0; j < realMaze[0].length; j++) {
                System.out.print(realMaze[i][j] ? "#" : ".");
            }
            System.out.println();
        }

        Rectangle[][] maze=new Rectangle[realMaze.length][realMaze[0].length];

        for(int line=0; line<maze.length; line++){
            for(int col=0; col<maze[0].length; col++){
                Rectangle rect=new Rectangle();
                rect.setWidth(size);
                rect.setHeight(size);

                if(realMaze[line][col]){
                    rect.setFill(Color.BLACK);
                }else {
                    rect.setFill(Color.WHITE);
                }
                maze[line][col]=rect;
            }
        }
        int[] exitCoords=modele.getExitCoords();
        maze[exitCoords[0]][exitCoords[1]].setFill(Color.GREEN);
        return maze;
    }

    public GridPane createMazeGridPane(Rectangle[][] maze){
        GridPane gp=new GridPane();
        for(int lin=0; lin<maze.length; lin++){
            for(int col=0; col<maze[0].length; col++){
                //Pour responsive
                maze[lin][col].widthProperty().bind(gp.widthProperty().divide(maze[0].length));
                maze[lin][col].heightProperty().bind(gp.heightProperty().divide(maze.length));

                gp.add(maze[lin][col],col,lin);

            }
        }
        return gp;
    }

    public void redrawPlayer(int x, int y){
        if(this.joueur!=null){
            this.joueur.setFill(Color.WHITE);
        }
        this.joueur=this.maze[x][y];
        this.joueur.setFill(Color.RED);
    }




    public Pane generateVictoryScene(){
        Pane victoryPane=new Pane();
        victoryPane.setOpacity(0.5);

        VBox conteneurPrincipal=new VBox();
        Label victoryLabel=new Label("Victoire");
        victoryLabel.setOpacity(1);
        Label stepsDescr=new Label("Vous avez réussi en "+this.steps+" étapes");
        victoryLabel.setOpacity(1);
        Button backButton=new Button("Continuer");
        backButton.setOnAction((e)->{

        });
        backButton.setOpacity(1);
        conteneurPrincipal.getChildren().addAll(victoryLabel,stepsDescr,backButton);
        victoryPane.getChildren().add(conteneurPrincipal);

        return victoryPane;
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
//        }
    }

    @Override
    public void update(int x, int y) { //A chaque mouvement
        this.steps++;
        this.redrawPlayer(x,y);
    }
}
