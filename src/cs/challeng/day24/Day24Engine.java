package cs.challeng.day24;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;


public class Day24Engine {

    public static void main(String[] args) {

        Path path = Path.of("students.csv");
        Path outputPath =Path.of("qualified_students.csv");

        try (BufferedReader reader = Files.newBufferedReader(path);
             BufferedWriter writer = Files.newBufferedWriter(outputPath )) {
            String line;
            reader.readLine();
            writer.write("id,name,department,gpa");
            writer.newLine();
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length != 4) {
                    System.out.println("Invalid GPA in row: " + line);                    continue;
                }
                double gpa;
                try {
                    gpa= Double.parseDouble(data[3]);

                }catch (NumberFormatException e){
                    System.out.println("Invalid GPA: "+e.getMessage());
                    continue;
                }

                if (gpa >= 3.50) {
                    writer.write(line);
                    writer.newLine();

                }

            }



        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
        try (BufferedReader reader = Files.newBufferedReader(path);
             BufferedReader outputReader = Files.newBufferedReader(outputPath)) {
            String line;
            System.out.println("All students CSV file ");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            System.out.println();
            System.out.println("Reading student records that of GPA is greater than 3.50:");
            while ((line = outputReader.readLine()) != null) {
                System.out.println(line);
            }


        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("  === DAY 24: FILE I/O SYNTHESIS — STREAMING CSV PROCESSOR ENGINE ===");
        System.out.println("Execution Completed Successfully." );
    }
}
