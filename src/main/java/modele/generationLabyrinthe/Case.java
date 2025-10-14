package modele.generationLabyrinthe;

import java.util.Objects;

public class Case {
    private int x;
    private int y;
    private CaseType type;

    public Case(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Case(int[] coords){
        this.x = coords[0];
        this.y = coords[1];
    }

    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public void setX(int x) {
        this.x = x;
    }
    public void setY(int y) {
        this.y = y;
    }

    public void setType(CaseType type) {
        this.type = type;
    }

    public int[] getCoords(){
        return new int[] {x,y};
    }

    @Override
    public String toString() {
        return this.type.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Case aCase = (Case) o;
        return x == aCase.x && y == aCase.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}
