//package modele.generationLabyrinthe.DiggedMaze;
//
//import modele.generationLabyrinthe.LabyrintheRectangle;
//import modele.generationLabyrinthe.MazeGenerator;
//import modele.gestionPartie.Case;
//import modele.gestionPartie.Difficulty;
//import modele.gestionPartie.Direction;
//import modele.gestionPartie.exceptions.MoveException;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Random;
//
//public class DiggedMazeGenerator implements MazeGenerator {
//    private Case arrivee;
//    private boolean[][] maze;
//    private final int rows, cols;
//    private DiggerBot mainDiggerBot;
//
//    public DiggedMazeGenerator(int rows, int cols, Case depart, Difficulty difficulty) {
//        this.rows = rows;
//        this.cols = cols;
//        this.maze = new boolean[rows][cols];
//        double turnRight,turnLeft;
//        int ttl;
//        switch(difficulty){
//            case MEDIUM:
//                turnRight = 0.25;
//                turnLeft = 0.25;
//                ttl = rows+cols/2;
//                break;
//            case HARD:
//                turnRight = 0.5;
//                turnLeft = 0.2;
//                ttl = rows+cols;
//                break;
//            default:
//                turnRight = 0.1;
//                turnLeft = 0.1;
//                ttl = rows;
//                break;
//        }
//        this.mainDiggerBot = new DiggerBot(turnRight,turnLeft,Direction.RIGHT,ttl);
//
//    }
//
//    @Override
//    public void fillMazeStructure(LabyrintheRectangle labyrinthe) {
//        List<Case> mainPath= new ArrayList<>();
//        for(boolean[] row: maze){
//            for(boolean column: row){
//                column=true;
//            }
//        }
//        while(mainDiggerBot.canDigMore()){
//            try{mainDiggerBot.dig(labyrinthe);}catch(MoveException e){e.printStackTrace();}
//            maze[mainDiggerBot.getLoc()[0]][mainDiggerBot.getLoc()[1]]=false;
//            mainPath.add(new Case(mainDiggerBot.getLoc()[0],mainDiggerBot.getLoc()[1]));
//        }
//
//        int branches=mainPath.size()/2;
//        Random rand;
//        Case startBranch;
//        Direction initialBranchDir;
//        for(int i = 0; i<branches;i++){
//            rand = new Random();
//            startBranch = mainPath.remove(rand.nextInt(mainPath.size()));
//            initialBranchDir=getPertinentDirection(startBranch);
//            if(initialBranchDir!=null){
//                DiggerBot branchDigger = new DiggerBot(0.2,0.2,getPertinentDirection(startBranch),5);
//                while(branchDigger.canDigMore()){
//                    try{branchDigger.dig(labyrinthe);}catch(MoveException e){e.printStackTrace();}
//                    maze[branchDigger.getLoc()[0]][branchDigger.getLoc()[1]]=false;
//                }
//            }
//
//        }
//
//    }
//    public Direction getPertinentDirection(Case startBranch){
//        Direction[] directions = Direction.values();
//        ArrayList<Direction> directionsList = new ArrayList<>();
//        for(Direction direction: directions){
//            if(maze[startBranch.getX()+1][startBranch.getY()]){
//                directionsList.add(Direction.RIGHT);
//            }
//            if(maze[startBranch.getX()-1][startBranch.getY()]){
//                directionsList.add(Direction.LEFT);
//            }
//            if(maze[startBranch.getX()][startBranch.getY()+1]){
//                directionsList.add(Direction.UP);
//            }
//            if(maze[startBranch.getX()][startBranch.getY()-1]){
//                directionsList.add(Direction.DOWN);
//            }
//        }
//        if(directionsList.size()==0){
//            return null;
//        }
//        return directionsList.get(new Random().nextInt(directionsList.size()));
//    }
//}
