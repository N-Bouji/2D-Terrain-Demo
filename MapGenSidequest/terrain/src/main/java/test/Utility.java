package test;

import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;

public class Utility {



    public static Button newImageButton(Image image) {


        Button imageButton = new Button();

        ImageView iView = new ImageView(image); 

        iView.fitWidthProperty().bind(imageButton.widthProperty());
        iView.fitHeightProperty().bind(imageButton.heightProperty());

        iView.setPreserveRatio(true);        

        iView.setSmooth(false);

        imageButton.setGraphic(iView);

        return imageButton;
    }

    public static Button newImageButton(Image image, int height, int width) {

        Button imageButton = new Button();

        imageButton.setMinSize(width, height);
        imageButton.setMaxSize(width, height);
        
        BackgroundImage bImage = new BackgroundImage(image, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, new BackgroundSize(imageButton.getWidth(), imageButton.getHeight(), true, true, true, false));

        Background backGround = new Background(bImage);
        imageButton.setBackground(backGround);
        
        return imageButton;
    }

}


