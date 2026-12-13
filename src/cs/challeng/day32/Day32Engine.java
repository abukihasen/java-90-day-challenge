package cs.challeng.day32;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Day32Engine {

    public static void main(String[] args) {

            // Initialize StringProperty and DoubleProperty.
        StringProperty name = new SimpleStringProperty("Abubekr");
        DoubleProperty gpa = new SimpleDoubleProperty(3.76);

        StringProperty displayName = new SimpleStringProperty();
        DoubleProperty displayGpa = new SimpleDoubleProperty();

            //one-way binding.
        displayName.bind(name);
        System.out.println("Original value: "+name.get());
        System.out.println("Bound value: "+displayName.get());

        System.out.println("Let's change the original value to Ahmed");
        name.set("Ahmed");
        System.out.println("Changed Original value: "+name.get());
        System.out.println("Bound value: "+displayName.get());
        if (!"Ahmed".equals(displayName.get())) {
            throw new IllegalStateException("One-way binding failed");
        }

        // bidirectional binding.
        displayGpa.bindBidirectional(gpa);
        System.out.println("Original value: "+gpa.get());
        System.out.println("Bound value: "+displayGpa.get());

            // Validate that values synchronize
        System.out.println("Let's change the GPA using the bound property to 4.00.");
        displayGpa.set(4.00);

        System.out.println("Original value: "+gpa.get());
        System.out.println("Bound value: "+displayGpa.get());
        if (Math.abs(gpa.get() - displayGpa.get()) > 0.000001) {
            throw new IllegalStateException("Two-way binding failed");
        }


            System.out.println("=== DAY 32: REACTIVE PROPERTY BINDINGS — STRINGPROPERTY & DOUBLEPROPERTY ===");
            System.out.println("Execution Completed Successfully.");
    }
}

