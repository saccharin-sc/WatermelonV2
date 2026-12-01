import java.util.function.Consumer;

public class Main {
    public static void main(String[] args) {
        
        Consumer<String> a = (nom) -> System.out.println("Hi, " + nom);

        a.accept("Carlos");
    }
}