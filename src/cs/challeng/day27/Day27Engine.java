
package cs.challeng.day27;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import javafx.scene.control.Label;
import javafx.scene.control.Button;



public class Day27Engine extends Application {

    public static void main(String[] args) {

        launch(args);

    }

    @Override
    public void start(Stage stage) {
        // TODO 27.1:
        // Initialize core components for
        // VBox, HBox and BorderPane.
        VBox vbox = new VBox(10);
        HBox hbox = new HBox(10);
        BorderPane borderPane = new BorderPane();

        Label label1 = new Label("Welcome to javaFX");
        Label label2 = new Label("I am learning javaFX");
        Label label3 = new Label("Main content area");

        Button button1 = new Button("Hi User");
        Button button2 = new Button("Bye User");

        borderPane.setTop(vbox);
        borderPane.setBottom(hbox);
        borderPane.setCenter(label3);


        vbox.getChildren().addAll(label1, label2);
        hbox.getChildren().addAll(button1,button2);

        Scene scene = new Scene(borderPane, 600, 400);


        stage.setTitle("Day 27 - Layout Panes");
        stage.setScene(scene);
        stage.show();


        System.out.println("=== DAY 27: RESPONSIVE LAYOUT PANES — VBOX, HBOX & BORDERPANE ===");
        System.out.println("Execution Completed Successfully.");
    }

}



