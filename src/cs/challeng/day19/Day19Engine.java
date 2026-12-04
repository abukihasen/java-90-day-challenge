
package cs.challeng.day19;

import java.nio.file.Path;
import java.nio.file.Files;
import java.io.IOException;


public class Day19Engine {

    public static void main(String[] args)  {

        Path path = Path.of("data");
        System.out.println("=== DAY 19: NIO.2 PATH & FILES ARCHITECTURE ===");
        try {
            Files.createDirectories(path);

            System.out.println("Directories created");

            Path filePath = path.resolve("note.txt");

            System.out.println("Absolute path: " +
                    filePath.toAbsolutePath());

            Files.writeString(filePath, "Hello World");

            String text = Files.readString(filePath);

            System.out.println("File content: " + text);


            try (var paths = Files.walk(path)) {

                paths.forEach(System.out::println);

            }
            System.out.println("Execution Completed Successfully.");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }


    }
}

