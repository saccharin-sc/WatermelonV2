import java.util.ArrayList;
import java.util.Arrays;

public class Main{
    public static void main(String[] args) {
        ArrayList<String> hi = new ArrayList<>(Arrays.asList("Jeremias", "Nerea", "Samara"));
        ArrayList<String> ho = new ArrayList<>();
        Remaker.transfer(hi, ho);
        System.out.println(ho);
    }
}