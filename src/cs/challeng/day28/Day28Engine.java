package cs.challeng.day28;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class Day28Engine extends Application {
   public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage){
        Label title = new Label("Student Greeting App");

        Label nameLabel = new Label("student Name:");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter your name");

        Label departmentLabel = new Label("Department:");
        TextField departmentField = new TextField();
        departmentField.setPromptText("Enter your Department");

        Button greetMe = new Button("Greet");

        Label resultLabel = new Label("Your result will appear here.");

        HBox hbox1 = new HBox(10);
        HBox hbox2 = new HBox(10);

        VBox root = new VBox(10);

        hbox1.getChildren().addAll(nameLabel,nameField);
        hbox2.getChildren().addAll(departmentLabel,departmentField);

        root.getChildren().addAll(title,hbox1,hbox2,greetMe,resultLabel);

        greetMe.setOnAction(event -> {
                    String name = nameField.getText().trim();
                    String department = departmentField.getText().trim();

                    if (name.isBlank() || department.isBlank()) {
                        resultLabel.setText("please Enter both textFields");
                    } else {
                        resultLabel.setText("Hello " + name +
                                "  Your Department is " + department);
                    }
                });


            Scene scene = new Scene(root, 600, 400);

            stage.setTitle("Greeting Stage");
            stage.setScene(scene);
            stage.show();


   }
}
