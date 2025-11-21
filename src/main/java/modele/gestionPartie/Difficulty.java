package modele.gestionPartie;

public enum Difficulty {
    EASY(0.2,0.4),MEDIUM(0.3,0.6),HARD(0.5,0.8);

    private double probabilityWall;
    private double distancePercentage;
    private Difficulty(double probabilityWall,double distancePercentage){
        this.probabilityWall=probabilityWall;
        this.distancePercentage=distancePercentage;
    }

    public double getProbabilityWall() {
        return probabilityWall;
    }
    private double getDistancePercentage() {
        return distancePercentage;
    }

    public int getAMinimumDistance(int height, int width){
        return (int)(Math.max(height,width)*distancePercentage);
    }
}
