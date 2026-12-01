import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        List<Integer> integers = new ArrayList<>();
        List<Number> numbers = new ArrayList<>();
        List<Object> objects = new ArrayList<>();
        List<Double> doubles = new ArrayList<>();

        integers.add(5);
        integers.add(10);
        integers.add(15);

        doubles.add(2.5);
        doubles.add(3.5);

        DataManager hi = new DataManager();

        hi.printNumbers(integers);
        hi.printNumbers(doubles);
        hi.addIntegers(objects, 1, 2,3 ,4, 5 ,5);
        hi.addIntegers(numbers, 2 ,3 ,5 ,7, 7, 8 ,9);
    }
}
