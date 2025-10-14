package vue;
import controleur.ControlleurLabyrinthe;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import modele.ModeleLabyrinthe;


public class VueLabyrinthe extends Scene implements Vue {

    protected ControlleurLabyrinthe controlleur;
    protected ModeleLabyrinthe modele;

    private Rectangle[][] maze;

    private GridPane mazeGrid;

    private Rectangle joueur;
    public VueLabyrinthe(
        ModeleLabyrinthe modele
        ){
        super(new VBox());
        VBox conteneurPrincipal=(VBox) this.getRoot(); //???

        this.controlleur=new ControlleurLabyrinthe(modele);
        this.modele=modele;

        this.maze=this.drawMaze(20);

        GridPane gp=this.createGridPane(this.maze);
        gp.setMinWidth(100);
        gp.setMinHeight(100);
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

        conteneurPrincipal.getChildren().addAll(gp,buttons);

        this.redrawPlayer(0,0);


    }

    public Rectangle[][] drawMaze(int size){

//        boolean[][] realMaze=modele.getMaze();
        boolean[][] realMaze={{false,false,false,false,false},{false,true,false,true,true},{true,false,false,false,true}};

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
        return maze;
    }

    public GridPane createGridPane(Rectangle[][] maze){
        GridPane gp=new GridPane();
        for(int lin=0; lin<maze.length; lin++){
            for(int col=0; col<maze[0].length; col++){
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


//    public void drawPlayer(Case caseJoueur){
//        this.drawPlayer(caseJoueur.getX(),caseJoueur.getY());
//    }


    @Override
    public void update() { //A chaque mouvement
        this.redrawPlayer(this.modele.getPlayerX(),this.modele.getPlayerY());
    }
}
