
class Box<T> {
    private final T item; 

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

        
        Box<Integer> intBox = new Box<>(100);
        intBox.display();

        
        Box<String> strBox = new Box<>("Hello Generics");
        strBox.display();

        
        Box<Double> dblBox = new Box<>(99.99);
        dblBox.display();
    }
}
