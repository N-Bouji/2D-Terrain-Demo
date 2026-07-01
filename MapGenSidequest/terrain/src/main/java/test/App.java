package test;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.HPos;
import javafx.geometry.VPos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    private static int screenWidth = 500;

    private static int mapSize = 150;

    private static Scene mainScene;


    /**
     * 
     * @return Scene containing map select screen
     */
    public static Scene getMapSelectorScene(Stage stage) {

        BorderPane outterWrapper = new BorderPane();

        StackPane centerStack = new StackPane();
        AspectRatioCanvasContainer canvasContainer = new AspectRatioCanvasContainer(1);

        centerStack.getChildren().add(canvasContainer);

        VBox settingsPane = new VBox();
        VBox.setVgrow(settingsPane, Priority.SOMETIMES);

        outterWrapper.setCenter(centerStack);
        outterWrapper.setLeft(settingsPane);
        

        TextField mapSizeField = new TextField();
        Text mapSizeText = new Text("Map Size: ");

        HBox mapSizeContainer = new HBox(mapSizeText, mapSizeField);
        HBox.setHgrow(mapSizeContainer, Priority.ALWAYS);

        // BUTTONS
        Button newMapButton = new Button("New Map");
        
        newMapButton.setOnAction((ActionEvent nuEvent) -> {

            try {
                mapSize = Integer.parseInt(mapSizeField.getText());
            } catch (Exception e) {
                
            }

            FileHandler.currentMap = Map.generateNewMap(mapSize);

            canvasContainer.render();
        });

        Button saveMapButton = new Button("Save Map");
        saveMapButton.setOnAction((ActionEvent nuEvent) -> {

            FileHandler.saveCurrent(FileHandler.currentMap);
        });

        Button quit = new Button("Quit");
        quit.setOnAction((ActionEvent event) -> {
            stage.close();
        });

        // End of buttons

        settingsPane.getChildren().addAll(mapSizeContainer, newMapButton, quit);

        Scene mapSelectScene = new Scene(outterWrapper, screenWidth, screenWidth);

        return mapSelectScene;
    }

    @Override
    public void start(Stage stage) throws IOException {

        mainScene = getMapSelectorScene(stage);      

        stage.setScene(mainScene);
        stage.setResizable(true);
        stage.setTitle("Map Gen Sidequest");
        stage.show();
    }


    public static void main(String[] args) {
        launch();
    }



     /**
     * A custom container that enforces a hard aspect ratio constraint on its 
     * internal Canvas, regardless of how much space the BorderPane forces onto it.
     */
    public static class AspectRatioCanvasContainer extends Region {
        private final Canvas canvas;
        private final double targetRatio;

        public AspectRatioCanvasContainer(double targetRatio) {
            this.targetRatio = targetRatio;
            this.canvas = new Canvas();
            
            // Add the raw canvas as a child layout node
            getChildren().add(canvas);
        }

        public void render() {
            FileHandler.currentMap.updateMap(canvas);
        }

        @Override
        protected void layoutChildren() {
            // Get the total space the BorderPane center has allocated for this node
            double availWidth = getWidth();
            double availHeight = getHeight();

            // Calculate the maximum dimensions that preserve the strict target aspect ratio
            double finalWidth = availWidth;
            double finalHeight = finalWidth / targetRatio;

            if (finalHeight > availHeight) {
                finalHeight = availHeight;
                finalWidth = finalHeight * targetRatio;
            }

            // Update the backing buffer dimensions of the Canvas 
            canvas.setWidth(finalWidth);
            canvas.setHeight(finalHeight);

            // Center the canvas inside the available region space given by the BorderPane
            positionInArea(canvas, 0, 0, availWidth, availHeight, 0, 
                           HPos.CENTER, VPos.CENTER);

            // Redraw your vector elements on the newly resized canvas buffer
            FileHandler.currentMap.updateMap(canvas);
        }
    }
}

