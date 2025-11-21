package modele.gestionJoueur;

public enum ScreenSize {
    FULL_SCREEN(1920.0,1080.0,1700.0,960.0,60.0,7.5),
    HALF_SCREEN(960.0,1080.0,840.0,960.0,60.0,7.5),
    QUARTER_SCREEN(960.0,540.0,840.0,420.0,40.0,5.0),
    REDUCED(1344.0,756.0,1124.0,636.0,50.0,6.25);

    private double window_width,window_height,game_width,game_height,defaultWallWidth,defaultCaseDim;
    private ScreenSize(double widthW,double heightW,double widthG,double heightG,double wallWidth,double caseDim){
        this.window_width=widthW;
        this.window_height=heightW;
        this.game_width=widthG;
        this.game_height=heightG;
        this.defaultCaseDim=caseDim;
        this.defaultWallWidth=wallWidth;
    }

    public double getWindowWidth(){ return window_width;}
    public double getWindowHeight(){return window_height;}
    public double getGameWidth(){return game_width;}
    public double getGameHeight(){return game_height;}

    public double getCaseDim() {
        return defaultCaseDim;
    }
    public double getWallWidth(){
        return defaultWallWidth;
    }
}
