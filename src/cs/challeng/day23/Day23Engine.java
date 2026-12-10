package cs.challeng.day23;
import java.io.*;

public class Day23Engine {

    public static class MyResource implements AutoCloseable{
        @Override
        public void close(){
            System.out.println("Resource closed!");
        }
    }

   public static void main(String[] args) {

        // TODO 23.1: Initialize resources
        try(  MyResource resource = new MyResource();
                FileInputStream input = new FileInputStream("input.txt");
            FileOutputStream output = new FileOutputStream("output.txt")) {


        int data=0;
            System.out.println("The input file contain this strings");
        while((data=input.read())!=-1){
            System.out.print((char)data);

            output.write(data);
        }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }


        try(FileInputStream input = new FileInputStream("output.txt")) {
            int data=0;

            System.out.println("Coped String");
            while((data=input.read())!=-1){
                System.out.print((char)data);
            }

        }catch (IOException e){
            System.out.println(e.getMessage());
        }

        System.out.println("=== DAY 23: TRY-WITH-RESOURCES & AUTOCLOSEABLE RESOURCE SAFETY ===");
        System.out.println("Execution Completed Successfully.");


    }
}
