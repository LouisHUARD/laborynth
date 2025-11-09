package vue.style;

import javafx.animation.TranslateTransition;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.util.Duration;
import vue.IVue;

import java.util.Objects;

public class StyleEffects {
    public static void rendreBoutonNerveux(Button button){
        button.setOnMouseEntered(e -> {
            TranslateTransition t = new TranslateTransition(Duration.millis(40), button);
            t.setByX(5);
            t.setAutoReverse(true);
            t.setCycleCount(6);
            t.play();
        });
    }
    public static void applyCSS(IVue vue, Scene scene, String pathSheet){
        scene.getStylesheets().add(
                Objects.requireNonNull(vue.getClass().getResource(pathSheet)).toExternalForm()
        );
    }
}
