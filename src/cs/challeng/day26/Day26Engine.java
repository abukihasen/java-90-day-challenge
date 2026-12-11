package cs.challeng.day26;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Day26Engine extends Application {
   public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage){


        Label label = new Label("Welcome to JavaFX");
        Button button =new Button("Click Me");

        VBox root = new VBox(10);

        root.getChildren().addAll(label,button);

        Scene scene = new Scene(root, 400,300);

        if(stage==null){
            throw new IllegalStateException("Stage cannot be null");
        }
        if(scene==null){
            throw new IllegalStateException("Scene cannot be null");
        }
        if (root.getChildren().size() != 2) {
            throw new IllegalStateException("Root must contain exactly two children");
        }
        stage.setScene(scene);
        stage.setTitle("Day 26 JavaFX");
        stage.show();






        System.out.println("=== DAY 26: STAGE, SCENE & SCENE GRAPH TOPOLOGY ===");
        System.out.println("Execution Completed Successfully.");
    }


}


