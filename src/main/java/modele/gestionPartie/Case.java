package modele.gestionPartie;

import java.util.Objects;

public class Case {
    private int x,y;
//    private static int ordreCount=1;
//    private int ordre;
    public Case(int x, int y){
        this.x=x;
        this.y=y;
//        ordre=Case.ordreCount;
//        Case.ordreCount++;
    }
    public Case(int[] coord){
        this.x=coord[0];
        this.y=coord[1];
    }

    public int getX(){return x;}
    public int getY(){return y;}


    public int[] getCoords(){return new int[]{this.x,this.y};}

    public void setCoords(int newX, int newY){this.x=newX;this.y=newY;}
    public boolean coordsMatch(int x, int y){return x==this.x&&y==this.y;}

    @Override
    public boolean equals(Object o){
        if(o==null){return false;}
        if(this==o){return true;}
        if(!this.getClass().equals(o.getClass())){return false;}
        Case other=(Case)o;

        return other.getX()==this.x && other.getY()==y;
    }

//    @Override
//    public int hashCode() {
//        return Objects.hash(ordre);
//    }

}
