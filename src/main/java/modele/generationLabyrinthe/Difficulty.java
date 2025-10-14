package modele.generationLabyrinthe;

public enum Difficulty {
    EASY(0.2),MEDIUM(0.3),HARD(0.5);

    private double probabilityWall;
    private Difficulty(double p){this.probabilityWall=p;}

     public double getProbabilityWall(){return probabilityWall;}
}
