package cs.challeng.day21;


import java.io.*;
import java.nio.file.Path;
import java.nio.file.Files;

public class Day21Engine {
     public static void main(String[] args) {

         String lineData;
         String originalData = "";
         boolean copySuccessful = false;
         try(
                  BufferedReader reader= new BufferedReader(new FileReader("input.txt"));
                  BufferedWriter writer=new BufferedWriter(new FileWriter("output.txt"))) {

             int i=1;

        while((lineData=reader.readLine())!=null){
          writer.write(lineData);
          writer.newLine();

            System.out.println("Line " + i +" data written: " +lineData);
          originalData+=lineData+System.lineSeparator();
          ++i;
        }
             copySuccessful =true;
     }catch (IOException e){
             System.out.println(e.getMessage());
         }

if (copySuccessful) {
    try {
        String copiedData = Files.readString(Path.of("output.txt"));
        if (originalData.equals(copiedData)) {
            System.out.println("Data validation successful");
            System.out.println("=== DAY 21: CHARACTER STREAMS — BUFFEREDREADER & BUFFEREDWRITER ===");
            System.out.println("Execution Completed Successful.");
        } else {
            System.out.println("Data validation failed");
        }

    } catch (IOException e) {
        System.out.println(e.getMessage());
    }

}
     }
}
