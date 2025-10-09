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

}
