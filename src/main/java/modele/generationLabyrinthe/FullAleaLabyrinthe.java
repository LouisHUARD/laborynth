//package modele.generationLabyrinthe;
//
//import modele.generationLabyrinthe.validation.ValidationLabyrinthe;
//import modele.gestionPartie.Case;
//
//import java.util.Random;
//
//
//public class FullAleaLabyrinthe extends GenLabyrinthe{
//    public FullAleaLabyrinthe(int lengthX, int lengthY, Case depart, Case arrivee, double p){
//        this.lengthX=lengthX;
//        this.lengthY=lengthY;
//
//        initialize();
//        int vp;
//        do{
//            this.resultGen= generateMaze(lengthX,lengthY,depart,arrivee,p);
//            vp= ValidationLabyrinthe.ValidationPropagation(this);
//            System.out.println("Génération échouée");
//        }while(vp==0);
//        setBestSteps(vp);
//    }
//
//    /**
//     *
//     * @param lengthX
//     * @param lengthY
//     * @param depart
//     * @param arrivee
//     * @param p
//     * @return
//     */
//    @Override
//    public boolean[][] generateMaze(int lengthX,int lengthY, Case depart, Case arrivee, double p) {
//        Random rd = new Random();
//
//        boolean[][] gen =  new boolean[lengthX+2][lengthY+2];
//        Case c;
//        for(int x=0;x< resultGen.length;x++){
//            for(int y=0;y<resultGen[0].length;y++){
//                c = new Case(x,y);
//                if(depart.equals(c)||arrivee.equals(c)){gen[x][y]=false;}
//                else gen[x][y]= rd.nextFloat() < p;
//            }
//        }
//
//        return gen;
//    }
//
//    @Override
//    public void initialize(){
//            this.resultGen= new boolean[lengthX][lengthY];
//            for(boolean[] lig: resultGen){
//                for(boolean col : lig){col=false;}
//            }
//    }
//
//
//}
