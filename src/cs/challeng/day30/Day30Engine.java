package cs.challeng.day30;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Day30Engine extends Application {

    @Override
    public void start(Stage stage) {

        TextField nameField = new TextField();
        nameField.setPrefWidth(50);
        nameField.setPromptText("Enter your name");
        CheckBox confirmBox = new CheckBox("I confirm");
        Button registerButton = new Button("Register");
        Label resultLabel = new Label();


        registerButton.setOnAction(
                event -> {
                    String name = nameField.getText().trim();
                    boolean confirm = confirmBox.isSelected();
                    if (name.isBlank()||!confirm){
                        resultLabel.setText("Please Enter your name and Confirm");
                    }else{
                        resultLabel.setText("You have successfully registered");
                    }


                }
        );


        VBox root = new VBox(10);
        root.setAlignment(Pos.CENTER);
        root.getChildren().addAll(
                nameField,
                confirmBox,
                registerButton,
                resultLabel
        );

        stage.setScene(new Scene(root, 350, 250));
        stage.setTitle("Day 30 - Event Handling");
        stage.show();
        System.out.println(
                "=== DAY 30: EVENT HANDLING — ACTIONEVENTS & FUNCTIONAL LAMBDAS ==="
        );
        System.out.println("Execution Completed Successfully.");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
