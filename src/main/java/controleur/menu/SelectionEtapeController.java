package controleur.menu;

import controleur.ParentController;
import game.GameManager;
import game.StageManager;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import modele.gestionJoueur.Joueur;
import vue.TypeVue;
import vue.vues_menu.VueSelectionDefi;

import java.util.Collection;
import java.util.LinkedList;

public class    SelectionEtapeController extends ParentController {
    private Joueur joueur;
    public SelectionEtapeController() {
        joueur = GameManager.getInstance().getJoueurActif();
    }
    public Collection<Button> genererEtapesJoueur() {
        Collection<Button> buttons = new LinkedList<>();
        for ( int i = 0; i < joueur.dispoEtape(); i++){
            Button btnEtape = new Button("Etape " + (i+1));

            int etape=i; //nécessaire car lambda
            btnEtape.setOnAction(e -> {
                selectEtape(etape);
            });

            buttons.add(btnEtape);
        }
        Button futureEtape=new Button("Etape "+(joueur.dispoEtape()+1));
        futureEtape.setDisable(true);
        buttons.add(futureEtape);
        return buttons;
    }
    public ScrollPane genererScroll(HBox buttons) {
        ScrollPane scroll = new ScrollPane();
        scroll.setContent(buttons);
        buttons.setSpacing(10);
        buttons.setAlignment(Pos.CENTER);
        return scroll;
    }
    public HBox genererBoutonQuitter(){
        return genererBoutonQuitter(TypeVue.MENU_PRINCIPAL);
    }
    public void selectEtape(int etape){
        GameManager.getInstance().setEtape(etape);
        StageManager.getInstance().changeScene(new VueSelectionDefi().getScene());
    }

}
