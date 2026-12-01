import java.util.List;

public class DataManager {
    public <T extends Number> void printNumbers(List<T> list) {
        double sum = 0;
        for (T element : list) {
            sum += element.doubleValue();
            System.out.println(element);
        }
        System.out.println(sum);

    }

    public void addIntegers(List<? super Integer> a, int... additions) {
        for (int i : additions) {
            a.add(i);
        }
    }
}