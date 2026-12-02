package cs.challeng.day16;

public class ModernJavaDemo {
   public sealed interface Shape permits Circle, Rectangle{

       double area();

   }
    public record Circle (double radius)implements Shape{
          public double area(){
           return radius*radius*Math.PI;
          }

   }
   public record Rectangle(double length,double width) implements Shape{
       public double area(){
           return length*width;
       }

   }

    public static double calculateArea(Shape shape) {
        return switch (shape) {
            case Circle c -> c.area();
            case Rectangle r -> r.area();
        };
    }

    public static void main(String[] args) {

       Circle circle = new Circle(5);
       Rectangle rectangle = new Rectangle(4, 5);


        System.out.printf("Circle Area: %.2f%n",calculateArea(circle));
        System.out.printf("Rectangle Area: %.2f%n",calculateArea(rectangle));


    }

}
