package controleur;

import javafx.scene.control.Alert;

public abstract class ParentController {
    public void popAlert(Alert.AlertType type, String title, String headerText, String contentText) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(headerText);
        alert.setContentText(contentText);
        alert.showAndWait();
    }
    public void popAlert(Alert alert) {
        alert.showAndWait();
    }
    public Alert returnAlert(Alert.AlertType type,String title,String headerText,String contentText){
        Alert res=new Alert(type);
        res.setTitle(title);
        res.setHeaderText(headerText);
        res.setContentText(contentText);
        return res;
    }

}
