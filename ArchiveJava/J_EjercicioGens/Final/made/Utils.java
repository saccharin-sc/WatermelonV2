// Utils.java

package made;

import java.util.List;

public class Utils {
    public static <T> void displayElement(T element) {
        System.out.println(element);
    }

    public static <T> T getFirst(T[] array) {
        return array[0];
    }

    public static void printNumbers(List<? extends Number> numbers) {
        for (Number number : numbers) {
            System.out.println(number);
        }
    }

    public static void addIntegers(List<? super Integer> list, int... numbers) {
        for (int i : numbers) {
            list.add(i);
        }
    }

    public static <T> void transferNumbers(List<? extends T> source, List<? super T> consumer){
        for (T part : source) {
            consumer.add(part);
        }
    }
}
