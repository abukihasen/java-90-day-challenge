package cs.challeng.day22;
import java.io.*;
public class SerializationDemo {




    public static class Student implements Serializable{
        private String id;
        private String name;
        private String department;
        private static final long serialVersionUID=1L;
        Student(String id, String name ,String department){
            this.id=id;
            this.name= name;
            this.department=department;
        }
        public String getId(){
            return id;
        }

        public String getName(){
            return name;
        }
        public String getDepartment(){
            return department;
        }
        @Override
        public String toString() {
            return "Student{id='" + id +
                    "', name='" + name +
                    "', department='" + department + "'}";
        }
    }

    public static void main(String[] args) {
        Student student = new Student("0424", "Abubekr", "CS");

        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream("student.ser"))) {

            output.writeObject(student);
            System.out.println("Student saved successfully");
        } catch (IOException e) {
            System.out.println(e.toString());

        }
        try(ObjectInputStream input = new ObjectInputStream(new FileInputStream("student.ser"))){

            Student student1=(Student) input.readObject();
            System.out.println("Student ID: "+ student1.getId());
            System.out.println("Student Name: "+ student1.getName());
            System.out.println("Student Department: "+ student1.getDepartment());

            System.out.println(student1);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();

        }
    }
}
