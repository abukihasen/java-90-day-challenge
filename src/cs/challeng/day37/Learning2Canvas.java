package cs.challeng.day37;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Learning2Canvas extends Application {

    @Override
    public void start(Stage stage){
        Canvas canvas = new Canvas(500,400);

        GraphicsContext gc = canvas.getGraphicsContext2D();

        gc.setFill(Color.BLUE);
        gc.fillRect(50,50,150,150);

        gc.setFill(Color.RED);
        gc.fillOval(250,50,100,100);

        gc.setFill(Color.GREEN);
        gc.fillRect(50, 250, 150, 80);

        gc.setStroke(Color.BLACK);
        gc.setLineWidth(5);
        gc.strokeLine(50, 200, 400, 200);

        Pane pane = new Pane();
        pane.getChildren().add(canvas);
        Scene scene = new Scene(pane,800,600);
        stage.setTitle("Learning Canvas");
        stage.setScene(scene);
        stage.show();

    }

   public static void main(String[] args) {
        launch(args);
    }
}
