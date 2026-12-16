package cs.challeng.day37;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.scene.shape.*;


public class EthiopianFlag extends Application {

    public void start(Stage stage){

        Circle circle = new Circle(75);
        circle.setFill(Color.BLUE);
        circle.setStroke(Color.DARKBLUE);
        circle.setStrokeWidth(2);
        Circle rodeCircle = new Circle(10);
        rodeCircle.setFill(Color.YELLOW);


        Rectangle rectangle1= new Rectangle(500,100);
        Rectangle rectangle2= new Rectangle(500,100);
        Rectangle rectangle3= new Rectangle(500,100);
        Rectangle rode = new Rectangle(10,600);

        rectangle1.setFill(Color.GREEN);
        rectangle2.setFill(Color.YELLOW);
        rectangle3.setFill(Color.RED);
        rode.setFill(Color.BLACK);


        Pane pane = new Pane();
        rectangle1.setLayoutX(100);
        rectangle1.setLayoutY(10);
        rectangle2.setLayoutX(100);
        rectangle2.setLayoutY(110);
        rectangle3.setLayoutX(100);
        rectangle3.setLayoutY(210);
        rode.setLayoutX(90);
        rode.setLayoutY(9);
        rodeCircle.setCenterX(95);
        rodeCircle.setCenterY(0);



        circle.setLayoutX(350);
        circle.setLayoutY(160);

        Polygon star = new Polygon();

        double centerX =349;
        double centerY =160;

        double outerRadius = 50;
        double innerRadius = 20;

        for (int i = 0; i < 10; i++) {

            double angle = Math.toRadians(-90 + i * 36);

            double radius = (i % 2 == 0) ? outerRadius : innerRadius;

            double x = centerX + radius * Math.cos(angle);
            double y = centerY + radius * Math.sin(angle);

            star.getPoints().addAll(x, y);
        }

        star.setFill(Color.YELLOW);
        star.setStroke(Color.YELLOW);
        star.toFront();


        pane.getChildren().addAll(rectangle1,rectangle2,rectangle3,circle,star,rode,rodeCircle);




        VBox vBox = new VBox();

        vBox.getChildren().add(pane);
        vBox.setAlignment(Pos.CENTER);


        Scene scene = new Scene(vBox,800,700);
        stage.setTitle("Vector Graphics & Shapes");
        stage.setScene(scene);
        stage.show();



    }





    public static void main(String[] args) {
        launch(args);
    }

}
