package modele.generationLabyrinthe;

public enum CaseType {

    ENTRANCE('O'),
    EXIT('X'),
    WALL('⯀'),
    PATH('□');

    private char symbol;

    private CaseType(char symbol) {
        this.symbol = symbol;
    }

    @Override
    public String toString() {
        return this.symbol + "";
    }
}
