package vue;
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
import modele.generationLabyrinthe.exceptions.TooFewCellsLeftException;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;


public class VueLabyrintheTotale extends VueLabyrinthe {

    private GridPane buttons;
    private Label affichagePas;
    private int steps;

    public VueLabyrintheTotale(LabyrintheGenerique modele) {
        super(modele);

    }


    @Override
    public void updateMove(int x, int y,LabyrintheGenerique modele) { //A chaque mouvement
        this.redrawPlayer(x,y);
        int stepCount=Integer.parseInt(affichagePas.getText().split(" ")[0])+1;
        this.affichagePas.setText(stepCount+" pas");
    }

    public void makeMoveButtons(){
        GridPane buttons=new GridPane();
        Button up=new Button("Z");
        up.setOnAction((e)->controlleur.movedUp());
        Button left=new Button("Q");
        left.setOnAction((e)->controlleur.movedLeft());
        Button down=new Button("S");
        down.setOnAction((e)->controlleur.movedDown());
        Button right=new Button("D");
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


        this.makeMoveButtons();
        this.affichagePas=new Label(0 + " pas");
        this.affichagePas.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        HBox buttonsContainer=new HBox(this.buttons);
        buttonsContainer.setAlignment(Pos.CENTER);

        bottomContainer.getChildren().addAll(buttonsContainer,this.affichagePas);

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

    public static void main(String[] args) {
        LabyrintheGenerique test=new SimpleMazeFactory().makeMaze(10,15, Difficulty.HARD,new MazeGeneratorPathFirstWallsLast());
        Stage stage=new Stage();
        stage.setScene(new VueLabyrintheTotale(test).getScene());
    }

}