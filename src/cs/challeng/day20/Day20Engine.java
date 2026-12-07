package cs.challeng.day20;

import java.util.Arrays;
import java.nio.charset.StandardCharsets;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;


public class Day20Engine {

    public static void main(String[] args) throws IOException {
        System.out.println("=== DAY 20: BYTE STREAMS — FILEINPUTSTREAM & FILEOUTPUTSTREAM ===");

        String fileName = "student.txt";
        String message = "I am learning java Byte Streams";
        byte[] originalData = message.getBytes(StandardCharsets.UTF_8);

        try (FileOutputStream output = new FileOutputStream(fileName)) {
            output.write(originalData);
            System.out.println("Successfully written byte data");
        }

        byte[] bytesData;

        try (FileInputStream input = new FileInputStream(fileName)) {
            bytesData = input.readAllBytes();
            System.out.println("Successfully read byte data");
        }

if (Arrays.equals(originalData,bytesData)){
    System.out.println("Data validation successful");
}else{
    System.out.println("Data validation failed");
}
        System.out.println(new String(bytesData, StandardCharsets.UTF_8));
    }
}