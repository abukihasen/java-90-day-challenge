package cs.challeng.day15;
import java.util.List;
import java.util.OptionalDouble;

public class StreamDemo {

    public record Student(
            String name,
            String dept,
            double GPA
    ){};

    public static void main(String[] args) {
        List<Student> roster = List.of(
                new Student("Abubekr","CS",3.67),
                new Student("Ahmed","IT",3.45),
                new Student("Driba","CS",3.98),
                new Student("Semir","pharmacy",3.89)
        );

        double csGpaAverage = roster.stream()
                .filter(student -> student.dept().equals("CS"))
                .mapToDouble(Student::GPA)
                .average()
                .orElse(0.0);


        System.out.printf("CS Average GPA: %.2f%n", csGpaAverage);

    }
}


