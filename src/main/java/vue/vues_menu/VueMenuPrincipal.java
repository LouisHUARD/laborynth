package vue.vues_menu;

import controleur.menu.MenuController;
import game.GameManager;
import game.StageManager;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.layout.*;


import modele.generationLabyrinthe.Generators.MazeGenerator;
import modele.generationLabyrinthe.Generators.PerfectGenerators.KruskalAlgorithm;
import modele.generationLabyrinthe.MazeFactory;
import modele.generationLabyrinthe.SimpleMazeFactory;
import modele.gestionJoueur.ScreenSize;
import modele.gestionPartie.Difficulty;
import vue.IVue;
import vue.TypeVue;
import vue.maze.maze_canva.VuePartieBrouillard;
import vue.maze.maze_canva.VuePartieLabyrintheParfait;
import vue.maze.maze_canva.VueTotaleLabyrintheParfait;
import vue.style.StyleEffects;


public class VueMenuPrincipal implements IVue {
    private Scene scene;
    private MenuController controller;

    public VueMenuPrincipal() {
        VBox conteneur = creerVueMenuPrincipal();

        ScreenSize dim =(GameManager.getInstance().getJoueurActif()!=null) ? GameManager.getInstance().getJoueurActif().getParametres().getScreenDim() : ScreenSize.QUARTER_SCREEN;
        this.scene = new Scene(conteneur, dim.getWindowWidth(), dim.getWindowHeight());

        this.controller= new MenuController();
        StyleEffects.applyCSS(this,scene,"/style.css");
    }

    public VBox creerVueMenuPrincipal() {
        VBox container = new VBox(10);
        Label titre = new Label("Labo-Rynth");
        titre.getStyleClass().add("titre");

//        Image img = new Image(Objects.requireNonNull(getClass().getResource("/Star.jpg")).toExternalForm());
//        ImageView imgv = new ImageView(img);

        Button btnLibre = new Button("Lancer Partie : Libre");
        btnLibre.setOnAction(e -> {
            controller.changeScene(TypeVue.MENU_LIBRE);
        });

        Button btnProgression = new Button("Lancer Partie : Progression");
        btnProgression.setOnAction(e -> {
            StageManager.getInstance().changeScene(new VueSelectionEtape(GameManager.getInstance().getJoueurActif()).getScene());
        });

        Label labelProfil = new Label();


        if(GameManager.getInstance().getJoueurActif()==null){
            btnProgression.setDisable(true);
            labelProfil.setText("Aucun profil chargé");
        }else {
            labelProfil.setText("Profil chargé : "+GameManager.getInstance().getJoueurActif().getName());
        }


        labelProfil.setGraphic(btnProgression);
        labelProfil.setContentDisplay(ContentDisplay.TOP);

        Button btnCharge = new Button("Charger Profil");
        btnCharge.setOnAction(e -> {
            controller.changeScene(TypeVue.CHARGER_PROFIL);
        });
        Button btnCreer = new Button("Créer Profil");
        btnCreer.setOnAction(e -> {
            controller.changeScene(TypeVue.CREER_JOUEUR);
        });
        Button btnTest = new Button("Test Graphique Labyrinthe Parfait");
        btnTest.setOnAction(e -> {
           StageManager.getInstance().changeScene(new VueTotaleLabyrintheParfait().getScene());
        });

        Button btnMazeMaker = new Button("Maze Maker");
        btnMazeMaker.setOnAction(e -> {
            StageManager.getInstance().changeScene(new VueMenuMazeMaker().getScene());
        });

        Button btnOptions = new Button("Options");
        btnOptions.setOnAction(e -> {
            controller.changeScene(TypeVue.OPTIONS);
        });

        container.setAlignment(Pos.CENTER);
        container.getChildren().addAll(titre,btnLibre,btnProgression,labelProfil,btnCharge,btnCreer,btnMazeMaker,btnOptions);

//        StyleEffects.rendreBoutonNerveux(btnLibre);
//        StyleEffects.rendreBoutonNerveux(btnProgression);
//        StyleEffects.rendreBoutonNerveux(btnCharge);
//        StyleEffects.rendreBoutonNerveux(btnCreer);

        HBox quitButtonBox=new HBox();
        quitButtonBox.setAlignment(Pos.CENTER);
        Button quitButton=new Button("Quitter");
        quitButton.setOnAction(e->{
            controller.closeApp();
        });
        quitButtonBox.getChildren().add(quitButton);
        container.getChildren().add(quitButtonBox);

        return container;
    }

    public Scene getScene() {
        return scene;
    }

}