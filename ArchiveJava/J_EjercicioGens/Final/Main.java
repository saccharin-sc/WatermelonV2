// Main.java

import java.util.ArrayList;
import java.util.Arrays;

import made.NumberCalculator;
import made.Product;
import made.Repository;
import made.Utils;

public class Main {
    public static void main(String[] args) {
        Repository<Product> repo = new Repository<>(
                new ArrayList<Product>(
                        Arrays.asList(
                                new Product("Ashley Bat", 2.10),
                                new Product("Marcoh Bat", 12.90),
                                new Product("Clementine Bat", 6.73))));
        repo.displayAll();

        NumberCalculator<Double> numberCalculator = new NumberCalculator<>(1287.2);
        System.out.println(numberCalculator.getDoubleValue() + " " + numberCalculator.getIntValue());

        ArrayList<Integer> harrison = new ArrayList<>(Arrays.asList(1, 3, 9, 5435));
        Utils.addIntegers(harrison, 1, 34, 94394);
        Utils.printNumbers(harrison);
        ArrayList<Number> transFeminine = new ArrayList<>();

        Utils.transferNumbers(harrison, transFeminine);
        System.out.println(transFeminine);
        ArrayList<Double> Ford = new ArrayList<>(Arrays.asList(6.53, 9.23));
        Utils.transferNumbers(Ford, transFeminine);

    }
}