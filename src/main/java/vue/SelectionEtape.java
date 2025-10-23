package vue;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import java.util.Objects;

public class SelectionEtape {
         private Scene scene;
        // private StageManager stageManager;

        public SelectionEtape() {
            HBox conteneur = creerVueSelectionEtape();
            this.scene = new Scene(conteneur, 400, 400);
    }

    public HBox creerVueSelectionEtape() {
        	Image img = new Image(Objects.requireNonNull(getClass().getResource("/Star.jpg")).toExternalForm());
            HBox container = new HBox(0);
            VBox easy = new VBox(10);
            VBox medium = new VBox(10); 
            VBox hard = new VBox(10);
            easy.setAlignment(Pos.CENTER);
            medium.setAlignment(Pos.CENTER);
            hard.setAlignment(Pos.CENTER);
            Label labEasy = new Label("Facile");
            Label labMedium = new Label("Moyen");
            Label labHard= new Label("Difficile");
            Button btnDifEasy = new Button("P1");
            Button btnDifMedium = new Button("P1");
            Button btnDifHard = new Button("P1");
            ImageView imgstar = new ImageView();
            ImageView imgstar2 = new ImageView();
            ImageView imgstar3 = new ImageView();
            imgstar.setImage(img);
            imgstar2.setImage(img);
            imgstar3.setImage(img);
            easy.getChildren().addAll(labEasy, imgstar, btnDifEasy);
            medium.getChildren().addAll(labMedium, imgstar2, btnDifMedium);
            hard.getChildren().addAll(labHard,imgstar3, btnDifHard);
            container.getChildren().addAll(easy, medium, hard);
            return container;
        }

        public Scene getScene() {
        return scene;
        }
}