//package modele.generationLabyrinthe.validation;
//
//import modele.generationLabyrinthe.GenLabyrinthe;
//import modele.gestionPartie.Case;
//
//import java.util.*;
//
//public class ValidationLabyrinthe {
//
//    public static int ValidationPropagation(GenLabyrinthe gl){
//        boolean[][] trace =  new boolean[gl.getLengthX()][gl.getLengthY()];
//        boolean[][] tmp =  new boolean[gl.getLengthX()][gl.getLengthY()];
//        for(boolean[] row : trace){
//            for(boolean col : row){
//                col=false;
//            }
//        }
//        trace[gl.getDepart().getX()][gl.getDepart().getY()] = true;
//
//        while(!trace[gl.getDepart().getX()][gl.getDepart().getY()] && !Arrays.deepEquals(trace,tmp)){
//            tmp=trace;
//            for(int x=0;x<tmp.length;x++){
//                for(int y=0; y<tmp[0].length){
//            }
//        }
//        /*Set<Case> chemin= new HashSet<>();
//        chemin.add(gl.getDepart());
//        List<Case> voisins= new ArrayList<>();
//        int bestSteps=0;
//        int lengthControl=-1;
//        while(lengthControl!=0 && !chemin.contains(gl.getArrivee())){
//            lengthControl=0;
//
//            for(Case c : chemin){
//                voisins= ValidationLabyrinthe.getVoisins(gl,c);
//                for(Case v : voisins) {
//                    if (chemin.add(c)) {
//                        lengthControl++;
//                    }
//                }
//            }
//            bestSteps++;
//        }
//
//        if(chemin.contains(gl.getArrivee())){
//            return bestSteps;
//        }*/
//        return 0;
//
//        }}
//
//    public static ArrayList<Case> getVoisins(GenLabyrinthe gl,Case c){
//        ArrayList<Case> voisins= new ArrayList<>();
//        int x= c.getX();int y= c.getY();
//        int[] contour = new int[]{-1,0,1};
//        for(int i : contour) {
//            for (int j : contour) {
//                if ((i == 0 && j != 0) || (i != 0 && j == 0)) {
//                    if (!gl.getResult()[i][j]) {
//                        voisins.add(new Case(i, j));
//                    }
//                }
//            }
//        }
//        return voisins;
//    }
//
//}
