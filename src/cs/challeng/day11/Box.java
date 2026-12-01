package cs.challeng.day11;

public class Box <T> {
    private T content;

    public void set(T value) {
        content = value;
    }

    public T get() {
        return content;
    }

    public boolean isEmpty() {
        return content==null;
    }


    public static void main(String[] args) {
        Box<String> nameBox = new Box<>();
        Box<Integer> ageBox = new Box<>();
        Box<Double> priceBox = new Box<>();

        nameBox.set("Haramaya University");
        ageBox.set(66);


        System.out.println("Box Name value: "+ nameBox.get());
        System.out.println("Box Age value: "+ageBox.get());


        System.out.println("is the name box empty? "+nameBox.isEmpty());
        System.out.println("is the price box empty? "+priceBox.isEmpty());
        priceBox.set(100.0);
        System.out.println("After Entering price value");
        System.out.println("is the price box empty? "+priceBox.isEmpty());


    }
}
