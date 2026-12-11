package cs.challeng.day25;

import javafx.application.Application;
import javafx.stage.Stage;

public class Day25Engine extends Application {
   public static void main(String[] args) {
launch(args);
    }
    @Override
    public void start (Stage stage){
        if(stage==null){
            throw new IllegalStateException("Stage cannot be null");
        }
        System.out.println("JavaFX application initialized successfully!");
        System.out.println("JavaFX start() method executed successfully!");
    }
}
