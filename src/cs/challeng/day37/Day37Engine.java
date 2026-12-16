
package cs.challeng.day37;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Day37Engine extends Application {

    @Override
    public void start(Stage stage) {

        // TODO 37.1: Create Canvas (600 x 400)
        Canvas canvas = new Canvas(600,400);

        // TODO 37.2: Get GraphicsContext from Canvas
        GraphicsContext gc = canvas.getGraphicsContext2D();

        // TODO 37.3: Set drawing colors
        gc.setStroke(Color.GREEN);

        // TODO 37.4: Draw a line
        gc.strokeLine(100,200, 500, 200);

        // TODO 37.5: Draw a rectangle
        gc.setFill(Color.YELLOW);
        gc.fillRect(100,50,150,100);
        gc.strokeRect(300,50,150,100);

        // TODO 37.6: Draw a circle
        gc.setFill(Color.RED);
        gc.fillOval(100,250, 150, 150);
        gc.strokeOval(300,250,150,150);

        Pane pane = new Pane();
        pane.getChildren().add(canvas);
        Scene scene = new Scene(pane,800,600);
        stage.setTitle("Day37 Engine Canvas");
        stage.setScene(scene);
        stage.show();


    }


    public static void main(String[] args) {
        System.out.println("=== DAY 37: VECTOR GRAPHICS & SHAPES — CANVAS & 2D DRAWINGS ===");
        System.out.println("Execution Completed Successfully.");
        launch(args);


    }
}
