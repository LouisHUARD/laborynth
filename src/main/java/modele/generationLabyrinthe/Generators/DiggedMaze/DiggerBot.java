//package modele.generationLabyrinthe.Generators.DiggedMaze;
//
//import modele.generationLabyrinthe.LabyrintheRectangle;
//import modele.gestionPartie.Case;
//import modele.gestionPartie.Direction;
//import modele.gestionPartie.Labyrinthe;
//import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;
//import modele.gestionPartie.exceptions.MoveException;
//
//import java.util.Random;
//
//public class DiggerBot {
//    private final double turnRight;
//    private final double turnLeft;
//    private Direction direction;
//    private int timeToLive;
//    private Case localisation;
//
//    public DiggerBot(double turnRight, double turnLeft, Direction direction, int timeToLive) {
//        if(turnRight+turnLeft>1 || turnLeft+turnRight<0){
//            throw new IllegalArgumentException();
//        }
//        this.turnRight = turnRight;
//        this.turnLeft = turnLeft;
//        this.direction = direction;
//        this.timeToLive=timeToLive;
//    }
//    public void turn(){
//        Random rand = new Random();
//        double randomNumber = rand.nextDouble();
//        if(randomNumber<turnRight){
//            this.direction = Direction.values()[(this.direction.ordinal()+1)%4];
//        }else if(randomNumber<turnLeft+turnRight){
//            this.direction = Direction.values()[(this.direction.ordinal()-1)%4];
//        }
//    }
//
//    public boolean isInBounds(int x, int y, LabyrintheGenerique lab){
//        return x>=0 && y>=0 && x<lab.getHeight() && y<lab.getWidth();
//    }
//    public boolean canDigMore(){ return this.timeToLive>0;}
//    public void dig(LabyrintheGenerique lab) throws MoveException{
//        if(canDigMore()){
//            int x = localisation.getX();
//            int y = localisation.getY();
//            switch(this.direction){
//                case UP:
//                    if(isInBounds(x, y+1,lab)){
//                    localisation.setCoords(x,y+1);
//                }
//
//                break;
//                case RIGHT:
//                    if(isInBounds(x+1,y,lab)){
//                        localisation.setCoords(x+1,y);
//                    }
//
//                    break;
//                case DOWN:
//                    if(isInBounds(x,y-1,lab)){
//                        localisation.setCoords(x,y-1);
//                    }
//
//                    break;
//                case LEFT:
//                    if(isInBounds(x-1,y,lab)){
//                        localisation.setCoords(x-1,y);
//                    }
//
//                    break;
//
//            }
//            turn();
//            timeToLive--;
//        }else{
//            throw new MoveException();
//        }
//
//    }
//    public int[] getLoc(){
//        return new int[]{localisation.getX(),localisation.getY()};
//    }
//}
