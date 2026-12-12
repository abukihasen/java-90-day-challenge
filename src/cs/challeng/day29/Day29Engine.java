package cs.challeng.day29;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;


public class Day29Engine extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage){
        Label title = new Label("Student Registration");

        Label nameLabel = new Label("student Name:");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter your name");

        Label departmentLabel = new Label("Department:");
        TextField departmentField = new TextField();
        departmentField.setPromptText("Enter your Department");

        CheckBox agreement = new CheckBox("I agree to the terms");




        Button submit = new Button("Submit");

        Label resultLabel = new Label("Your result will appear here.");

        GridPane gridPane= new GridPane(10,10);


        gridPane.add(title,0,0,2,1);
        gridPane.add(nameLabel,0,1);
        gridPane.add(nameField,1,1);
        gridPane.add(departmentLabel,0,2);
        gridPane.add(departmentField,1,2);
        gridPane.add(agreement, 0, 3, 2, 1);
        gridPane.add(submit,0,4,2,1);
        gridPane.add(resultLabel,0,5,2,1);







        submit.setOnAction(event -> {
            String name = nameField.getText().trim();
            String department = departmentField.getText().trim();


            if (name.isBlank() || department.isBlank()) {
                resultLabel.setText("Please enter your name and department.");
            } else if(!agreement.isSelected()) {
                resultLabel.setText("Please agree to the terms.");
            }else{
                    resultLabel.setText("Hello " + name +
                            "  Your Department is " + department);
                }

        });


        Scene scene = new Scene(gridPane, 600, 400);

        stage.setTitle("Student Registration");
        stage.setScene(scene);
        stage.show();
        System.out.println("=== DAY 29: UI CONTROLS — LABELS, TEXTFIELDS, BUTTONS & CHECKBOXES ===");
        System.out.println("Execution Completed Successfully.");


    }
}
