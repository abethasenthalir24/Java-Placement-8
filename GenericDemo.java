// Generic class Box that can store any type
class Box<T> {
    private final T item; // marked final to remove IDE hint

    // Constructor
    public Box(T item) {
        this.item = item;
    }

    // Getter method
    public T getItem() {
        return item;
    }

    // Display method
    public void display() {
        System.out.println("Stored value: " + item);
    }
}

public class GenericDemo {
    public static void main(String[] args) {

        // Box for Integer
        Box<Integer> intBox = new Box<>(100);
        intBox.display();

        // Box for String
        Box<String> strBox = new Box<>("Hello Generics");
        strBox.display();

        // Box for Double
        Box<Double> dblBox = new Box<>(99.99);
        dblBox.display();
    }
}
