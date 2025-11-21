package controleur.menu;

import game.StageManager;
import vue.vues_menu.VueMenuPrincipal;

public class OptionController {

    String imparfaitChoice;
    String parfaitChoice;

    public void activateQuitButton(){
        StageManager.getInstance().changeScene(new VueMenuPrincipal().getScene());
    }

    public String getImparfaitChoice(String choice){
        switch (choice){
            case "Parcours Largeur":
                return "Parcours Largeur";
            case "Parcours Profondeur":
                return "Parcours Profondeur";
            default:
                return "Parcours Largeur";
        }
    }
    public String getParfaitChoice(String choice){
        switch (choice){
            case "Algo 1":
                return "Algo 1";
            case "Algo 2":
                return "Algo 2";
            default:
                return "Algo 1";
        }
    }

    public String getImparfaitChoice() {
        return imparfaitChoice;
    }

    public String getParfaitChoice() {
        return parfaitChoice;
    }

    public void setImparfaitChoice(String imparfaitChoice) {
        this.imparfaitChoice = imparfaitChoice;
    }

    public void setParfaitChoice(String parfaitChoice) {
        this.parfaitChoice = parfaitChoice;
    }

}
