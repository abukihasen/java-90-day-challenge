package cs.challeng.day33;


import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;



public class StudentManagerApp {

  private  ObservableList<Student> students = FXCollections.observableArrayList();

    public StudentManagerApp(){
        students.add(new Student(1,"Abubekr","Computer Science"));
        students.add(new Student(2,"Ahmed","Information Technology"));

    }
    public void showStudentCount() {
       int count = students.size();
        System.out.println("Total Students: "+count);
    }

    private TableView<Student> createStudentTable() {
        // Create the TableView
        TableView<Student> tableView = new TableView<>();


        // Create three TableColumn objects
        TableColumn <Student,Number> idColumn  = new TableColumn<>("ID");
        TableColumn<Student, String> nameColumn = new TableColumn<>("Name");
        TableColumn <Student, String> departmentColumn = new TableColumn<>("Department");


        // Connect columns to Student getters
        idColumn.setCellValueFactory(
                cellData-> new SimpleIntegerProperty(
                        cellData.getValue().getId())
        );
        nameColumn.setCellValueFactory(
                cellData -> new SimpleStringProperty(
                        cellData.getValue().getName()
                )
        );
        departmentColumn.setCellValueFactory(
                cellData -> new SimpleStringProperty(
                    cellData.getValue().getDepartment()
                )
        );
        // Connect the ObservableList
        tableView.getColumns().addAll(idColumn,nameColumn,departmentColumn);

        tableView.setItems(students);
        return tableView;
    }
   public boolean addStudent(int id, String name ,String department){
       for(Student student: students){
           if(student.getId()==id){
               return false;
           }
       }
       students.add(new Student(id,name,department));
       return true;

    }
    public boolean update(int id, String name ,String department){
       for(Student student: students){
           if(student.getId()==id){
               student.setName(name);
               student.setDepartment(department);
               return true;
           }
       }
       return false;
    }
    public boolean deleteStudent(int id) {
        boolean  result
        = students.removeIf(student -> student.getId() == id);

        return result;
    }
    public TableView<Student> getStudentTable() {
        return createStudentTable();
    }




}
