package vue.maze.maze_canva;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import modele.gestionPartie.Case;
import modele.gestionPartie.Labyrinthes.LabyrintheParfait;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class FogMazeCanva extends ClassicPerfectMazeCanva {
    private Set<Case> revealedCases;
    private int range;
    private Canvas fogCanvas;//canva masque
    public FogMazeCanva(LabyrintheParfait lab,int range){

        super(lab);
        revealedCases= new HashSet<>();
        this.range=range;
        setViewToScale(range,range);
        this.fogCanvas=new Canvas(uiCanvas.getWidth(),uiCanvas.getHeight());
        GraphicsContext fogGC=fogCanvas.getGraphicsContext2D();
        fogGC.setFill(Color.DARKGRAY);
        fogGC.fillRect(wallWidth/2,wallWidth/2,(wallWidth+caseDim)*lab.getWidth(),(wallWidth+caseDim)*lab.getHeight());
        render();
    }

    private ArrayList<Case> addNewRevealedCases(){
        ArrayList<Case> list = new ArrayList<>();
        Case player=lab.getPlayer();

        int playerX= player.getColonne();
        int playerY=player.getLigne();

        int startX=((playerX-range)>=0)?playerX-range:0;
        int startY=((playerY-range)>=0)?playerY-range:0;

        int endX = (playerX+range>=lab.getWidth())?playerX+range:lab.getWidth()-1;
        int endY = (playerY+range>=lab.getHeight())?playerY+range:lab.getHeight()-1;

        for(int x=startX;x<=endX;x++){
            for(int y=startY;y<=endY;y++){
                if(!this.revealedCases.add(new Case(x,y)))list.add(new Case(x,y));
            }
        }
        return list;
    }
    private void revealCases(){
        ArrayList<Case> newCases=addNewRevealedCases();
        int cX,cY;
        GraphicsContext fogGC=fogCanvas.getGraphicsContext2D();

        for(Case c : newCases){
            cX=c.getColonne();cY=c.getLigne();
            fogGC.clearRect((wallWidth+caseDim)*cX+wallWidth/2,(wallWidth+caseDim)*cY+wallWidth/2,caseDim+wallWidth,caseDim+wallWidth);
        }
    }
    @Override
    public void render(){
        super.render();
        revealCases();

        GraphicsContext gc = getCanva().getGraphicsContext2D();

        gc.save();
        gc.drawImage(fogCanvas.snapshot(null,null), 0, 0);
        gc.restore();
    }
}
