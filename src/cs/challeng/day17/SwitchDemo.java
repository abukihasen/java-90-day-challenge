package cs.challeng.day17;

public class SwitchDemo {
    public static void main(String[] args) {

        String day= "Monday";

        int typeCode = switch (day){
            case "Monday", "Friday" -> 1;
            case "Saturday", "Sunday" -> 2;
            default -> {
                System.out.println("Mid-week processing...");
                yield 0;
            }

        };
        System.out.println("Type Code: " + typeCode);
    }
}
