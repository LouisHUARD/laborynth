package vue.style;

import javafx.animation.TranslateTransition;
import javafx.scene.control.Button;
import javafx.util.Duration;

public class StyleEffects {
    public static void rendreBoutonNerveux(Button button){
        button.setOnMouseEntered(e -> {
            TranslateTransition t = new TranslateTransition(Duration.millis(40), bouton);
            t.setByX(5);
            t.setAutoReverse(true);
            t.setCycleCount(6);
            t.play();
        });
    }
}
