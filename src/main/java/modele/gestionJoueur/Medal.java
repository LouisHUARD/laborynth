package modele.gestionJoueur;

public enum Medal{
    GOLD(3),SILVER(2),BRONZE(1);

    private final int LEVEL;
    private Medal(int level){
        this.LEVEL = level;
    }

    public int getLEVEL() {
        return LEVEL;
    }
}
