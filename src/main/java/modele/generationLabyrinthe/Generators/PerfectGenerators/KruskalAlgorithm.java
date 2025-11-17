package modele.generationLabyrinthe.Generators.PerfectGenerators;

import modele.generationLabyrinthe.Generators.MazeGenerator;
import modele.gestionPartie.Case;
import modele.gestionPartie.Difficulty;
import modele.gestionPartie.Labyrinthes.LabyrintheGenerique;
import modele.gestionPartie.Labyrinthes.LabyrintheParfait;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class KruskalAlgorithm implements MazeGenerator {

    @Override
    public LabyrintheGenerique generateMaze(int height, int width, Difficulty d) {
        return this.pathFusingAlgorithm(height,width,d);
    }

    private LabyrintheParfait pathFusingAlgorithm(int height,int width,Difficulty d){
        LabyrintheParfait maze=new LabyrintheParfait(height,width,d);
        maze.fillMaze();

        DisjointSetDataStructure disjointSet=new DisjointSetDataStructure(maze.getHeight()*maze.getWidth());

        int wallsOpened=0;

        List<PerfectWall> allWalls=this.getWalls(height,width);

        System.out.println("Nombre de murs : "+allWalls.size());

        Collections.shuffle(allWalls);

        int index=0;

        while(wallsOpened<height*width-1){
//            PerfectWall examinedWall=allWalls.remove(0);// Pas efficace (0(n)
            PerfectWall examinedWall=allWalls.get(index);
            index++;
            Case case1=examinedWall.CASE1;
            Case case2=examinedWall.CASE2;

            int firstIndex=case1.getLigne()*width+case1.getColonne();
            int secondIndex=case2.getLigne()*width+case2.getColonne();
            System.out.println("Case 1 : "+case1+", Index : "+firstIndex);
            System.out.println("Case 2 : "+case2+" , Index : "+secondIndex);

            if(disjointSet.findParent(firstIndex)!=disjointSet.findParent(secondIndex)){
                maze.enleverMur(case1.getLigne(),case1.getColonne(),case2.getLigne(),case2.getColonne());
                disjointSet.union(firstIndex,secondIndex);
                wallsOpened++;
            }
        }

        return maze;
    }

    private List<PerfectWall> getWalls(int height,int width){
        List<PerfectWall> walls=new ArrayList<>();
        for(int ligne=0;ligne<height;ligne++){
            for(int colonne=0;colonne<width;colonne++){
                if(ligne<height-1){
                    PerfectWall horizontalWall=new PerfectWall(ligne,colonne,ligne+1,colonne);
                    walls.add(horizontalWall);
                }
                if(colonne<width-1){
                    PerfectWall verticalWall=new PerfectWall(ligne,colonne,ligne,colonne+1);
                    walls.add(verticalWall);
                }
            }
        }
        return walls;
    }


    /**
     * Le but de cette classe interne est de simplifier la gestion des indices des chemins.
     * Pour cela, on va utiliser un tableau d'indice, dont chaque case correspond à un indice chemin.
     * Ils commencent tous à -1. Leur valeur est changé lorsqu'on unit deux groupes.
     * Une valeur négative représente la taille du groupe. Une valeur positive est un pointeur vers la case "parente"
     * Cette structure utilisera la compression des chemins pour améliorer son efficacité. Cela signifie que les cases pointeront vers le parent racine.
     * <a href="https://www.youtube.com/watch?v=PGZ64ob440I">Reference pour la structure</a>
     * L'indice du tableau est équivalent, pour une case, à ligne*width+colonne
     */
    private static class DisjointSetDataStructure{

        private int[] pathNumbers;

        public DisjointSetDataStructure(int size){
            this.pathNumbers = new int[size];
            Arrays.fill(this.pathNumbers, -1);
        }

        /**
         * Retrouve le parent
         * @param indexEvaluated Index de la case qu'on veut évaluer
         * @return
         */
        public int findParent(int indexEvaluated){

            List<Integer> sameGroup=new ArrayList<>(); //Pour la compression des chemins : ajouts frequents

            int parentIndex=indexEvaluated;
            while(pathNumbers[parentIndex] >= 0){
                sameGroup.add(parentIndex);
                parentIndex=pathNumbers[parentIndex];
            }

            for(int chemin : sameGroup){//Compression des chemins
                this.pathNumbers[chemin]=parentIndex;
            }

            return parentIndex;
        }

        public void union(int groupIndex1, int groupIndex2){

            int parent1=findParent(groupIndex1);
            int parent2=findParent(groupIndex2);

            if(parent1==parent2){return;}//Dans le meme groupe

            int group1size=this.pathNumbers[parent1]*(-1);
            int group2size=this.pathNumbers[parent2]*(-1);

            if(group1size>=group2size){
                this.pathNumbers[parent2]=parent1;
                this.pathNumbers[parent1]-=group2size;
//                if(this.pathNumbers[parent1]<this.pathNumbers[biggestGroupIdx]){
//                    biggestGroupIdx=parent1;
//                }
            }else {
                this.pathNumbers[parent1]=parent2;
                this.pathNumbers[parent2]-=group1size;
//                if(this.pathNumbers[parent2]<this.pathNumbers[biggestGroupIdx]){
//                    biggestGroupIdx=parent2;
//                }
            }
        }

//        public boolean allGroupsAreConnected(){
//          On peut utiliser un nombre de groupes à décrémenter
//          Ou reparcourir en cherchant que find donne toujours la même valeur
//        }

        public String toString(){
            StringBuilder sb1 = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            for(int i=0;i<this.pathNumbers.length;i++){

                sb1.append("["+this.pathNumbers[i]+"]");
                sb2.append("Case "+i +" ");
            }
            sb2.append("\n");
            sb2.append(sb1.toString());
            return sb2.toString();
        }
    }


    private static class PerfectWall{
        private final Case CASE1;
        private final Case CASE2;

        public PerfectWall(Case case1,Case case2){
            this.CASE1 =case1;
            this.CASE2 =case2;
        }

        public PerfectWall(int ligne1,int colonne1,int ligne2,int colonne2){
            this(new Case(ligne1,colonne1),new Case(ligne2,colonne2));
        }

    }

//    public static void main(String[] args) {
//        System.out.println("Début");
//        KruskalAlgorithm kruskalAlgorithm=new KruskalAlgorithm();
//        LabyrintheParfait maze=kruskalAlgorithm.pathFusingAlgorithm(10,15,Difficulty.EASY);
//        System.out.println("maze:"+maze.toString());
//    }

}