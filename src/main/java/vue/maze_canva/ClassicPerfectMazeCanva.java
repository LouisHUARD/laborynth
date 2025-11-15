//package vue.maze_canva;
//
//import javafx.scene.canvas.Canvas;
//import javafx.scene.canvas.GraphicsContext;
//import modele.gestionPartie.LabyrintheParfait;
//
//public class ClassicPerfectMazeCanva {
//    private LabyrintheParfait lab;
//    private Canvas canvas;
//
//    //enlever static si Paramètres définis
//    private final static int CANVA_WIDTH=1000;
//    private final static int CANVA_HEIGHT=1000;
//    private final static int CASE_DIM=40;
//    private final static int WALL_WIDTH=5;
//
//    public ClassicPerfectMazeCanva(LabyrintheParfait lab, Canvas canvas) {
//        this.lab = lab;
//        this.canvas = canvas;
//    }
//    public ClassicPerfectMazeCanva(LabyrintheParfait lab){
//        this(lab,new Canvas(ClassicPerfectMazeCanva.CANVA_WIDTH,CANVA_HEIGHT));
//    }
//
//    public void draw(){
//        GraphicsContext gc = canvas.getGraphicsContext2D();
//        gc.clearRect(0, 0, CANVA_WIDTH, CANVA_HEIGHT);
//        drawNodes();
//        drawHorizontalWalls();
//        drawVerticalWalls();
//        drawPlayer();
//    }
//    public Canvas getCanva(){
//        return this.canvas;
//    }
//    private void drawNodes(){
//        int rows = lab.getHorizontalWalls().length;
//        int cols = lab.getVerticalWalls()[0].length;
//        GraphicsContext gc = canvas.getGraphicsContext2D();
//
//        for(int i=0;i<rows;i++){
//            for(int j=0;j<cols;j++){
//                gc.strokeRect((CASE_DIM+WALL_WIDTH)*i,(CASE_DIM+WALL_WIDTH)*j,WALL_WIDTH,WALL_WIDTH);
//            }
//        }
//    }
//    private void drawHorizontalWalls(){
//        boolean[][] walls = lab.getHorizontalWalls();
//        int rows=walls.length;
//        int cols =walls[0].length;
//
//        GraphicsContext gc = canvas.getGraphicsContext2D();
//
//        for(int i=0;i<cols;i++){
//            for(int j=0;j<rows;j++){
//                if(walls[j][i]){
//                    gc.fillRect(WALL_WIDTH+(CASE_DIM+WALL_WIDTH)*i,(CASE_DIM+WALL_WIDTH)*j,CASE_DIM,WALL_WIDTH);
//                }
//            }
//        }
//    }
//    private void drawVerticalWalls(){
//        boolean[][] walls = lab.getVerticalWalls();
//        int rows=walls[0].length;
//        int cols =walls.length;
//
//        GraphicsContext gc = canvas.getGraphicsContext2D();
//
//        for(int i=0;i<rows;i++){
//            for(int j=0;j<cols;j++){
//                if(walls[j][i]){
//                    gc.fillRect((CASE_DIM+WALL_WIDTH)*i,WALL_WIDTH+(CASE_DIM+WALL_WIDTH)*j,WALL_WIDTH,CASE_DIM);
//
//                }
//            }
//        }
//    }
//    private void drawPlayer(){
//        double posX = lab.getPlayer().getLigne();
//        double posY = lab.getPlayer().getColonne();
//        posX = (WALL_WIDTH+0.2*CASE_DIM)+posX*(CASE_DIM+WALL_WIDTH);
//        posY = (WALL_WIDTH+0.2*CASE_DIM)+posY*(CASE_DIM+WALL_WIDTH);
//
//        GraphicsContext gc = canvas.getGraphicsContext2D();
//        gc.fillOval(posX, posY, 0.6*CASE_DIM, 0.6*CASE_DIM);
//    }
//
//
//}
