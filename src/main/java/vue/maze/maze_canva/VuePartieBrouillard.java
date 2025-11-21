package vue.maze.maze_canva;

import controleur.maze.PerfectMazeController;
import game.StageManager;
import javafx.animation.FadeTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Popup;
import javafx.util.Duration;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;
import modele.gestionPartie.Labyrinthes.LabyrintheParfait;
import vue.VueLabyrintheGenerique;


public class VuePartieBrouillard implements VueLabyrintheGenerique {
    protected Scene scene;
    protected PerfectMazeController controller;
    private FogMazeCanva fogMaze;
    private Popup map;
    public VuePartieBrouillard() {

//        boolean[][] horizontal = new boolean[][]{
//                {true,true,true,true},
//                {true,false,false,false},
//                {false,false,true,true},
//                {true,true,true,true}
//        };
//        boolean[][] horizontal = {
//                {true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true},
//                {false,false,false,true,false,true,false,true,false,false,false,true,false,false,true,false,true,false,true,false,false,false,true,false,true,false,true,false,true,false,false,false,true,false,false,true,false,false,true,true},
//                {true,false,true,false,false,true,false,false,true,false,false,false,false,true,true,false,false,true,false,true,true,true,false,true,false,true,false,true,false,true,true,false,false,false,true,false,false,true,false,true},
//                {true,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,true,false,true,false,false},
//                {true,false,true,false,false,true,false,true,true,false,false,true,true,false,true,false,true,false,true,false,false,false,true,false,true,false,true,false,true,false,false,false,true,false,false,true,false,true,true,false},
//                {true,false,false,true,true,false,true,false,false,true,false,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,true,false,false,true,true,false,true,false,false,true},
//                {true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,true,false,false,true},
//                {true,true,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,true,false,true,false,false,true},
//                {true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,false,true,false,true,true,false,true,true},
//                {true,true,false,true,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true},
//                {true,false,true,false,false,true,false,true,false,false,true,false,false,true,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,true,true,false,true,false,true,true},
//                {true,true,false,true,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,true,false,false,true,false,false},
//                {true,false,true,false,false,true,false,true,false,true,false,true,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,true,false,false,true,false},
//                {true,true,false,true,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,true,false,false,true,true},
//                {true,false,true,false,false,true,false,true,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,false,true,false,false,true,false,true,true,false,true,true},
//                {true,true,false,true,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,true,false,false,true,false,true,true},
//                {true,false,true,false,false,true,false,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,true,false,true,true},
//                {true,true,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,false,true,true,false,false,true,true,false,false,true,false,true},
//                {true,false,true,false,true,false,false,true,false,true,false,false,true,false,false,true,false,true,false,true,true,false,true,false,true,false,false,true,false,true,true,false,false,true,false,true,true,false,true,true},
//                {true,false,false,false,false,true,true,false,true,false,true,false,false,true,true,false,true,false,true,false,true,false,true,false,false,true,true,false,true,false,true,false,true,false,true,false,true,false,false,true},
//                {true,false,true,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,true,false,true,true},
//                {true,false,false,true,false,false,true,false,false,true,false,true,false,true,true,false,true,false,true,false,true,false,true,false,false,true,true,false,true,false,true,false,true,false,true,false,true,false,false,true},
//                {true,true,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,true,false},
//                {true,false,true,false,false,true,false,true,false,true,false,true,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,false,true,true,false,true,false,true,false,true},
//                {true,true,false,true,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,true,false,true,true},
//                {true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,true,false,false,true,true,false,true,true,false,false,true,false},
//                {true,true,false,true,true,false,true,false,true,false,true,false,true,false,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,true,false,true,false,true,true},
//                {true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,true,false,false,true,true},
//                {true,true,false,true,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true},
//                {true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true}
//        };
        boolean[][] horizontal = {
                {false,false,false,true,false,true,false,true,false,false,false,true,false,false,true,false,true,false,true,false,false,false,true,false,true,false,true,false,true,false,false,false,true,false,false,true,false,false,true,true},
                {true,false,true,false,false,true,false,false,true,false,false,false,false,true,true,false,false,true,false,true,true,true,false,true,false,true,false,true,false,true,true,false,false,false,true,false,false,true,false,true},
                {true,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,true,false,true,false,false},
                {true,false,true,false,false,true,false,true,true,false,false,true,true,false,true,false,true,false,true,false,false,false,true,false,true,false,true,false,true,false,false,false,true,false,false,true,false,true,true,false},
                {true,false,false,true,true,false,true,false,false,true,false,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,true,false,false,true,true,false,true,false,false,true},
                {true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,true,false,false,true},
                {true,true,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,true,false,true,false,false,true},
                {true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,false,true,false,true,true,false,true,true},
                {true,true,false,true,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true},
                {true,false,true,false,false,true,false,true,false,false,true,false,false,true,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,true,true,false,true,false,true,true},
                {true,true,false,true,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,true,false,false,true,false,false},
                {true,false,true,false,false,true,false,true,false,true,false,true,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,true,false,false,true,false},
                {true,true,false,true,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,true,false,false,true,true},
                {true,false,true,false,false,true,false,true,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,false,true,false,false,true,false,true,true,false,true,true},
                {true,true,false,true,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,true,false,false,true,false,true,true},
                {true,false,true,false,false,true,false,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,true,false,true,true},
                {true,true,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,false,true,true,false,false,true,true,false,false,true,false,true},
                {true,false,true,false,true,false,false,true,false,true,false,false,true,false,false,true,false,true,false,true,true,false,true,false,true,false,false,true,false,true,true,false,false,true,false,true,true,false,true,true},
                {true,false,false,false,false,true,true,false,true,false,true,false,false,true,true,false,true,false,true,false,true,false,true,false,false,true,true,false,true,false,true,false,true,false,true,false,true,false,false,true},
                {true,false,true,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,true,false,true,true},
                {true,false,false,true,false,false,true,false,false,true,false,true,false,true,true,false,true,false,true,false,true,false,true,false,false,true,true,false,true,false,true,false,true,false,true,false,true,false,false,true},
                {true,true,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,true,false},
                {true,false,true,false,false,true,false,true,false,true,false,true,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,false,true,true,false,true,false,true,false,true},
                {true,true,false,true,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,true,false,true,true},
                {true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,true,false,false,true,true,false,true,true,false,false,true,false},
                {true,true,false,true,true,false,true,false,true,false,true,false,true,false,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,true,false,true,false,true,true},
                {true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,true,false,false,true,true},
                {true,true,false,true,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true},
        };

//        boolean[][] vertical = new boolean[][]{
//                {true,false,true,false,true},
//                {true,true,false,true,true},
//                {true,false,false,false,true}
//        };
//        boolean[][] vertical = {
//                {true,false,false,false,true,false,false,true,true,false,true,false,true,false,false,true,true,false,true,false,false,true,true,false,true,false,true,true,false,true,false,true,true,false,true,false,false,true,true,true},
//                {true,false,false,true,false,true,false,false,true,false,false,true,false,true,true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,true,false,true,false,true,true},
//                {true,false,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,false,true,true,false,true,false,true,false,true,false,true},
//                {true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,true,false,false,true},
//                {true,true,false,true,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,true,false,true,false,true},
//                {true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,false,true,true,false,true,true,false,false,true},
//                {true,true,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,true,true,false,false,true},
//                {true,false,true,false,true,false,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,true,false,false,true,false,true,true,false,false,true,false,true},
//                {true,true,false,true,false,true,false,false,true,false,true,false,false,true,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,true},
//                {true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,false,true,true,false,false,true,true},
//                {true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,true,true,false,true,true},
//                {true,true,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,false,true,true,false,true,false,true,false,true,false,true},
//                {true,false,true,false,false,true,false,true,false,true,false,true,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,false,true,true,false,false,true,false,true},
//                {true,true,false,true,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,false,true,true,false,true,false,false,true,false,true,true},
//                {true,false,true,false,false,true,false,true,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,true,false,false,true,true},
//                {true,true,false,true,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,true,false,false,true,false,true,true},
//                {true,false,true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,true,false,false,true,true,false,true,true,false,false,true,true},
//                {true,true,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,false,true,true,false,false,true,true,false,false,true,false,true},
//                {true,false,true,false,true,false,false,true,false,true,false,false,true,false,false,true,false,true,false,true,true,false,true,false,true,false,false,true,false,true,true,false,false,true,false,true,true,false,true,true},
//                {true,true,false,true,false,true,false,false,true,false,true,false,false,true,true,false,true,false,true,false,true,false,true,false,true,false,false,true,true,false,true,false,false,true,false,true,true,false,false,true},
//                {true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,true,false,true,true},
//                {true,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,true,false,false,true,true,false,false,true,false,true},
//                {true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,true,true,false,true,true},
//                {true,true,false,true,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,true,false,true,true},
//                {true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,true,false,false,true,true,false,true,true,false,false,true,true},
//                {true,true,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,true,false,true,true,false,false,true,true},
//                {true,false,true,false,false,true,false,true,false,true,false,true,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,true,false,false,true,true},
//                {true,true,false,true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,true,false,false,true,true},
//                {true,false,true,false,false,true,false,true,false,true,false,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,true,true,false,true,true},
//                {true,true,false,true,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,true}
//        };
        boolean[][] vertical = {
                {false,false,false,true,false,false,true,true,false,true,false,true,false,false,true,true,false,true,false,false,true,true,false,true,false,true,true,false,true,false,true,true,false,true,false,false,true,true},
                {false,false,true,false,true,false,false,true,false,false,true,false,true,true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,true,false,true,false,true},
                {false,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,false,true,true,false,true,false,true,false,true,false},
                {false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,true,false,false},
                {true,false,true,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,true,false,true,false},
                {false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,false,true,true,false,true,true,false,false},
                {true,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,true,true,false,false},
                {false,true,false,true,false,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,true,false,false,true,false,true,true,false,false,true,false},
                {true,false,true,false,true,false,false,true,false,true,false,false,true,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true},
                {false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,false,true,true,false,false,true},
                {false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,true,true,false,true},
                {true,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,false,true,true,false,true,false,true,false,true,false},
                {false,true,false,false,true,false,true,false,true,false,true,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,false,true,true,false,false,true,false},
                {true,false,true,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,false,true,true,false,true,false,false,true,false,true},
                {false,true,false,false,true,false,true,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,true,false,false,true},
                {true,false,true,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,true,false,false,true,false,true},
                {false,true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,true,false,false,true,true,false,true,true,false,false,true},
                {true,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,false,true,true,false,false,true,true,false,false,true,false},
                {false,true,false,true,false,false,true,false,true,false,false,true,false,false,true,false,true,false,true,true,false,true,false,true,false,false,true,false,true,true,false,false,true,false,true,true,false,true},
                {true,false,true,false,true,false,false,true,false,true,false,false,true,true,false,true,false,true,false,true,false,true,false,true,false,false,true,true,false,true,false,false,true,false,true,true,false,false},
                {false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,true,false,true},
                {true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,true,false,false,true,true,false,false,true,false},
                {false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,true,true,false,true},
                {true,false,true,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,true,false,true},
                {false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,true,false,false,true,true,false,true,true,false,false,true},
                {true,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,true,false,true,true,false,false,true},
                {false,true,false,false,true,false,true,false,true,false,true,true,false,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true,true,false,false,true},
                {true,false,true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,false,true,false,true,false,false,true,true,false,false,true},
                {false,true,false,false,true,false,true,false,true,false,false,true,false,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,true,false,true,true,false,true},
                {true,false,true,true,false,true,false,true,false,false,true,false,true,false,true,false,true,false,false,true,false,true,false,false,true,false,true,false,true,false,true,false,true,false,false,true,false,true}
        };


        LabyrintheParfait lab= new LabyrintheParfait(vertical,horizontal);
        //LabyrintheParfait lab= new SimpleMazeFactory().makeMaze(70,90,Difficulty.MEDIUM,new KruskalAlgorithm());
        lab.addObserver(this);
        controller=new PerfectMazeController((LabyrintheParfait) lab);
        this.fogMaze=new FogMazeCanva(lab,5);
        this.map= makePopUp(lab);

        VBox mazeContainer = new VBox();
        mazeContainer.setAlignment(Pos.CENTER);
        mazeContainer.setSpacing(10);
        mazeContainer.setPrefSize(1000, 500);

        HBox buttonsContainer = new HBox();
        buttonsContainer.setAlignment(Pos.CENTER);
        buttonsContainer.setSpacing(10);
        buttonsContainer.setPrefSize(1000, 200);

        Button mapButton = new Button("Map");
        mapButton.setOnAction(e->{map.show(StageManager.getInstance().getPrimaryStage());});


//        mazeContainer.widthProperty().addListener((obs, oldV, newV) -> {
//            controller.getCanvas().resize(newV.doubleValue(), controller.getCanvas().getCanva().getHeight());
//        });
//        mazeContainer.heightProperty().addListener((obs, oldV, newV) -> {
//            controller.getCanvas().resize(controller.getCanvas().getCanva().getWidth(), newV.doubleValue());
//        });


        mazeContainer.getChildren().add(controller.getCanvas().getCanva());

        buttonsContainer.getChildren().addAll(controller.makeMoveButtons(),mapButton, controller.getStepCounter(),controller.makeQuitButton());

        scene = new Scene(new VBox(mazeContainer,buttonsContainer), 1200, 800);
        scene.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case UP:
                case Z:
                    controller.movedUp();
                    break;
                case DOWN:
                case S:
                    controller.movedDown();
                    break;
                case LEFT:
                case Q:
                    controller.movedLeft();
                    break;
                case RIGHT:
                case D:
                    controller.movedRight();
                    break;
                case M:
                case TAB:
                    map.show(StageManager.getInstance().getPrimaryStage());
                    break;
                default:
                    break;
            }
        });
        this.scene.getRoot().requestFocus();
    }

    @Override
    public Scene getScene() {
        return scene;
    }

    @Override
    public void updateWin(LabyrintheGenerique modele) {
        this.controller.getCanvas().getCanva().setOnKeyPressed(null);
        this.scene.getRoot().getChildrenUnmodifiable().add(this.generateVictoryScene(modele));
    }

    @Override
    public void updateMove(int x, int y, LabyrintheGenerique modele) {
        controller.updateStepCount();
        controller.getCanvas().render();
        fogMaze.render();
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
        HBox backButton = controller.makeQuitButton();
        victoryLayer.getChildren().addAll(victoryLabel,stepsDescr,backButton);
        FadeTransition fadeIn = new FadeTransition(Duration.seconds(0.5), victoryLayer);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        fadeIn.play();
        return victoryLayer;
    }

    public Popup makePopUp(LabyrintheParfait lab){
        Popup res = new Popup();

        CheckBox checkBox = new CheckBox("Cochez pour garder la fenêtre");
        checkBox.fire();

        VBox container = new VBox(10,fogMaze.getCanva(),checkBox);
        container.setStyle("-fx-background-color: white; -fx-padding: 10; -fx-border-color: black;");
        res.getContent().add(container);

        final double[] offsetX = new double[1];
        final double[] offsetY = new double[1];

        container.setOnMousePressed(e -> {
            offsetX[0] = e.getSceneX();
            offsetY[0] = e.getSceneY();
        });

        container.setOnMouseDragged(e -> {
            res.setX(e.getScreenX() - offsetX[0]);
            res.setY(e.getScreenY() - offsetY[0]);
        });
        container.setOnMouseEntered(e -> container.setCursor(Cursor.MOVE));
        container.setOnMouseExited(e -> container.setCursor(Cursor.DEFAULT));
        checkBox.selectedProperty().addListener((obs,oldVal,newVal)->res.setAutoHide(!newVal));

        return res;

    }
}
