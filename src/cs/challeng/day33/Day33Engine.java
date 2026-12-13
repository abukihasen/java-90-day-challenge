package cs.challeng.day33;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Day33Engine extends Application {

    @Override
    public void start(Stage stage){
        StudentManagerApp studentManagerApp = new StudentManagerApp();
        Label message =new Label();

        Label studentId= new Label("Student ID");
        Label studentName= new Label("Student Name");
        Label studentDepartment = new Label("Department");

        HBox text =new HBox(10);
        text.getChildren().addAll(studentId,studentName,studentDepartment);

        TextField idField = new TextField();
        idField.setPromptText("Enter ID");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter Name");
        TextField departmentField = new TextField();
        departmentField.setPromptText("Enter Department");

        HBox field = new HBox(10);
        field.getChildren().addAll(
                idField,
                nameField,
                departmentField
        );


        Button addButton = new Button("Add Student");
        Button updateButton = new Button("Update Student");
        Button deleteButton = new Button("Delete Student");
        Button clearButton = new Button("Clear Field");

        HBox hBox =new HBox();
        text.setAlignment(Pos.CENTER);
        field.setAlignment(Pos.CENTER);
        hBox.setAlignment(Pos.CENTER);
        hBox.getChildren().addAll(
                addButton,
                updateButton,
                deleteButton,
                clearButton
        );

        TableView<Student> tableView = studentManagerApp.getStudentTable();
        tableView.setPrefWidth(220);

        tableView.setMaxWidth(300);
        VBox root = new VBox(10);

        root.getChildren().addAll(
                text,
                field,
                message,
                hBox,
                tableView

        );



        addButton.setOnAction(event -> {
          String idText=idField.getText();
          if (idText.isBlank()){
              message.setText("Please Enter ID");
              return;
          }
          int id;
          try {
               id = Integer.parseInt(idText);
          } catch (NumberFormatException e) {
              message.setText("Please Enter Valid ID");
              return;
          }


            String name = nameField.getText();
            if (name.isBlank()){
                message.setText("Please Enter Name");
                return;
            }
            String department =departmentField.getText();
            if (department.isBlank()){
                message.setText("Please Enter Department");
                return;
            }
            boolean result = studentManagerApp.addStudent(id,name,department);
            if (result) {
                message.setText("Student added successfully!");
            }else{
                message.setText("Please Enter unique ID!");
            }
        });

        updateButton.setOnAction(event -> {
            String idText=idField.getText();
            if (idText.isBlank()){
                message.setText("Please Enter ID");
                return;
            }
            int id;
            try {
                 id = Integer.parseInt(idText);
            } catch (NumberFormatException e) {
                message.setText("Please Enter Valid ID");
                return;
            }

            String name = nameField.getText();
            if (name.isBlank()){
                message.setText("Please Enter Name");
                return;
            }

            String department =departmentField.getText();
            if (department.isBlank()){
                message.setText("Please Enter Department");
                return;
            }

            boolean result = studentManagerApp.update(id,name,department);
            if (result){
                message.setText("Student updated successfully!");
                tableView.refresh();
            }else {
                message.setText("Student ID doesn't exist!");
            }

        });
        deleteButton.setOnAction(event -> {
            String idText=idField.getText();
            if (idText.isBlank()){
                message.setText("Please Enter ID");
                return;
            }
            int id;
            try {
                 id = Integer.parseInt(idText);
            } catch (NumberFormatException e) {
                message.setText("Please Enter Valid ID");
                return;
            }
          boolean result=  studentManagerApp.deleteStudent(id);

            if(result){
                message.setText("Student deleted successfully!");
            }else{
                message.setText("Student ID doesn't exist!");
            }



        });
        clearButton.setOnAction(event -> {
            idField.clear();
            nameField.clear();
            departmentField.clear();
            message.setText("");
        });
        root.setAlignment(Pos.CENTER);
        Scene scene = new Scene(root,800,500);



    stage.setScene(scene);
    stage.setTitle("Student Manager");
    stage.show();
        System.out.println("Execution Completed Successfully.");
    }
    public static void main(String[] args) {
        System.out.println("=== DAY 33: MILESTONE 2 CAPSTONE — JAVAFX DESKTOP STUDENT MANAGER ===");
        launch(args);
    }
}
