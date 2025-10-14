package modele.generationLabyrinthe;

public class TooFewCellsLeftException extends Exception{
    public TooFewCellsLeftException(){
        super();
    }
    public TooFewCellsLeftException(String message){
        super(message);
    }
}
