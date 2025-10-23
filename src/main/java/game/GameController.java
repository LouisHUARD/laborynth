package game;

import javafx.stage.Stage;

public class GameController {
    private StageManager stageManager;
    private GameManager gameManager;



    public GameController(StageManager stageManager,GameManager gameManager){
        this.stageManager=stageManager;
        this.gameManager=gameManager;
    }
    public GameController(Stage primaryStage){
        this(StageManager.getInstance(primaryStage),GameManager.getInstance());
    }

    public GameManager game(){
        return gameManager;
    }
    public StageManager view(){
        return stageManager;
    }

}
