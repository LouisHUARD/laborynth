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



public class VueLabyrinthe extends Stage implements Vue {

    protected ControlleurLabyrinthe controlleur;
    private Rectangle[][] maze;

    private GridPane mazeGrid;

    private Rectangle joueur;
    public VueLabyrinthe(
//        ModeleLabyrinte modele
        ){

        VBox conteneurPrincipal=new VBox();

        GridPane gp=this.createGridPane();
        gp.setMinWidth(100);
        gp.setMinHeight(100);
        GridPane buttons=new GridPane();
        Button up=new Button("↑");
//        up.setOnAction(()->controlleur.up);
        Button left=new Button("←");
        Button down=new Button("↓");
        Button right=new Button("→");
        //Grid
        buttons.add(up,1,0,1,1);
        buttons.add(left,0,1,1,1);
        buttons.add(down,1,1,1,1);
        buttons.add(right,2,1,1,1);

        conteneurPrincipal.getChildren().addAll(gp,buttons);
        this.setScene(new Scene(conteneurPrincipal));
        this.show();
    }

    public Rectangle[][] drawMaze(int size){

//        boolean[][] realMaze=modele.getMaze();
        boolean[][] realMaze={{true,true,true},{false,true,false},{false,false,false}};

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
            this.drawPlayer(this.modele.getJoueur());
        }

//        this.joueur=maze[modele.getXJoueur][modele.getYJoueur];
        this.joueur=maze[0][1];
        return maze;
    }

    public GridPane createGridPane(){
        Rectangle[][] rects=this.drawMaze(30);
        GridPane gp=new GridPane();
        for(int lin=0; lin<rects.length; lin++){
            for(int col=0; col<rects[0].length; col++){
                gp.add(rects[lin][col],col,lin);
            }
        }
        return gp;
    }

    public void drawPlayer(int x, int y){
        if(this.joueur!=null){
            this.joueur.setFill(Color.WHITE);
        }
        this.joueur=this.maze[x][y];
        this.joueur.setFill(Color.RED);
    }
    public void drawPlayer(Case caseJoueur){
        this.drawPlayer(caseJoueur.getX(),caseJoueur.getY());
    }
//    public void drawPlayer(double x, double y){
//        GraphicsContext gc=this.maze.getGraphicsContext2D();
//        gc.setFill(Color.RED);
//        gc.fillRect(x*,y);
//    }

    @Override
    public void update() {

    }
}
