// Main.java

import made.NumberBox;
import made.Pair;

public class Main {
    Pair<String, Integer> pair = new Pair<>("Precio", 2);
    Pair<Integer, Double> pair2 = new Pair<>(2, 3.934);
    NumberBox<Integer> numberBox = new NumberBox<>(9);
    /*
     * NumberBox<String> numberBox2 = new NumberBox<>("Anika"); -->
     * Bound mismatch: The type String is not a valid substitute for
     * the bounded parameter <T extends Number> of the type NumberBox<T>
     */
}
