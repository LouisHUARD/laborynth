//package vue.maze_canva;
//
//import controleur.MazeController;
//import javafx.scene.Scene;
//import javafx.scene.layout.VBox;
//import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;
//import modele.gestionPartie.LabyrintheParfait;
//import vue.VueLabyrintheGenerique;
//
//public class VuePartieLabyrintheParfait implements VueLabyrintheGenerique {
//    protected Scene scene;
//    protected MazeController controller;
//    protected ClassicPerfectMazeCanva canva;
//
//    public VuePartieLabyrintheParfait() {
//
//        boolean[][] horizontal = new boolean[][]{
//                {true,true,true},
//                {true,false,false},
//                {false,false,true},
//                {true,true,true}
//        };
//        boolean[][] vertical = new boolean[][]{
//                {true,false,true,true},
//                {true,true,false,true},
//                {true,false,false,true}
//
//        };
//
//        LabyrintheParfait lab= new LabyrintheParfait(horizontal,vertical);
//        lab.addObserver(this);
//        controller=new MazeController(lab);
//        VBox container = new VBox();
//        canva = new ClassicPerfectMazeCanva(lab);
//
//        canva.draw();
//        container.getChildren().add(canva.getCanva());
//        scene =  new Scene(container);
//    }
//
//    @Override
//    public void updateWin(LabyrintheGenerique modele) {
//
//    }
//
//    @Override
//    public void updateMove(int x, int y, LabyrintheGenerique modele) {
//        canva.draw();
//    }
//
//    @Override
//    public Scene getScene() {
//        return scene;
//    }
//}
