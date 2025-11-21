package modele.gestionJoueur;

import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;

public class Parametres {
    private ScreenSize screenDim;
    private Paint playerColor;
    public Parametres(ScreenSize dim, Color color){
        this.screenDim=dim;
        this.playerColor=color;
    }
    public ScreenSize getScreenDim(){
        return screenDim;
    }
    public void setScreenSize(ScreenSize screenDim){
        this.screenDim=screenDim;
    }
    public Paint getPlayerColor(){
        return playerColor;
    }
    public void setPlayerColor(Paint color){
        this.playerColor=color;
    }

}
