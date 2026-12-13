package cs.challeng.day31;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;

import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;



public class Day31Engine extends Application {
    @Override
   public void start(Stage stage){
        Label registrationLabel = new Label("Student Registration");
        Label name = new Label("Full name:");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter your Full name");

        Label age = new Label("Age:");
        TextField ageField = new TextField();
        ageField.setPromptText("Enter your age");

        Label gender = new Label("Gender:");
        RadioButton maleRadio = new RadioButton("Male");
        RadioButton femaleRadio = new RadioButton("Female");
        ToggleGroup genderGroup = new ToggleGroup();

        maleRadio.setToggleGroup(genderGroup);
        femaleRadio.setToggleGroup(genderGroup);

        Label department= new Label("Department: ");
        ComboBox <String> departmentBox =new ComboBox<>();
        departmentBox.setPromptText("Select Department");


        departmentBox.getItems().addAll(
                "Computer Science",
                "Information Technology",
                "Software Engineering",
                "Information Systems"
        );

       Label courses = new Label("Available Course:");

       ListView <String> courseList = new ListView<>();

       courseList.getItems().addAll(
               "Java Programming",
               "Database System",
               "Computer  Networks",
               "Data Structure",
               "Software Engineering"
       );

       Label studentsLabel = new Label("Students:");
        String[] student1 = {"001", "Abubekr", "CS"};
        String[] student2 = {"002", "Ahmed", "IT"};
        String[] student3 = {"003", "Hassen", "SE"};
        ObservableList<String[]> students =
                FXCollections.observableArrayList();
        students.add(student1);
        students.add(student2);
        students.add(student3);

        TableView<String[]> studentTable = new TableView<>();
        studentTable.setPrefWidth(250);
        studentTable.setPrefHeight(150);

        TableColumn<String[],String> idColumn =new TableColumn<>("ID");
        TableColumn<String[],String> nameColumn =new TableColumn<>("Name");
        TableColumn<String[],String> departmentColumn =new TableColumn<>("Department");

        idColumn.setCellValueFactory(
                cellData -> new javafx.beans.property.SimpleStringProperty(
                        cellData.getValue()[0]
                )
        );
        nameColumn.setCellValueFactory(
                cellData -> new javafx.beans.property.SimpleStringProperty(
                        cellData.getValue()[1]
                )
        );
        departmentColumn.setCellValueFactory(
                cellData -> new javafx.beans.property.SimpleStringProperty(
                        cellData.getValue()[2]
                )
        );
        studentTable.getColumns().addAll(
                idColumn,nameColumn,departmentColumn
        );
        studentTable.setItems(students);

        GridPane gridPane = new GridPane();
        gridPane.setHgap(5);
        gridPane.setVgap(10);
        gridPane.setAlignment(Pos.CENTER);


        gridPane.add(registrationLabel,0,0);
        gridPane.add(name,0,1);
        gridPane.add(nameField,1,1);
        gridPane.add(age,0,2);
        gridPane.add(ageField,1,2);

        gridPane.add(gender,0, 3);
        HBox genderBox = new HBox(5);
        genderBox.getChildren().addAll(maleRadio,femaleRadio);
        gridPane.add(genderBox,1,3);


        gridPane.add(department,0,4);
        gridPane.add(departmentBox,1,4,2,1);

        gridPane.add(courses,0,5);
        gridPane.add(courseList,1,5);
        courseList.setPrefHeight(120);

        gridPane.add(studentsLabel, 0, 6);
        gridPane.add(studentTable, 1, 6);


        Scene scene = new Scene(gridPane, 600,400);
        stage.setScene(scene);
        stage.setTitle("Student Registration");
        System.out.println("=== DAY 31: ADVANCED UI CONTROLS — COMBOBOX, LISTVIEW & TABLEVIEW ===");
        System.out.println("Execution Completed Successfully.");
        stage.show();


    }

    public static void main(String[] args) {
        launch(args);
    }
}
