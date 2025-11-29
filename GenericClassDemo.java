// Generic class Holder that can store any type
class Holder<T> {
    private T value;

    // Setter
    public void setValue(T value) {
        this.value = value;
    }

    // Getter
    public T getValue() {
        return value;
    }
}

public class GenericClassDemo {
    public static void main(String[] args) {

        // Using generic class with Integer
        Holder<Integer> intHolder = new Holder<>();
        intHolder.setValue(50);
        System.out.println("Integer Value: " + intHolder.getValue());

        // Using generic class with String
        Holder<String> stringHolder = new Holder<>();
        stringHolder.setValue("Hello Generics");
        System.out.println("String Value: " + stringHolder.getValue());

        // Using generic class with Double
        Holder<Double> doubleHolder = new Holder<>();
        doubleHolder.setValue(55.75);
        System.out.println("Double Value: " + doubleHolder.getValue());
    }
}
