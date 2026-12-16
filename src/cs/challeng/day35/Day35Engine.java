
package cs.challeng.day35;

import javafx.application.Application;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.VBox;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Optional;

public class Day35Engine extends Application {

    @Override
    public void start(Stage stage) {

        Button deleteButton = new Button("Delete Student");
        Button addButton = new Button("Add Student");

        // TODO 35.1:
        // Create a CONFIRMATION Alert for deleteButton.
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);

        // Only delete when the user confirms.
        deleteButton.setOnAction(event -> {
            confirm.setTitle("Confirmation Message ");
            confirm.setHeaderText("Student Deletion");
            confirm.setContentText("Are you sure do you want to delete the Student?");

            Optional <ButtonType> result =confirm.showAndWait();

            if (result.isPresent()&&result.get()==ButtonType.OK){
                Alert info = new Alert(Alert.AlertType.INFORMATION);
                info.setTitle("Information");
                info.setHeaderText("Student Deletion");
                info.setContentText("Student successfully Deleted");
                info.showAndWait();
            }
        });

        // TODO 35.2:
        // Create an ERROR Alert for invalid input.
        Alert error = new Alert(Alert.AlertType.ERROR);

        // TODO 35.3:
        // Create a TextInputDialog for addButton.
        TextInputDialog dialog = new TextInputDialog();
        addButton.setOnAction(event -> {
            dialog.setTitle("Student Registration");
            dialog.setHeaderText("Add new Student");
            dialog.setContentText("Student Name:");

            Optional<String> result =dialog.showAndWait();

            if(result.isPresent()){
                String name = result.get().trim();

              if (name.isEmpty()){
                    error.setTitle("Error message");
                    error.setHeaderText("Register failed");
                    error.setContentText("Invalid Input");
                    error.showAndWait();
                }else {

                  Alert info = new Alert(Alert.AlertType.INFORMATION);
                  info.setTitle("Information");
                  info.setHeaderText("Student Registration");
                  info.setContentText("Student "+name +" Registered Successfully");
                  info.showAndWait();
              }

            }

        });


        VBox root = new VBox(15);
        root.getChildren().addAll(deleteButton, addButton);

        Scene scene = new Scene(root, 400, 250);
        stage.setScene(scene);
        stage.setTitle("Day 35 - Modal Dialogs");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);

        System.out.println(
                "=== DAY 35: MODAL DIALOGS — ALERT POPUPS & TEXTINPUTDIALOG ==="
        );
        System.out.println("Execution Completed Successfully.");
    }
}
