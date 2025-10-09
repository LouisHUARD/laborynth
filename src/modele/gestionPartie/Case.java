package modele.gestionPartie;
public class Case {
    private int x,y;

    public Case(int x, int y){
        this.x=x;
        this.y=y;
    }
    public int getX(){return x;}
    public int getY(){return y;}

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


}
