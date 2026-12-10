package cs.challeng.day24;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class StudentCsvProcessor {
   public  static void main(String[] args) {


    Path path = Path.of("students.csv");

        try (BufferedReader reader = Files.newBufferedReader(path)) {
        String line;
        reader.readLine();
        System.out.println("Reading student records that of GPA is greater than 3.50:");
        while ((line = reader.readLine()) != null) {
            String [] data=line.split(",");
            if (data.length != 4) {
                System.out.println("Invalid CSV row: " + line);
                continue;
            }
            double gpa = Double.parseDouble(data[3]);


            if (gpa >= 3.50) {
                System.out.println("ID: "+data[0]);
                System.out.println("Name: "+data[1]);
                System.out.println("Department: "+data[2]);
                System.out.println("GPA: "+data[3]);
                System.out.println();
            }
        }

        System.out.println(
                "=== DAY 24: STREAMING CSV PROCESSOR ENGINE ==="
        );

    } catch (
    IOException e) {
        System.out.println("File error: " + e.getMessage());
    }
    int count=0;
    double sum=0;
        try (BufferedReader reader =  Files.newBufferedReader(path)){
        String line;
        String[] data;
        reader.readLine();
        System.out.println("Student name pair with it GPA");
        while((line=reader.readLine())!=null){
            data = line.split(",");
            sum+=Double.parseDouble(data[3]);
            count++;
        }

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
        System.out.println("Total GPA: "+sum);
        System.out.println("Student Count: "+count);
        if (count > 0) {
        System.out.println("Average GPA: " + sum / count);
    } else {
        System.out.println("No student records found.");
    }

    List<Double> gpas = List.of(3.75, 3.50, 3.90, 3.20);

    List<Double> greaterGPAS = gpas.stream().filter(gpa->gpa>=3.50).toList();
        System.out.println(greaterGPAS);
    List<String> names = List.of(
            "Abubekr",
            "Hana",
            "Meron",
            "Dawit"
    );
    List <String> name= names.stream()
            .map(n -> n.toUpperCase())
            .filter(ch->ch.length() >5)
            .toList();
        System.out.println(name);

        try (BufferedReader reader =  Files.newBufferedReader(path)){

        String[] data;
        reader.readLine();

    } catch (Exception e) {
        System.out.println(e.getMessage());
    }

}
}