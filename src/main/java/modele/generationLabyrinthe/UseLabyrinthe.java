//package modele.generationLabyrinthe;
//
//import modele.gestionPartie.Direction;
//import modele.gestionPartie.Case;
//import modele.gestionPartie.Labyrinthe;
//
//import java.util.Scanner;
//
//public class UseLabyrinthe {
//    public static void main(String[] args){
//        Labyrinthe lab = new Labyrinthe(30,30, new Case(5,5), new Case(15,15),1, Difficulty.EASY);
//        Scanner sc = new Scanner(System.in);
//
//        String rep;
//        int step = 0;
//        while(!lab.mazeOver()){
//            System.out.println(lab.toStringTerminal());
//            System.out.println("Choisissez direction Z(UP) Q(LEFT) S(DOWN) D(RIGHT)");
//            rep = sc.next();
//            switch(rep.toLowerCase()){
//                case "z" :
//                    lab.movePlayer(Direction.UP);
//                    step++;
//                    break;
//                case "q" :
//                    lab.movePlayer(Direction.LEFT);
//                    step++;
//                    break;
//                case "s" :
//                    lab.movePlayer(Direction.DOWN);
//                    step++;
//                    break;
//                case "d" :
//                    lab.movePlayer(Direction.RIGHT);
//                    step++;
//                    break;
//            }
//        }
//        sc.close();
//        System.out.println(step+" pas pour arriver");
//    }
//}