//package modele.generationLabyrinthe.Generators.PerfectGenerators;
//
//import modele.generationLabyrinthe.Generators.MazeGenerator;
//import modele.gestionPartie.Case;
//import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;
//import modele.gestionPartie.LabyrintheParfait;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Random;
//import java.util.Stack;
//
//public class PrimmAlgorithm implements MazeGenerator{
//    @Override
//    public LabyrintheGenerique generateMaze(LabyrintheGenerique labyrinthe) {
//        LabyrintheGenerique maze=new LabyrintheParfait();
//        return maze;
//    }
//
//    public LabyrintheParfait primAlgorithm(int height, int width){
//
//        LabyrintheParfait maze=new LabyrintheParfait(height,width);
//
//        boolean[][] visited=new  boolean[height][width];
//
//        Stack<Case> cellStack=new Stack<>();
//
//        Random rand=new Random();
//        int ligne=rand.nextInt(height);
//        int colonne=rand.nextInt(width);
//
//        cellStack.push(new Case(ligne,colonne));
//        visited[ligne][colonne]=true;
//
//        while(!cellStack.isEmpty()){
//            Case ij=cellStack.peek();
//            List<Case> voisins=this.mursVoisins(ij.getLigne(),ij.getColonne());
//            List<Case> cellVisited=new ArrayList<>();
//            for(Case voisin:voisins){
//                if(visited[voisin.getLigne()][voisin.getColonne()]){
//                    cellVisited.add(voisin);
//                }
//            }
//            voisins.removeAll(cellVisited);
//            if(!voisins.isEmpty()){
//                Cellule kl=voisins.get(rand.nextInt(voisins.size()));
//                this.enleverMur(kl.getLigne(),kl.getColonne(), ij.getLigne(), ij.getColonne());
//                visited[kl.getLigne()][kl.getColonne()]=true;
//                cellStack.push(kl);
//            }else {
//                cellStack.pop();
//            }
//        }
//    }
//}
