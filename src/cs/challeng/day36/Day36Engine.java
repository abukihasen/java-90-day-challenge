package cs.challeng.day36;


import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Day36Engine extends Application {

    @Override
    public void start(Stage stage){

        Button button = new Button("Click me");
        Label title = new Label("Implementing CSS using External StyleSheet" );
        title.setId("title");

        VBox root = new VBox(10);
        root.setAlignment(Pos.CENTER);
        root.setId("root");
        root.getChildren().addAll(title,button);
        Scene scene = new Scene(root,600,400);
        scene.getStylesheets().add(
                getClass().getResource("/css/day36.css").toExternalForm()
        );
       stage.setTitle("CSS Engine");
       stage.setScene(scene);
       stage.show();
    }




    public static void main(String[] args) {
        System.out.println("=== DAY 36: CSS STYLING — EXTERNAL STYLESHEETS & PSEUDO-CLASSES ===");
        System.out.println("Execution Completed Successfully.");

        launch(args);
    }
}

